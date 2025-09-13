package com.js.Hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.js.Hospital.model.Doctor;
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
