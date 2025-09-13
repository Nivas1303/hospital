package com.js.Hospital.controller;

import com.js.Hospital.model.Patient;
import com.js.Hospital.DTO.PatientRequestDTO;
import com.js.Hospital.DTO.PatientResponseDTO;
import com.js.Hospital.model.Appointment;
import com.js.Hospital.model.Hospital;
import com.js.Hospital.model.Prescription;
import com.js.Hospital.repository.HospitalRepository;
import com.js.Hospital.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/getpatients")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Autowired
    private HospitalRepository hospitalRepository;

    @PostMapping("/createpatients")
    public ResponseEntity<PatientResponseDTO> createPatient(@RequestBody PatientRequestDTO dto) {

    	if (dto.getHospitalId() == null) {
    		throw new IllegalArgumentException("Hospital ID must not be null");
    	}

        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setContact(dto.getContact());
        patient.setAddress(dto.getAddress());
        patient.setEmail(dto.getEmail());
        patient.setPassword(dto.getPassword());
        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
        	    .orElseThrow(() -> new RuntimeException("Hospital not found"));
        patient.setHospital(hospital); 
        patientService.savePatient(patient);
        return ResponseEntity.ok(new PatientResponseDTO("Patient registered successfully"));
    }



    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody PatientRequestDTO dto) {
        try {
            Patient updatedPatient = patientService.updatePatient(id, dto);
            return ResponseEntity.ok(updatedPatient);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/appointments")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(patientService.getAppointmentsByPatientId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/prescriptions")
    public ResponseEntity<List<Prescription>> getPrescriptionsByPatient(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(patientService.getPrescriptionsByPatientId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/book")
    public ResponseEntity<Appointment> bookAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        try {
            return ResponseEntity.ok(patientService.bookAppointment(id, appointment));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
