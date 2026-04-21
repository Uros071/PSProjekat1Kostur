package rs.raf.maintenanceservice.dto;
import lombok.Data;

@Data
public class MaintenanceTaskResponse {
    private Long id;
    private String taskName;
    private Integer estimatedDurationHours;
}