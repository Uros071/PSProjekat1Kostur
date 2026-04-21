package rs.raf.maintenanceservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.maintenanceservice.dto.MaintenanceTaskRequest;
import rs.raf.maintenanceservice.dto.MaintenanceTaskResponse;
import rs.raf.maintenanceservice.model.MaintenanceTask;
import rs.raf.maintenanceservice.repository.MaintenanceTaskRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaintenanceTaskService {
    private final MaintenanceTaskRepository repository;

    public MaintenanceTaskResponse create(MaintenanceTaskRequest request) {
        MaintenanceTask task = new MaintenanceTask();
        task.setTaskName(request.getTaskName());
        task.setEstimatedDurationHours(request.getEstimatedDurationHours());
        return mapToResponse(repository.save(task));
    }

    public List<MaintenanceTaskResponse> getAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private MaintenanceTaskResponse mapToResponse(MaintenanceTask task) {
        MaintenanceTaskResponse res = new MaintenanceTaskResponse();
        res.setId(task.getId());
        res.setTaskName(task.getTaskName());
        res.setEstimatedDurationHours(task.getEstimatedDurationHours());
        return res;
    }

    public MaintenanceTaskResponse update(Long id, MaintenanceTaskRequest request) {
        MaintenanceTask task = repository.findById(id).orElseThrow(() -> new RuntimeException("Zadatak nije pronađen"));
        task.setTaskName(request.getTaskName());
        task.setEstimatedDurationHours(request.getEstimatedDurationHours());
        return mapToResponse(repository.save(task));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}