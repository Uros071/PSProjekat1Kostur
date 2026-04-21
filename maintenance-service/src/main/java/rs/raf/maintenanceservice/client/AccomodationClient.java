package rs.raf.maintenanceservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import rs.raf.maintenanceservice.dto.FacilityExternalDTO;
import rs.raf.maintenanceservice.dto.UnitExternalDTO;

import java.util.List;

@FeignClient(name = "accommodation-client", url = "http://localhost:8080/api")
public interface AccomodationClient {

    @GetMapping("/units/{id}")
    UnitExternalDTO getUnitById(@PathVariable("id") Long id);

    @GetMapping("/units")
    List<UnitExternalDTO> getAllUnits();

    @GetMapping("/units/filter")
    List<UnitExternalDTO> filterUnits(
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice
    );

    @GetMapping("/facilities")
    List<FacilityExternalDTO> getAllFacilities();
}