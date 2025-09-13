package com.js.Hospital.service;

import com.js.Hospital.model.Patient;
import com.js.Hospital.DTO.PatientRequestDTO;
import com.js.Hospital.model.Appointment;
import com.js.Hospital.model.Prescription;
import com.js.Hospital.repository.PatientRepository;
import com.js.Hospital.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Long id, PatientRequestDTO dto) {
        return patientRepository.findById(id)
                .map(patient -> {
                    patient.setName(dto.getName());
                    patient.setAge(dto.getAge());
                    patient.setContact(dto.getContact());
                    patient.setAddress(dto.getAddress());
                    patient.setEmail(dto.getEmail());
                    patient.setPassword(dto.getPassword());
                    return patientRepository.save(patient);
                })
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }


    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return patientRepository.findById(patientId)
                .map(Patient::getAppointments)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public List<Prescription> getPrescriptionsByPatientId(Long patientId) {
        return patientRepository.findById(patientId)
                .map(Patient::getPrescriptions)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }


    public Appointment bookAppointment(Long patientId, Appointment appointment) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        appointment.setPatient(patient);
        return appointmentRepository.save(appointment);
    }
}
