package com.js.Hospital.controller;

import com.js.Hospital.DTO.AppointmentBookingDTO;
import com.js.Hospital.DTO.AppointmentDetailsDTO;
import com.js.Hospital.DTO.AppointmentResponseDTO;
import com.js.Hospital.model.Appointment;
import com.js.Hospital.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    
    @GetMapping("/allappointments")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }


    @PostMapping("/book")
    public ResponseEntity<AppointmentResponseDTO> bookAppointment(@RequestBody AppointmentBookingDTO dto) {
        LocalDateTime now = LocalDateTime.now(); 
        appointmentService.bookAppointment(dto.getDoctorId(), dto.getPatientId(), dto.getHospitalId(), now);

        AppointmentResponseDTO response = new AppointmentResponseDTO("Appointment booked successfully");
        return ResponseEntity.ok(response);
    }

    
    @PutMapping("/markdone/{id}")
    public ResponseEntity<String> markAppointmentAsDone(@PathVariable Long id) {
        appointmentService.markAsDone(id);
        return ResponseEntity.ok("Appointment marked as done");
    }

    @GetMapping("/bydate")
    public ResponseEntity<?> getAppointmentsByDate(@RequestParam String date) {
        List<Appointment> appointments = appointmentService.getAppointmentsByDate(date);
        int count = appointments.size();

        Map<String, Object> response = new HashMap<>();
        response.put("appointments", appointments);
        response.put("count", count);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentDetailsDTO> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);
        return appointments.stream()
            .map(appt -> new AppointmentDetailsDTO(
                appt.getId(),
                appt.getAppointmentDateTime(),
                appt.getDailyId(),
                appt.getDoctor().getId(),
                appt.getPatient().getId()
            ))
            .toList();
    }


    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointmentsByPatient(@PathVariable Long patientId) {
        return appointmentService.getAppointmentsByPatientId(patientId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment updated) {
        Appointment appointment = appointmentService.updateAppointment(id, updated);
        return ResponseEntity.ok(appointment);
    }
}
