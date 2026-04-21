package rs.raf.maintenanceservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityExternalDTO {
    private Long id;
    private String name;
    private Double extraCost;
}