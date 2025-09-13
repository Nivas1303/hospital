package com.js.Hospital.service;

import com.js.Hospital.DTO.PrescriptionRequestDTO;
import com.js.Hospital.DTO.PrescriptionResponseDTO;
import com.js.Hospital.model.*;
import com.js.Hospital.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    public Prescription writePrescription(PrescriptionRequestDTO dto) {
        System.out.println("Looking for appointment ID: " + dto.getAppointmentId());

        Optional<Appointment> appointmentOpt = appointmentRepository.findById(dto.getAppointmentId());
        System.out.println("Appointment found? " + appointmentOpt.isPresent());

        Appointment appointment = appointmentOpt.orElseThrow(() ->
            new RuntimeException("Appointment not found with ID: " + dto.getAppointmentId()));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
                .orElseThrow(() -> new RuntimeException("Hospital not found"));

        Prescription prescription = new Prescription();
        prescription.setMedicineDetails(dto.getMedicineDetails());
        prescription.setDoctor(doctor);
        prescription.setPatient(patient);
        prescription.setAppointment(appointment);
        prescription.setHospital(hospital);

        return prescriptionRepository.save(prescription);
    }
    public Prescription updatePrescription(Long id, PrescriptionRequestDTO dto) {
        Prescription existingPrescription = prescriptionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Prescription not found with ID: " + id));

        Appointment appointment = appointmentRepository.findById(dto.getAppointmentId())
            .orElseThrow(() -> new RuntimeException("Appointment not found"));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
            .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new RuntimeException("Patient not found"));

        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
            .orElseThrow(() -> new RuntimeException("Hospital not found"));

        existingPrescription.setMedicineDetails(dto.getMedicineDetails());
        existingPrescription.setAppointment(appointment);
        existingPrescription.setDoctor(doctor);
        existingPrescription.setPatient(patient);
        existingPrescription.setHospital(hospital);

        return prescriptionRepository.save(existingPrescription);
    }

    public List<PrescriptionResponseDTO> getAllPrescriptionDTOs() {
        return prescriptionRepository.findAllWithAppointments().stream()
            .map(p -> new PrescriptionResponseDTO(
                p.getId(),
                p.getMedicineDetails(),
                p.getAppointment() != null ? p.getAppointment().getId() : null,
                p.getDoctor() != null ? p.getDoctor().getId() : null,
                p.getPatient() != null ? p.getPatient().getId() : null,
                p.getHospital() != null ? p.getHospital().getId() : null
            ))
            .collect(Collectors.toList());
    }

    public Optional<Prescription> getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id);
    }

    public List<Prescription> getPrescriptionsByDoctorId(Long doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }

    public List<Prescription> getPrescriptionsByPatientId(Long patientId) {
        return prescriptionRepository.findByPatientId(patientId);
    }

    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }
}
