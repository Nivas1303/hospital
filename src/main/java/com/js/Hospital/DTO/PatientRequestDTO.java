
package com.js.Hospital.DTO;

public class PatientRequestDTO {
    private String name;
    private int age;
    private String contact;
    private String address;
    private String email;
    private String password;
    private Long hospitalId; 

    public PatientRequestDTO() {}

    public PatientRequestDTO(String name, int age, String contact, String address, String email, String password, Long hospitalId) {
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.address = address;
        this.email = email;
        this.password = password;
        this.hospitalId = hospitalId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
}
