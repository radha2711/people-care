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

    int id;
    LocalDate recordDate;
    String visitNotes;
    String disease;
    String prescriptionSummary;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
                "id=" + id +
                ", recordDate=" + recordDate +
                ", visitNotes='" + visitNotes + '\'' +
                ", disease='" + disease + '\'' +
                ", prescriptionSummary='" + prescriptionSummary + '\'' +
                '}';
    }
}
