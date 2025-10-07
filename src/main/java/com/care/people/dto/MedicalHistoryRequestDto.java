package com.care.people.dto;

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

    int patientId;
    LocalDate recordDate;
    String visitNotes;
    String disease;
    String prescriptionSummary;

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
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
