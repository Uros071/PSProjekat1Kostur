package rs.raf.maintenanceservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_logs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // STRANI KLJUČ KA DRUGOM MIKROSERVISU
    private Long unitId;

    private String taskDescription;
    private String workerName;
    private LocalDateTime completedAt;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
