package rs.raf.accommodationservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.raf.accommodationservice.dto.UnitRequest;
import rs.raf.accommodationservice.dto.UnitResponse;
import rs.raf.accommodationservice.service.UnitService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/units")
@RequiredArgsConstructor
public class UnitController {

    private final UnitService unitService;

    @PostMapping
    @Operation(summary = "Dodaj novu smeštajnu jedinicu")
    public ResponseEntity<UnitResponse> createUnit(@Valid @RequestBody UnitRequest request) {
        return ResponseEntity.status(201).body(unitService.createUnit(request));
    }

    @GetMapping
    @Operation(summary = "Prikaži sve smeštajne jedinice")
    public ResponseEntity<List<UnitResponse>> getAllUnits() {
        return ResponseEntity.ok(unitService.getAllUnits());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Prikaži smeštaj po ID-ju")
    public ResponseEntity<UnitResponse> getUnitById(@PathVariable Long id) {
        return ResponseEntity.ok(unitService.getUnitById(id));
    }

    @GetMapping("/filter")
    @Operation(summary = "Filtriraj smeštaje po tipu i maksimalnoj ceni")
    public ResponseEntity<List<UnitResponse>> filterUnits(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Double maxPrice) {
        return ResponseEntity.ok(unitService.filterUnits(type, maxPrice));
    }

    @GetMapping("/{id}/calculate-price")
    @Operation(summary = "Izračunaj ukupnu cenu boravka (uzima u obzir sezone)")
    public ResponseEntity<Double> calculatePrice(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(unitService.calculateTotalPrice(id, startDate, endDate));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Izmeni podatke o smeštaju")
    public ResponseEntity<UnitResponse> updateUnit(@PathVariable Long id, @Valid @RequestBody UnitRequest request) {
        return ResponseEntity.ok(unitService.updateUnit(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Obriši smeštaj")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        unitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }
}
