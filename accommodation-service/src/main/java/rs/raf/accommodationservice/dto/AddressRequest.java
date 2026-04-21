package rs.raf.accommodationservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressRequest {
    @NotBlank(message = "Grad je obavezan")
    @Schema(example = "Kopaonik")
    private String city;

    @NotBlank(message = "Poštanski broj je obavezan")
    @Schema(example = "36354")
    private String zipCode;

    @NotBlank(message = "Ulica i broj su obavezni")
    @Schema(example = "Sunčana dolina bb")
    private String streetAddress;
}
