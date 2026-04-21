package rs.raf.accommodationservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.util.List;

@Data
public class UnitRequest {

    @NotBlank(message = "Naziv smeštaja ne sme biti prazan")
    @Schema(example = "Planinska koliba Zora")
    private String name;

    @NotBlank(message = "Tip smeštaja je obavezan")
    @Schema(example = "KOLIBA")
    private String unitType;

    @NotNull(message = "Osnovna cena je obavezna")
    @Positive(message = "Cena mora biti veća od 0")
    @Schema(example = "120.0")
    private Double basePricePerNight;

    @Valid
    @NotNull(message = "Adresa je obavezna")
    private AddressRequest address;

    @Schema(description = "Lista ID-jeva sadržaja (npr. WiFi, Bazen)", example = "[1, 2]")
    private List<Long> facilityIds;
}
