package rs.raf.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.accommodationservice.dto.FacilityRequest;
import rs.raf.accommodationservice.dto.FacilityResponse;
import rs.raf.accommodationservice.service.FacilityService;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;

    @GetMapping
    @Operation(summary = "Prikaz svih dostupnih sadržaja (npr. WiFi, Bazen)")
    public ResponseEntity<List<FacilityResponse>> getAllFacilities() {
        return ResponseEntity.ok(facilityService.getAllFacilities());
    }

    @PostMapping
    @Operation(summary = "Kreiraj novi sadržaj")
    public ResponseEntity<FacilityResponse> createFacility(@Valid @RequestBody FacilityRequest request) {
        return ResponseEntity.status(201).body(facilityService.createFacility(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Izmeni postojeći sadržaj")
    public ResponseEntity<FacilityResponse> updateFacility(@PathVariable Long id, @Valid @RequestBody FacilityRequest request) {
        return ResponseEntity.ok(facilityService.updateFacility(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obriši sadržaj")
    public ResponseEntity<Void> deleteFacility(@PathVariable Long id) {
        facilityService.deleteFacility(id);
        return ResponseEntity.noContent().build();
    }
}