package rs.raf.maintenanceservice.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MaintenanceTaskRequest {
    @NotBlank(message = "Naziv zadatka je obavezan")
    @Schema(example = "Popravka klima uređaja")
    private String taskName;

    @NotNull(message = "Procenjeno vreme je obavezno")
    @Positive(message = "Vreme mora biti veće od 0")
    @Schema(example = "2")
    private Integer estimatedDurationHours;
}