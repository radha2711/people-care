package com.care.people.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicalHistoryRequestDto {

    String patientId;
    @NotNull(message = "date of record is required")
    LocalDate recordDate;
    @NotBlank
    String visitNotes;
    @NotBlank
    String disease;
    @NotBlank
    String prescriptionSummary;

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public LocalDate getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(LocalDate recordDate) {
        this.recordDate = recordDate;
    }

    public String getVisitNotes() {
        return visitNotes;
    }

    public void setVisitNotes(String visitNotes) {
        this.visitNotes = visitNotes;
    }
    public String getDisease(){
        return disease;
    }
    public void setDisease(String disease){
        this.disease = disease;
    }

    public String getPrescriptionSummary() {
        return prescriptionSummary;
    }

    public void setPrescriptionSummary(String prescriptionSummary) {
        this.prescriptionSummary = prescriptionSummary;
    }

    @Override
    public String toString() {
        return "MedicalHistoryRequestDto{" +
                "patentId=" + patientId +
                ", recordDate=" + recordDate +
                ", visitNotes='" + visitNotes + '\'' +
                ", disease='" + disease + '\'' +
                ", prescriptionSummary='" + prescriptionSummary + '\'' +
                '}';
    }
}
