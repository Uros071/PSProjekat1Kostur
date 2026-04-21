package rs.raf.accommodationservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class FacilityRequest {
    @NotBlank(message = "Naziv sadržaja je obavezan")
    @Schema(example = "Privatni bazen")
    private String name;

    @NotNull(message = "Dodatna cena je obavezna (može biti 0)")
    @PositiveOrZero(message = "Cena ne sme biti negativna")
    @Schema(example = "50.0")
    private Double extraCost;
}
