package rs.raf.maintenanceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.raf.maintenanceservice.model.MaintenanceLog;

import java.util.List;

@Repository
public interface MaintenanceLogRepository extends JpaRepository<MaintenanceLog, Long> {
    // Omogućava nam da nađemo sve popravke za određeni smeštaj
    List<MaintenanceLog> findByUnitId(Long unitId);
}
