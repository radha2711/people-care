package com.care.people.dto;

import com.care.people.util.Gender;
import com.care.people.util.PatientType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
public class PatientRequestDto {

        @NotBlank(message = " first name is required")
        String firstName;
        @NotBlank(message = "last name is required")
        String lastName;
       @Past(message = "date of birth must be in the past")
       @NotNull(message = "date of birth is required")
       LocalDate dob;
       @NotNull(message = "gender is required")
        Gender gender;
    @NotNull(message = "patient type is required")
        PatientType patientType;
    @NotNull(message = "mobile number is required")
    @Pattern(
            regexp = "^[7-9]\\d{9}$",
            message = "mobile number must be 10 digits and start with 6, 7, 8, or 9"
    )
        String contactInfo;
       @Column(columnDefinition = "text")
        String address;


    public PatientRequestDto() {
    }

    public PatientRequestDto( String firstName, String lastName, LocalDate dob, Gender gender, PatientType patientType, String contactInfo, String address) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.gender = gender;
        this.patientType = patientType;
        this.contactInfo = contactInfo;
        this.address = address;

    }



    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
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


}
