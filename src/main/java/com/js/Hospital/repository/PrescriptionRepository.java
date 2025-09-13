package com.js.Hospital.repository;

import com.js.Hospital.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByDoctorId(Long doctorId);
    List<Prescription> findByPatientId(Long patientId);
    @Query("SELECT p FROM Prescription p JOIN FETCH p.appointment")
    List<Prescription> findAllWithAppointments();
    @Query("SELECT p FROM Prescription p WHERE p.hospital.id = :hospitalId")
    List<Prescription> findPrescriptionsByHospitalId(@Param("hospitalId") Long hospitalId);
}
