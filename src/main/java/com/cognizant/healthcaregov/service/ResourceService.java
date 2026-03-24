package com.cognizant.healthcaregov.service;

import com.cognizant.healthcaregov.dao.ResourceRepository;

import com.cognizant.healthcaregov.dto.ResourceRequestDTO;

import com.cognizant.healthcaregov.dto.ResourceResponseDTO;
import com.cognizant.healthcaregov.entity.Hospital;
import com.cognizant.healthcaregov.entity.Resource;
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
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final HospitalService hospitalService;

    // HADM-004
    @Transactional
    public ResourceResponseDTO add(ResourceRequestDTO req) {
        log.info("Adding resource type={} to hospitalId={}", req.getType(), req.getHospitalID());
        Hospital hospital = hospitalService.findById(req.getHospitalID());
        Resource r = new Resource();
        r.setHospital(hospital);
        r.setType(req.getType());
        r.setQuantity(req.getQuantity());
        r.setStatus(req.getStatus());
        return toResponse(resourceRepository.save(r));
    }

    // HADM-006
    @Transactional(readOnly = true)
    public List<ResourceResponseDTO> getAll(Integer hospitalId) {
        List<Resource> list = hospitalId != null
                ? resourceRepository.findByHospitalHospitalID(hospitalId)
                : resourceRepository.findAll();
        return list.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ResourceResponseDTO getById(Integer id) {
        return toResponse(findById(id));
    }

    // HADM-005
    @Transactional
    public ResourceResponseDTO update(Integer id, ResourceRequestDTO req) {
        log.info("Updating resourceId={}", id);
        Resource r = findById(id);
        if (req.getHospitalID() != null) {
            r.setHospital(hospitalService.findById(req.getHospitalID()));
        }
        r.setType(req.getType());
        r.setQuantity(req.getQuantity());
        r.setStatus(req.getStatus());
        return toResponse(resourceRepository.save(r));
    }

    @Transactional
    public void delete(Integer id) {
        if (!resourceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found with id: " + id);
        }
        resourceRepository.deleteById(id);
        log.info("Resource deleted id={}", id);
    }

    public long sumByType(String type) {
        Long val = resourceRepository.sumQuantityByType(type);
        return val != null ? val : 0L;
    }

    private Resource findById(Integer id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found with id: " + id));
    }

    private ResourceResponseDTO toResponse(Resource r) {
        return new ResourceResponseDTO(r.getResourceID(),
                r.getHospital().getHospitalID(), r.getHospital().getName(),
                r.getType(), r.getQuantity(), r.getStatus());
    }
}
