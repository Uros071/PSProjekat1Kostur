package rs.raf.accommodationservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.raf.accommodationservice.dto.FacilityRequest;
import rs.raf.accommodationservice.dto.FacilityResponse;
import rs.raf.accommodationservice.model.Facility;
import rs.raf.accommodationservice.repository.FacilityRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacilityService {

    private final FacilityRepository facilityRepository;

    public FacilityResponse createFacility(FacilityRequest request) {
        Facility facility = new Facility();
        facility.setName(request.getName());
        facility.setExtraCost(request.getExtraCost());
        Facility saved = facilityRepository.save(facility);

        FacilityResponse response = new FacilityResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setExtraCost(saved.getExtraCost());
        return response;
    }

    public List<FacilityResponse> getAllFacilities() {
        return facilityRepository.findAll().stream().map(f -> {
            FacilityResponse resp = new FacilityResponse();
            resp.setId(f.getId());
            resp.setName(f.getName());
            resp.setExtraCost(f.getExtraCost());
            return resp;
        }).collect(Collectors.toList());
    }

    public FacilityResponse updateFacility(Long id, FacilityRequest request) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sadržaj sa ID " + id + " nije pronađen!"));

        facility.setName(request.getName());
        facility.setExtraCost(request.getExtraCost());
        Facility saved = facilityRepository.save(facility);

        FacilityResponse response = new FacilityResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setExtraCost(saved.getExtraCost());
        return response;
    }

    public void deleteFacility(Long id) {
        if (!facilityRepository.existsById(id)) {
            throw new RuntimeException("Sadržaj sa ID " + id + " ne postoji!");
        }
        facilityRepository.deleteById(id);
    }
}