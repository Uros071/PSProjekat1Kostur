package rs.raf.maintenanceservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "maintenance_tasks")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MaintenanceTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String taskName;
    private Integer estimatedDurationHours;
}
