package com.cognizant.healthcaregov.service;

import com.cognizant.healthcaregov.dao.HospitalRepository;

import com.cognizant.healthcaregov.dto.HospitalRequestDTO;

import com.cognizant.healthcaregov.dto.HospitalResponseDTO;
import com.cognizant.healthcaregov.entity.Hospital;
import com.cognizant.healthcaregov.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospitalService {

    private final HospitalRepository hospitalRepository;

    // HADM-001
    @Transactional
    public HospitalResponseDTO create(HospitalRequestDTO req) {
        log.info("Creating hospital: {}", req.getName());
        Hospital h = new Hospital();
        h.setName(req.getName());
        h.setLocation(req.getLocation());
        h.setCapacity(req.getCapacity());
        h.setStatus(req.getStatus());
        return toResponse(hospitalRepository.save(h));
    }

    // HADM-002
    @Transactional(readOnly = true)
    public List<HospitalResponseDTO> getAll() {
        return hospitalRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public HospitalResponseDTO getById(Integer id) {

        return toResponse(findById(id));
    }

    @Transactional(readOnly = true)
    public List<HospitalResponseDTO> search(String query) {
        return hospitalRepository.search(query).stream().map(this::toResponse).collect(Collectors.toList());
    }

    // HADM-003
    @Transactional
    public HospitalResponseDTO update(Integer id, HospitalRequestDTO req) {
        log.info("Updating hospitalId={}", id);
        Hospital h = findById(id);
        h.setName(req.getName());
        h.setLocation(req.getLocation());
        h.setCapacity(req.getCapacity());
        h.setStatus(req.getStatus());
        return toResponse(hospitalRepository.save(h));
    }

    @Transactional
    public void delete(Integer id) {
        if (!hospitalRepository.existsById(id)) {
            throw new ResourceNotFoundException("Hospital not found with id: " + id);
        }
        hospitalRepository.deleteById(id);
        log.info("Hospital deleted id={}", id);
    }

    public Hospital findById(Integer id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found with id: " + id));
    }

    private HospitalResponseDTO toResponse(Hospital h) {
        return new HospitalResponseDTO(h.getHospitalID(), h.getName(), h.getLocation(),
                h.getCapacity(), h.getStatus());
    }
}
