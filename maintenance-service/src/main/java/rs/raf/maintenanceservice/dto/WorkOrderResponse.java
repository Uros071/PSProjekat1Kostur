package rs.raf.maintenanceservice.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorkOrderResponse {
    private Long id;
    private Long unitId;
    private WorkerResponse worker;
    private MaintenanceTaskResponse task;
    private String status;
    private LocalDateTime scheduledFor;

    private String priorityLevel;
}