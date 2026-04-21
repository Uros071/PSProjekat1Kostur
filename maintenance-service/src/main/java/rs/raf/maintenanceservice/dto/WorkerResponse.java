package rs.raf.maintenanceservice.dto;
import lombok.Data;

@Data
public class WorkerResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialty;
}