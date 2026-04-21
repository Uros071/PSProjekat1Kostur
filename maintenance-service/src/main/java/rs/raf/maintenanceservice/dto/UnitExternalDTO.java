package rs.raf.maintenanceservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UnitExternalDTO {
    private Long id;
    private String name;
    private String unitType;
    private Double basePricePerNight;
}