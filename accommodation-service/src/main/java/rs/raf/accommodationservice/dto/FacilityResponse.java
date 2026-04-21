package rs.raf.accommodationservice.dto;

import lombok.Data;

@Data
public class FacilityResponse {
    private Long id;
    private String name;
    private Double extraCost;
}