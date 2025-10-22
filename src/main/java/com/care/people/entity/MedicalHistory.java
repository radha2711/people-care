package com.care.people.entity;

import jakarta.persistence.*;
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
    @Column(name = "patient_id", insertable = false, updatable = false)
    String patientId;
    LocalDate recordDate;
    String disease;
    String prescriptionSummary;
    String visitNotes;
    @OneToOne
    @JoinColumn(name = "patient_id") // PK and FK are the same column
    private Patient patient;

    public MedicalHistory() {
    }


    public MedicalHistory(int id, String patientId, String disease, String prescriptionSummary, String visitNotes) {
        this.id = id;
        this.patientId = patientId;
        this.recordDate = LocalDate.now();
        this.disease = disease;
        this.prescriptionSummary = prescriptionSummary;
        this.visitNotes = visitNotes;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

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
