
package com.js.Hospital.DTO;


public class PrescriptionRequestDTO {
    private String medicineDetails;
    private Long doctorId;
    private Long patientId;
    private Long appointmentId;
    private Long hospitalId;


    public PrescriptionRequestDTO() {}

    public PrescriptionRequestDTO(String medicineDetails, Long appointmentId, Long doctorId, Long patientId, Long hospitalId) {
        this.medicineDetails = medicineDetails;
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.hospitalId = hospitalId;
    }


    public String getMedicineDetails() { return medicineDetails; }
    public void setMedicineDetails(String medicineDetails) { this.medicineDetails = medicineDetails; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
}


