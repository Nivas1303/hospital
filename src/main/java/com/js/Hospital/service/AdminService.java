package com.js.Hospital.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.js.Hospital.DTO.AdminDTO;
import com.js.Hospital.model.Admin;
import com.js.Hospital.repository.AdminRepository;
import java.util.*;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ChangeLogService changeLogService;

    public Admin createAdmin(Admin admin) {
        if (adminRepository.findByHospitalId(admin.getHospital().getId()).isPresent()) {
            throw new RuntimeException("Admin already exists for this hospital");
        }
        return adminRepository.save(admin);
    }

    public Admin updateAdmin(Long id, Admin updatedAdmin) {
        return adminRepository.findById(id).map(admin -> {
            String oldState = admin.toString();

            admin.setUsername(updatedAdmin.getUsername());
            admin.setEmail(updatedAdmin.getEmail());
            admin.setPassword(updatedAdmin.getPassword());

            Admin savedAdmin = adminRepository.save(admin);

            changeLogService.logChange("Admin", id, "UPDATE", admin.getUsername(),
                    "Old: " + oldState + ", New: " + savedAdmin.toString());

            return savedAdmin;
        }).orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    public void deleteAdmin(Long id) {
        Admin admin = adminRepository.findById(id).orElseThrow(() -> new RuntimeException("Admin not found"));
        adminRepository.delete(admin);
        changeLogService.logChange("Admin", id, "DELETE", admin.getUsername(), "Deleted admin record");
    }

    public List<AdminDTO> getAllAdminDTOs() {
        List<Admin> admins = adminRepository.findAll();
        List<AdminDTO> dtos = new ArrayList<>();

        for (Admin admin : admins) {
            AdminDTO dto = new AdminDTO();
            dto.setId(admin.getId());
            dto.setUsername(admin.getUsername());
            dto.setEmail(admin.getEmail()); 
            dto.setPassword(admin.getPassword());

            if (admin.getHospital() != null) {
                dto.setHospitalId(admin.getHospital().getId()); 
            }

            dtos.add(dto);
        }

        return dtos;
    }


    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Optional<Admin> getAdminById(Long id) {
        return adminRepository.findById(id);
    }
}
