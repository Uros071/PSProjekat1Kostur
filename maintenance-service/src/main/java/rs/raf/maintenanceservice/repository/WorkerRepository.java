package rs.raf.maintenanceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.raf.maintenanceservice.model.Worker;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {
}
