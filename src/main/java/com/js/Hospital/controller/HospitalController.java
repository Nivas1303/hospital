package com.js.Hospital.controller;

import com.js.Hospital.model.Hospital;
import com.js.Hospital.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    @Autowired
    private HospitalRepository hospitalRepository;

    @GetMapping("/{id}")
    public Optional<Hospital> getHospitalById(@PathVariable Long id) {
        return hospitalRepository.findById(id);
    }

    @GetMapping
    public Iterable<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }
}

