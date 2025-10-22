package com.care.people.dto;

import com.care.people.util.PatientType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class PatientUpdateRequestDto {
    @NotNull(message = "patient type is required")
    PatientType patientType;
    @NotNull(message = "mobile number is required")
    @Pattern(
            regexp = "^[7-9]\\d{9}$",
            message = "mobile number must be 10 digits and start with 6, 7, 8, or 9"
    )
    String contactInfo;
    String address;

    public PatientUpdateRequestDto(PatientType patientType, String contactInfo, String address) {
        this.patientType = patientType;
        this.contactInfo = contactInfo;
        this.address = address;
    }

    public PatientUpdateRequestDto() {
    }

    public PatientType getPatientType() {
        return patientType;
    }

    public void setPatientType(PatientType patientType) {
        this.patientType = patientType;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "PatientUpdateRequestDto{" +
                "patientType=" + patientType +
                ", contactInfo='" + contactInfo + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
