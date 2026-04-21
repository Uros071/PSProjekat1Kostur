package rs.raf.maintenanceservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.maintenanceservice.dto.WorkerRequest;
import rs.raf.maintenanceservice.dto.WorkerResponse;
import rs.raf.maintenanceservice.model.Worker;
import rs.raf.maintenanceservice.repository.WorkerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkerService {
    private final WorkerRepository repository;

    public WorkerResponse create(WorkerRequest request) {
        Worker worker = new Worker();
        worker.setFirstName(request.getFirstName());
        worker.setLastName(request.getLastName());
        worker.setSpecialty(request.getSpecialty());
        return mapToResponse(repository.save(worker));
    }

    public List<WorkerResponse> getAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private WorkerResponse mapToResponse(Worker worker) {
        WorkerResponse res = new WorkerResponse();
        res.setId(worker.getId());
        res.setFirstName(worker.getFirstName());
        res.setLastName(worker.getLastName());
        res.setSpecialty(worker.getSpecialty());
        return res;
    }

    public WorkerResponse update(Long id, WorkerRequest request) {
        Worker worker = repository.findById(id).orElseThrow(() -> new RuntimeException("Radnik nije pronađen"));
        worker.setFirstName(request.getFirstName());
        worker.setLastName(request.getLastName());
        worker.setSpecialty(request.getSpecialty());
        return mapToResponse(repository.save(worker));
    }

}