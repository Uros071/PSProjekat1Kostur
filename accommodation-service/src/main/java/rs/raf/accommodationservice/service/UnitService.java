package rs.raf.accommodationservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.accommodationservice.dto.*;
import rs.raf.accommodationservice.model.*;
import rs.raf.accommodationservice.repository.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnitService {

    private final UnitRepository unitRepository;
    private final FacilityRepository facilityRepository;
    private final PriceTierRepository priceTierRepository;


    public UnitResponse createUnit(UnitRequest request) {
        Unit unit = new Unit();
        unit.setName(request.getName());
        unit.setUnitType(request.getUnitType());
        unit.setBasePricePerNight(request.getBasePricePerNight());

        Address address = new Address();
        address.setCity(request.getAddress().getCity());
        address.setZipCode(request.getAddress().getZipCode());
        address.setStreetAddress(request.getAddress().getStreetAddress());
        unit.setAddress(address);

        if (request.getFacilityIds() != null && !request.getFacilityIds().isEmpty()) {
            List<Facility> facilities = facilityRepository.findAllById(request.getFacilityIds());
            unit.setFacilities(facilities);
        }

        Unit savedUnit = unitRepository.save(unit);
        return convertToResponse(savedUnit);
    }

    public List<UnitResponse> getAllUnits() {
        return unitRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public UnitResponse getUnitById(Long id) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Smeštajna jedinica sa ID " + id + " nije pronađena!"));
        return convertToResponse(unit);
    }


    public Double calculateTotalPrice(Long unitId, LocalDate startDate, LocalDate endDate) {
        Unit unit = unitRepository.findById(unitId)
                .orElseThrow(() -> new RuntimeException("Smeštajna jedinica nije pronađena!"));

        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if (days <= 0) {
            throw new IllegalArgumentException("Datum odlaska mora biti nakon datuma dolaska!");
        }

        double totalPrice = 0.0;

        for (int i = 0; i < days; i++) {
            LocalDate currentDate = startDate.plusDays(i);
            double dailyPrice = unit.getBasePricePerNight();

            if (unit.getPriceTiers() != null) {
                for (PriceTier tier : unit.getPriceTiers()) {
                    if (!currentDate.isBefore(tier.getStartDate()) && !currentDate.isAfter(tier.getEndDate())) {
                        dailyPrice = dailyPrice * tier.getMultiplier();
                        break;
                    }
                }
            }
            totalPrice += dailyPrice;
        }

        return totalPrice;
    }


    private UnitResponse convertToResponse(Unit unit) {
        UnitResponse response = new UnitResponse();
        response.setId(unit.getId());
        response.setName(unit.getName());
        response.setUnitType(unit.getUnitType());
        response.setBasePricePerNight(unit.getBasePricePerNight());

        if (unit.getAddress() != null) {
            AddressResponse addressResponse = new AddressResponse();
            addressResponse.setId(unit.getAddress().getId());
            addressResponse.setCity(unit.getAddress().getCity());
            addressResponse.setZipCode(unit.getAddress().getZipCode());
            addressResponse.setStreetAddress(unit.getAddress().getStreetAddress());
            response.setAddress(addressResponse);
        }

        if (unit.getFacilities() != null) {
            List<FacilityResponse> facilityResponses = unit.getFacilities().stream().map(facility -> {
                FacilityResponse fr = new FacilityResponse();
                fr.setId(facility.getId());
                fr.setName(facility.getName());
                fr.setExtraCost(facility.getExtraCost());
                return fr;
            }).collect(Collectors.toList());
            response.setFacilities(facilityResponses);
        }

        return response;
    }

    public List<UnitResponse> filterUnits(String type, Double maxPrice) {
        return unitRepository.filterUnits(type, maxPrice).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public UnitResponse updateUnit(Long id, UnitRequest request) {
        Unit unit = unitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Smeštaj sa ID " + id + " nije pronađen!"));

        unit.setName(request.getName());
        unit.setUnitType(request.getUnitType());
        unit.setBasePricePerNight(request.getBasePricePerNight());

        if (unit.getAddress() != null) {
            unit.getAddress().setCity(request.getAddress().getCity());
            unit.getAddress().setZipCode(request.getAddress().getZipCode());
            unit.getAddress().setStreetAddress(request.getAddress().getStreetAddress());
        }

        if (request.getFacilityIds() != null && !request.getFacilityIds().isEmpty()) {
            unit.setFacilities(facilityRepository.findAllById(request.getFacilityIds()));
        } else {
            unit.setFacilities(null);
        }

        return convertToResponse(unitRepository.save(unit));
    }

    public void deleteUnit(Long id) {
        if (!unitRepository.existsById(id)) {
            throw new RuntimeException("Smeštaj sa ID " + id + " ne postoji!");
        }
        unitRepository.deleteById(id);
    }
}
