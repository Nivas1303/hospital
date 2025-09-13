package com.js.Hospital.service;

import com.js.Hospital.model.Appointment;
import com.js.Hospital.model.Doctor;
import com.js.Hospital.model.Patient;
import com.js.Hospital.model.Hospital;
import com.js.Hospital.repository.AppointmentRepository;
import com.js.Hospital.repository.DoctorRepository;
import com.js.Hospital.repository.PatientRepository;
import com.js.Hospital.repository.HospitalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment bookAppointment(Long doctorId, Long patientId, Long hospitalId, LocalDateTime appointmentDateTime) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() -> new RuntimeException("Hospital not found"));

        LocalDate date = appointmentDateTime.toLocalDate();
        int dailyId = appointmentRepository.countByAppointmentDateTimeBetween(
                date.atStartOfDay(), date.plusDays(1).atStartOfDay()
        ) + 1;

        Appointment appointment = new Appointment(doctor, patient, appointmentDateTime, dailyId, hospital);
        appointment.setIsCompleted(false); 

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByDate(String dateStr) {
        LocalDate date = LocalDate.parse(dateStr); 
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();

        return appointmentRepository.findByAppointmentDateTimeBetween(startOfDay, endOfDay);
    }

    public void markAsDone(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Appointment not found"));
        appointment.setIsCompleted(true);
        appointmentRepository.save(appointment);
    }
    
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getAppointmentsByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public List<Appointment> getAppointmentsByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found");
        }
        appointmentRepository.deleteById(id);
    }

    public Appointment updateAppointment(Long id, Appointment updated) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        existing.setDoctor(updated.getDoctor());
        existing.setPatient(updated.getPatient());
        existing.setAppointmentDateTime(updated.getAppointmentDateTime());
        existing.setHospital(updated.getHospital());

        LocalDate newDate = updated.getAppointmentDateTime().toLocalDate();
        int newDailyId = appointmentRepository.countByAppointmentDateTimeBetween(
                newDate.atStartOfDay(), newDate.plusDays(1).atStartOfDay()
        ) + 1;
        existing.setDailyId(newDailyId);

        return appointmentRepository.save(existing);
    }
}
