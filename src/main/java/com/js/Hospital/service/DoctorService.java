package com.js.Hospital.service;

import com.js.Hospital.model.Doctor;
import com.js.Hospital.model.Appointment;
import com.js.Hospital.model.Prescription;
import com.js.Hospital.repository.DoctorRepository;
import com.js.Hospital.DTO.DoctorRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public Doctor saveDoctor(Doctor doctor) {
        doctor.setCreatedAt(LocalDateTime.now());
        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, DoctorRequestDTO dto) {
        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existingDoctor.setName(dto.getName());
        existingDoctor.setDesignation(dto.getDesignation());
        existingDoctor.setEmail(dto.getEmail());
        existingDoctor.setPassword(dto.getPassword());
        existingDoctor.setUpdatedAt(LocalDateTime.now());

        return doctorRepository.save(existingDoctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .map(Doctor::getAppointments)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public List<Appointment> getAppointmentsByDoctorAndDate(Long doctorId, LocalDate date) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return doctor.getAppointments().stream()
                .filter(app -> app.getAppointmentDateTime().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    public List<Prescription> getPrescriptionsByDoctorId(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .map(Doctor::getPrescriptions)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }
}
