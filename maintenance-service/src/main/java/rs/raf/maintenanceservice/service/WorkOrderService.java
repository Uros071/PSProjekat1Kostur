package rs.raf.maintenanceservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import rs.raf.maintenanceservice.client.AccomodationClient;
import rs.raf.maintenanceservice.dto.*;
import rs.raf.maintenanceservice.model.*;
import rs.raf.maintenanceservice.pattern.PriorityStrategy;
import rs.raf.maintenanceservice.pattern.PriorityStrategyFactory;
import rs.raf.maintenanceservice.repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkOrderService {
    private final WorkOrderRepository workOrderRepository;
    private final WorkerRepository workerRepository;
    private final MaintenanceTaskRepository taskRepository;
    private final MaintenanceLogRepository logRepository;
    private final AccomodationClient accomodationClient;
    private final PriorityStrategyFactory priorityFactory;

    @CircuitBreaker(name = "accommodationServiceCB", fallbackMethod = "fallbackCreateOrder")
    @Retry(name = "accommodationServiceRetry", fallbackMethod = "fallbackCreateOrder")
    @Transactional
    public WorkOrderResponse createOrder(WorkOrderRequest request) {
        Worker worker = workerRepository.findById(request.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Radnik nije pronađen"));
        MaintenanceTask task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new RuntimeException("Zadatak nije pronađen"));

        UnitExternalDTO unit = fetchAndValidateUnit(request.getUnitId());
        validateTaskDurationForUnit(task, unit);
        validateMaintenanceProfitability(task, unit);

        WorkOrder order = new WorkOrder();
        order.setUnitId(unit.getId());
        order.setWorker(worker);
        order.setTask(task);
        order.setScheduledFor(request.getScheduledFor());
        order.setStatus("PENDING");
        return mapToResponse(workOrderRepository.save(order));
    }

    @CircuitBreaker(name = "accommodationServiceCB", fallbackMethod = "fallbackUpdateOrder")
    @Retry(name = "accommodationServiceRetry", fallbackMethod = "fallbackUpdateOrder")
    @Transactional
    public WorkOrderResponse updateOrder(Long id, WorkOrderRequest request) {
        WorkOrder order = workOrderRepository.findById(id).orElseThrow(() -> new RuntimeException("Nalog nije pronađen"));
        Worker worker = workerRepository.findById(request.getWorkerId()).orElseThrow();
        MaintenanceTask task = taskRepository.findById(request.getTaskId()).orElseThrow();

        UnitExternalDTO unit = fetchAndValidateUnit(request.getUnitId());
        validateTaskDurationForUnit(task, unit);
        validateMaintenanceProfitability(task, unit);

        order.setUnitId(unit.getId());
        order.setWorker(worker);
        order.setTask(task);
        order.setScheduledFor(request.getScheduledFor());
        return mapToResponse(workOrderRepository.save(order));
    }


    public WorkOrderResponse fallbackCreateOrder(WorkOrderRequest request, Throwable t) {
        return handleCircuitBreakerException(request.getUnitId(), t);
    }

    public WorkOrderResponse fallbackUpdateOrder(Long id, WorkOrderRequest request, Throwable t) {
        return handleCircuitBreakerException(request.getUnitId(), t);
    }

    private WorkOrderResponse handleCircuitBreakerException(Long unitId, Throwable t) {
        if (t instanceof feign.FeignException.NotFound) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Smeštaj sa ID " + unitId + " ne postoji.");
        }
        if (t instanceof ResponseStatusException) {
            throw (ResponseStatusException) t;
        }
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Sistem za smeštaje trenutno ne odgovara ili je preopterećen. Pokušajte zakazivanje održavanja kasnije."
        );
    }


    private UnitExternalDTO fetchAndValidateUnit(Long unitId) {
        return accomodationClient.getUnitById(unitId);
    }

    private void validateTaskDurationForUnit(MaintenanceTask task, UnitExternalDTO unit) {
        if ("SATOR".equalsIgnoreCase(unit.getUnitType()) && task.getEstimatedDurationHours() > 3) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Zadatak traje " + task.getEstimatedDurationHours() + "h, što je previše za SATOR.");
        }
    }

    private void validateMaintenanceProfitability(MaintenanceTask task, UnitExternalDTO unit) {
        double estimatedCost = task.getEstimatedDurationHours() * 20.0;
        double maxAllowedCost = unit.getBasePricePerNight() * 3;
        if (estimatedCost > maxAllowedCost) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Neisplativo održavanje! Popravka prevazilazi vrednost od 3 noćenja.");
        }
    }


    @Transactional
    public WorkOrderResponse updateStatus(Long id, String newStatus, String notes) {
        WorkOrder order = workOrderRepository.findById(id).orElseThrow(() -> new RuntimeException("Nalog nije pronađen"));
        order.setStatus(newStatus);

        if ("COMPLETED".equalsIgnoreCase(newStatus)) {
            MaintenanceLog log = new MaintenanceLog();
            log.setUnitId(order.getUnitId());
            log.setTaskDescription(order.getTask().getTaskName());
            log.setWorkerName(order.getWorker().getFirstName() + " " + order.getWorker().getLastName());
            log.setCompletedAt(LocalDateTime.now());
            log.setNotes(notes != null ? notes : "Redovno završeno.");
            logRepository.save(log);
        }
        return mapToResponse(workOrderRepository.save(order));
    }

    public List<MaintenanceLogResponse> filterLogsByUnit(Long unitId) {
        return logRepository.findByUnitId(unitId).stream().map(log -> {
            MaintenanceLogResponse res = new MaintenanceLogResponse();
            res.setId(log.getId());
            res.setUnitId(log.getUnitId());
            res.setTaskDescription(log.getTaskDescription());
            res.setWorkerName(log.getWorkerName());
            res.setCompletedAt(log.getCompletedAt());
            res.setNotes(log.getNotes());
            return res;
        }).collect(Collectors.toList());
    }

    private WorkOrderResponse mapToResponse(WorkOrder order) {
        WorkOrderResponse res = new WorkOrderResponse();
        res.setId(order.getId());
        res.setUnitId(order.getUnitId());
        res.setStatus(order.getStatus());
        res.setScheduledFor(order.getScheduledFor());

        if (order.getWorker() != null) {
            WorkerResponse wr = new WorkerResponse();
            wr.setId(order.getWorker().getId());
            wr.setFirstName(order.getWorker().getFirstName());
            wr.setLastName(order.getWorker().getLastName());
            wr.setSpecialty(order.getWorker().getSpecialty());
            res.setWorker(wr);
        }

        if (order.getTask() != null) {
            MaintenanceTaskResponse tr = new MaintenanceTaskResponse();
            tr.setId(order.getTask().getId());
            tr.setTaskName(order.getTask().getTaskName());
            tr.setEstimatedDurationHours(order.getTask().getEstimatedDurationHours());
            res.setTask(tr);

            PriorityStrategy strategy = priorityFactory.getStrategy(order.getTask().getTaskName());

            res.setPriorityLevel(strategy.calculatePriority(order.getTask()));
        }

        return res;
    }

    public List<WorkOrderResponse> getAllOrders() {
        return workOrderRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void deleteOrder(Long id) {
        workOrderRepository.deleteById(id);
    }


    public List<WorkOrderResponse> getOrdersByWorkerAndStatus(Long workerId, String status) {
        return workOrderRepository.findOrdersByWorkerAndStatus(workerId, status)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public Integer getTotalPendingHoursForWorker(Long workerId) {
        Integer total = workOrderRepository.calculateTotalPendingHoursForWorker(workerId);
        return total != null ? total : 0;
    }

    public List<WorkOrderResponse> getComplexOrders(Integer minHours, LocalDateTime fromDate) {
        return workOrderRepository.findComplexOrders(minHours, fromDate)
                .stream().map(this::mapToResponse).collect(Collectors.toList());
    }
}