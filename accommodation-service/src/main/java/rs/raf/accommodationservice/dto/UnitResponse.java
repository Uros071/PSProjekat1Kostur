package rs.raf.accommodationservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class UnitResponse {
    private Long id;
    private String name;
    private String unitType;
    private Double basePricePerNight;
    private AddressResponse address;
    private List<FacilityResponse> facilities;
}
