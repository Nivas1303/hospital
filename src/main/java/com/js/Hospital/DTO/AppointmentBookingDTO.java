package com.js.Hospital.DTO;

public class AppointmentBookingDTO {
    private Long doctorId;
    private Long patientId;
    private Long hospitalId;

    public AppointmentBookingDTO() {}

    public AppointmentBookingDTO(Long doctorId, Long patientId, Long hospitalId) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.hospitalId = hospitalId;
    }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
}
