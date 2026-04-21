package rs.raf.maintenanceservice.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WorkOrderRequest {
    @NotNull(message = "ID smeštaja (unitId) je obavezan")
    @Schema(example = "1")
    private Long unitId;

    @NotNull(message = "ID radnika je obavezan")
    @Schema(example = "1")
    private Long workerId;

    @NotNull(message = "ID zadatka je obavezan")
    @Schema(example = "2")
    private Long taskId;

    @NotNull(message = "Datum i vreme početka su obavezni")
    @FutureOrPresent(message = "Datum mora biti u sadašnjosti ili budućnosti")
    @Schema(example = "2026-05-10T10:00:00")
    private LocalDateTime scheduledFor;
}