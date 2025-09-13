package com.js.Hospital.DTO;

public class PrescriptionResponseDTO {
    private Long id;
    private String medicineDetails;
    private Long appointmentId;
    private Long doctorId;
    private Long patientId;
    private Long hospitalId;

    public PrescriptionResponseDTO() {}

    public PrescriptionResponseDTO(Long id, String medicineDetails, Long appointmentId, Long doctorId, Long patientId,Long hospitalId) {
        this.id = id;
        this.medicineDetails = medicineDetails;
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.hospitalId = hospitalId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicineDetails() {
        return medicineDetails;
    }

    public void setMedicineDetails(String medicineDetails) {
        this.medicineDetails = medicineDetails;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getHospitalId() {
    	return hospitalId;
    }

    public void setHospitalId(Long hospitalId) {
    	this.hospitalId = hospitalId;
    }

}