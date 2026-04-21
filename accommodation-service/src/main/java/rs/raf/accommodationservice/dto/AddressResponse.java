package rs.raf.accommodationservice.dto;

import lombok.Data;

@Data
public class AddressResponse {
    private Long id;
    private String city;
    private String zipCode;
    private String streetAddress;
}