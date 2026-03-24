package com.cognizant.healthcaregov.controller;

import com.cognizant.healthcaregov.dto.ResourceRequest;
import com.cognizant.healthcaregov.dto.ResourceRequestDTO;
import com.cognizant.healthcaregov.dto.ResourceResponse;
import com.cognizant.healthcaregov.dto.ResourceResponseDTO;
import com.cognizant.healthcaregov.service.ResourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService resourceService;

    /** HADM-004 – Add resource */
    @PostMapping
    public ResponseEntity<ResourceResponseDTO> add(@Valid @RequestBody ResourceRequestDTO req) {
        log.info("POST /api/resources");
        return new ResponseEntity<>(resourceService.add(req), HttpStatus.CREATED);
    }

    /** HADM-006 – View resources (optional ?hospitalId= filter) */
    @GetMapping
    public ResponseEntity<List<ResourceResponseDTO>> getAll(
            @RequestParam(required = false) Integer hospitalId) {
        return ResponseEntity.ok(resourceService.getAll(hospitalId));
    }

    /** HADM-006 – View resource by ID */
    @GetMapping("/{id}")
    public ResponseEntity<ResourceResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(resourceService.getById(id));
    }

    /** HADM-005 – Update resource */
    @PutMapping("/{id}")
    public ResponseEntity<ResourceResponseDTO> update(
            @PathVariable Integer id, @Valid @RequestBody ResourceRequestDTO req) {
        return ResponseEntity.ok(resourceService.update(id, req));
    }

    /** HADM-005 – Delete resource */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        resourceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
