package rs.raf.maintenanceservice.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "work_orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class WorkOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // STRANI KLJUČ KA DRUGOM MIKROSERVISU - OBIČAN BROJ!
    private Long unitId;

    @ManyToOne
    @JoinColumn(name = "worker_id")
    private Worker worker;

    @ManyToOne
    @JoinColumn(name = "task_id")
    private MaintenanceTask task;

    private String status; // PENDING, IN_PROGRESS, COMPLETED
    private LocalDateTime scheduledFor;
}
