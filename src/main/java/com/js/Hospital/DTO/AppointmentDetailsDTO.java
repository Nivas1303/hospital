package com.js.Hospital.DTO;
import java.time.LocalDateTime;

public class AppointmentDetailsDTO {
    private Long id;
    private LocalDateTime appointmentDateTime;
    private Integer dailyId;
    private Long doctorId;
    private Long patientId;

    public AppointmentDetailsDTO() {}

    public AppointmentDetailsDTO(Long id, LocalDateTime appointmentDateTime, Integer dailyId, Long doctorId, Long patientId) {
        this.id = id;
        this.appointmentDateTime = appointmentDateTime;
        this.dailyId = dailyId;
        this.doctorId = doctorId;
        this.patientId = patientId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }

    public Integer getDailyId() { return dailyId; }
    public void setDailyId(Integer dailyId) { this.dailyId = dailyId; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
}
