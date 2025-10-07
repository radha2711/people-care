package com.care.people.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter


public class MedicalHistory {
    @Id
    @GeneratedValue
    int id;
    int patientId;
    LocalDate recordDate;
    String disease;
    String prescriptionSummary;
    String visitNotes;

    public MedicalHistory() {
    }


    public MedicalHistory(int id, int patientId, String disease, String prescriptionSummary, String visitNotes) {
        this.id = id;
        this.patientId = patientId;
        this.recordDate = LocalDate.now();
        this.disease = disease;
        this.prescriptionSummary = prescriptionSummary;
        this.visitNotes = visitNotes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getPrescriptionSummary() {
        return prescriptionSummary;
    }

    public void setPrescriptionSummary(String prescriptionSummary) {
        this.prescriptionSummary = prescriptionSummary;
    }

    public String getVisitNotes() {
        return visitNotes;
    }

    public void setVisitNotes(String visitNotes) {
        this.visitNotes = visitNotes;
    }

    @Override
    public String toString() {
        return "MedicalHistory{" +
                "id=" + id +
                ", patientId=" + patientId +
                ", recordDate=" + recordDate +
                ", disease='" + disease + '\'' +
                ", prescriptionSummary='" + prescriptionSummary + '\'' +
                ", visitNotes='" + visitNotes + '\'' +
                '}';
    }
}
