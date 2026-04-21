package rs.raf.maintenanceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rs.raf.maintenanceservice.model.WorkOrder;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    @Query("SELECT w FROM WorkOrder w JOIN w.worker wr WHERE wr.id = :workerId AND w.status = :status ORDER BY w.scheduledFor ASC")
    List<WorkOrder> findOrdersByWorkerAndStatus(@Param("workerId") Long workerId, @Param("status") String status);

    @Query("SELECT SUM(t.estimatedDurationHours) FROM WorkOrder w JOIN w.task t JOIN w.worker wr WHERE wr.id = :workerId AND w.status = 'PENDING'")
    Integer calculateTotalPendingHoursForWorker(@Param("workerId") Long workerId);

    @Query("SELECT w FROM WorkOrder w JOIN w.task t WHERE t.estimatedDurationHours >= :minHours AND w.scheduledFor >= :fromDate")
    List<WorkOrder> findComplexOrders(@Param("minHours") Integer minHours, @Param("fromDate") LocalDateTime fromDate);
}