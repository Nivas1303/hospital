package com.js.Hospital.controller;

import com.js.Hospital.DTO.PrescriptionRequestDTO;
import com.js.Hospital.DTO.PrescriptionResponseDTO;
import com.js.Hospital.model.Prescription;
import com.js.Hospital.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping("/write")
    public ResponseEntity<String> writePrescription(@RequestBody PrescriptionRequestDTO dto)
 {
        prescriptionService.writePrescription(dto);
        return ResponseEntity.ok("Prescription written successfully");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updatePrescription(@PathVariable Long id, @RequestBody PrescriptionRequestDTO dto) {
        try {
            prescriptionService.updatePrescription(id, dto);
            return ResponseEntity.ok("Prescription updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/allprescriptions")
    public List<PrescriptionResponseDTO> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptionDTOs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.getPrescriptionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Prescription> getPrescriptionsByDoctor(@PathVariable Long doctorId) {
        return prescriptionService.getPrescriptionsByDoctorId(doctorId);
    }

    @GetMapping("/patient/{patientId}")
    public List<Prescription> getPrescriptionsByPatient(@PathVariable Long patientId) {
        return prescriptionService.getPrescriptionsByPatientId(patientId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }
}
