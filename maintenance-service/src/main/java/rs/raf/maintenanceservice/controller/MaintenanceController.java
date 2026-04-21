package rs.raf.maintenanceservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.maintenanceservice.dto.*;
import rs.raf.maintenanceservice.service.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final WorkerService workerService;
    private final MaintenanceTaskService taskService;
    private final WorkOrderService workOrderService;

    @PostMapping("/workers")
    @Operation(summary = "Dodaj novog radnika")
    public ResponseEntity<WorkerResponse> addWorker(@Valid @RequestBody WorkerRequest request) {
        return ResponseEntity.status(201).body(workerService.create(request));
    }

    @GetMapping("/workers")
    @Operation(summary = "Prikaži sve radnike")
    public ResponseEntity<List<WorkerResponse>> getAllWorkers() {
        return ResponseEntity.ok(workerService.getAll());
    }

    @PutMapping("/workers/{id}")
    @Operation(summary = "Izmeni podatke o radniku")
    public ResponseEntity<WorkerResponse> updateWorker(@PathVariable Long id, @Valid @RequestBody WorkerRequest request) {
        return ResponseEntity.ok(workerService.update(id, request));
    }

    @DeleteMapping("/workers/{id}")
    @Operation(summary = "Obriši radnika")
    public ResponseEntity<Void> deleteWorker(@PathVariable Long id) {
        workerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/tasks")
    @Operation(summary = "Dodaj novi tip zadatka")
    public ResponseEntity<MaintenanceTaskResponse> addTask(@Valid @RequestBody MaintenanceTaskRequest request) {
        return ResponseEntity.status(201).body(taskService.create(request));
    }

    @GetMapping("/tasks")
    @Operation(summary = "Prikaži sve tipove zadataka")
    public ResponseEntity<List<MaintenanceTaskResponse>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAll());
    }

    @PutMapping("/tasks/{id}")
    @Operation(summary = "Izmeni zadatak")
    public ResponseEntity<MaintenanceTaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody MaintenanceTaskRequest request) {
        return ResponseEntity.ok(taskService.update(id, request));
    }

    @DeleteMapping("/tasks/{id}")
    @Operation(summary = "Obriši zadatak")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/orders")
    @Operation(summary = "Kreiraj novi radni nalog")
    public ResponseEntity<WorkOrderResponse> createOrder(@Valid @RequestBody WorkOrderRequest request) {
        return ResponseEntity.status(201).body(workOrderService.createOrder(request));
    }

    @GetMapping("/orders")
    @Operation(summary = "Prikaži sve radne naloge")
    public ResponseEntity<List<WorkOrderResponse>> getAllOrders() {
        return ResponseEntity.ok(workOrderService.getAllOrders());
    }

    @PutMapping("/orders/{id}")
    @Operation(summary = "Izmeni ceo radni nalog")
    public ResponseEntity<WorkOrderResponse> updateOrder(@PathVariable Long id, @Valid @RequestBody WorkOrderRequest request) {
        return ResponseEntity.ok(workOrderService.updateOrder(id, request));
    }

    @DeleteMapping("/orders/{id}")
    @Operation(summary = "Obriši radni nalog")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        workOrderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/orders/{id}/status")
    @Operation(summary = "BZNIS LOGIKA: Promeni status naloga (Kreira log ako je COMPLETED)")
    public ResponseEntity<WorkOrderResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String notes) {
        return ResponseEntity.ok(workOrderService.updateStatus(id, status, notes));
    }

    @GetMapping("/logs/filter")
    @Operation(summary = "FILTRIRANJE: Prikaži istoriju popravki za specifičan smeštaj (Unit ID)")
    public ResponseEntity<List<MaintenanceLogResponse>> filterLogs(@RequestParam Long unitId) {
        return ResponseEntity.ok(workOrderService.filterLogsByUnit(unitId));
    }


    @GetMapping("/orders/search/worker-status")
    @Operation(summary = "Filtriraj naloge po radniku i statusu (JOIN + Sort)")
    public ResponseEntity<List<WorkOrderResponse>> getOrdersByWorkerAndStatus(
            @RequestParam Long workerId,
            @RequestParam String status) {
        return ResponseEntity.ok(workOrderService.getOrdersByWorkerAndStatus(workerId, status));
    }

    @GetMapping("/orders/search/total-hours/{workerId}")
    @Operation(summary = "Izračunaj ukupno opterećenje radnika u satima (Agregacija SUM + JOIN)")
    public ResponseEntity<Integer> getTotalPendingHours(@PathVariable Long workerId) {
        return ResponseEntity.ok(workOrderService.getTotalPendingHoursForWorker(workerId));
    }

    @GetMapping("/orders/search/complex")
    @Operation(summary = "Nalazi po minimalnom trajanju i datumu (Složeni filter + JOIN)")
    public ResponseEntity<List<WorkOrderResponse>> getComplexOrders(
            @RequestParam Integer minHours,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fromDate) {
        return ResponseEntity.ok(workOrderService.getComplexOrders(minHours, fromDate));
    }
}