package com.js.Hospital.DTO;

public class DoctorResponseDTO {
    private String message;

    public DoctorResponseDTO() {}

    public DoctorResponseDTO(String message) {
        this.message = message;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}