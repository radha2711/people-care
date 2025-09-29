package com.care.people.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class MedicalHistory {
    @Id
    int id;
    int patient_id;
    LocalDate record_date;
    String disease;
    String prescription_summary;
    String visit_notes;

    public MedicalHistory(int id, int patient_id, LocalDate record_date, String disease, String prescription_summary, String visit_notes) {
        this.id = id;
        this.patient_id = patient_id;
        this.record_date = record_date;
        this.disease = disease;
        this.prescription_summary = prescription_summary;
        this.visit_notes = visit_notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public LocalDate getRecord_date() {
        return record_date;
    }

    public void setRecord_date(LocalDate record_date) {
        this.record_date = record_date;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getPrescription_summary() {
        return prescription_summary;
    }

    public void setPrescription_summary(String prescription_summary) {
        this.prescription_summary = prescription_summary;
    }

    public String getVisit_notes() {
        return visit_notes;
    }

    public void setVisit_notes(String visit_notes) {
        this.visit_notes = visit_notes;
    }

    @Override
    public String toString() {
        return "MedicalHistory{" +
                "id=" + id +
                ", patient_id=" + patient_id +
                ", record_date='" + record_date + '\'' +
                ", disease='" + disease + '\'' +
                ", prescription_summary='" + prescription_summary + '\'' +
                ", visit_notes='" + visit_notes + '\'' +
                '}';
    }
}
