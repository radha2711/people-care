package com.care.people.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MedicalHistoryResponseDto {

    int id;
    String patientId;
    LocalDate recordDate;
    String disease;
    String visitNotes;
    String prescriptionSummary;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public String getPrescriptionSummary() {
        return prescriptionSummary;
    }

    public void setPrescriptionSummary(String prescriptionSummary) {
        this.prescriptionSummary = prescriptionSummary;
    }
    public String getDisease() {
        return disease;
    }
    public void setDisease(String disease){
        this.disease = disease;
    }

    @Override
    public String toString() {
        return "MedicalHistoryResponseDto{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", recordDate=" + recordDate +
                ", disease=" + disease +
                ", visitNotes='" + visitNotes + '\'' +
                ", prescriptionSummary='" + prescriptionSummary + '\'' +
                '}';
    }
}
