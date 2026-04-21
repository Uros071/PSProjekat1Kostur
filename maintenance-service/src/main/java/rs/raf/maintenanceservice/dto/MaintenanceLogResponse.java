package rs.raf.maintenanceservice.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MaintenanceLogResponse {
    private Long id;
    private Long unitId;
    private String taskDescription;
    private String workerName;
    private LocalDateTime completedAt;
    private String notes;
}