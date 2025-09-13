package com.js.Hospital.DTO;

public class PatientResponseDTO {
    private String message;

    public PatientResponseDTO() {}

    public PatientResponseDTO(String message) {
        this.message = message;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
