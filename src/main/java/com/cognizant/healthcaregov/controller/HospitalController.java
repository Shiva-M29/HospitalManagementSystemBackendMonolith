package com.cognizant.healthcaregov.controller;




import com.cognizant.healthcaregov.dto.HospitalRequestDTO;

import com.cognizant.healthcaregov.dto.HospitalResponseDTO;
import com.cognizant.healthcaregov.service.HospitalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/hospitals")
@RequiredArgsConstructor
public class HospitalController {

    private final HospitalService hospitalService;

    /** HADM-001 – Add hospital */
    @PostMapping
    public ResponseEntity<HospitalResponseDTO> create(@Valid @RequestBody HospitalRequestDTO req) {
        log.info("POST /api/hospitals");
        return new ResponseEntity<>(hospitalService.create(req), HttpStatus.CREATED);
    }

    /** HADM-002 – View all hospitals */
    @GetMapping
    public ResponseEntity<List<HospitalResponseDTO>> getAll() {
        return ResponseEntity.ok(hospitalService.getAll());
    }

    /** HADM-002 – View hospital by ID */
    @GetMapping("/{id}")
    public ResponseEntity<HospitalResponseDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(hospitalService.getById(id));
    }

    /** HADM-002 – Search hospitals */
    @GetMapping("/search")
    public ResponseEntity<List<HospitalResponseDTO>> search(@RequestParam String query) {
        return ResponseEntity.ok(hospitalService.search(query));
    }

    /** HADM-003 – Edit hospital */
    @PutMapping("/{id}")
    public ResponseEntity<HospitalResponseDTO> update(
            @PathVariable Integer id, @Valid @RequestBody HospitalRequestDTO req) {
        return ResponseEntity.ok(hospitalService.update(id, req));
    }

    /** HADM-003 – Delete hospital */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        hospitalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
