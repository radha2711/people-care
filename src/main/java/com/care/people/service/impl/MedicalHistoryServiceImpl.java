package com.care.people.service.impl;

import com.care.people.dto.MedicalHistoryRequestDto;
import com.care.people.dto.MedicalHistoryResponseDto;
import com.care.people.entity.MedicalHistory;
import com.care.people.repository.MedicalHistoryRepository;
import com.care.people.service.MedicalHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicalHistoryServiceImpl implements MedicalHistoryService {

    @Autowired
    MedicalHistoryRepository medicalHistoryRepository;

    @Override
    public MedicalHistoryResponseDto getById(Integer id) {
        MedicalHistory medicalHistoryRepo = medicalHistoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
        MedicalHistoryResponseDto medicalHistoryResponseDto = new MedicalHistoryResponseDto();
        medicalHistoryResponseDto.setId(medicalHistoryRepo.getId());
        medicalHistoryResponseDto.setPatientId(medicalHistoryRepo.getPatient_id());
        medicalHistoryResponseDto.setRecordDate(medicalHistoryRepo.getRecord_date());
        medicalHistoryResponseDto.setVisitNotes(medicalHistoryRepo.getVisit_notes());
        medicalHistoryResponseDto.setPrescriptionSummary(medicalHistoryRepo.getPrescription_summary());
        medicalHistoryResponseDto.setDisease(medicalHistoryRepo.getDisease());
        return medicalHistoryResponseDto;
    }

    @Override
    public MedicalHistoryResponseDto updateMedicalHistory(int id, MedicalHistoryRequestDto medicalHistoryRequestDto) {
        MedicalHistory medicalHistoryRepo = medicalHistoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
        medicalHistoryRepo.setVisit_notes(medicalHistoryRequestDto.getVisitNotes());
        medicalHistoryRepo.setPrescription_summary(medicalHistoryRequestDto.getPrescriptionSummary());
        medicalHistoryRepository.save(medicalHistoryRepo);
        MedicalHistoryResponseDto medicalHistoryResponseDto = new MedicalHistoryResponseDto();
        medicalHistoryResponseDto.setId(medicalHistoryRepo.getId());
        medicalHistoryResponseDto.setPatientId(medicalHistoryRepo.getPatient_id());
        medicalHistoryResponseDto.setDisease(medicalHistoryRepo.getDisease());
        medicalHistoryResponseDto.setPrescriptionSummary(medicalHistoryRepo.getPrescription_summary());
        medicalHistoryResponseDto.setRecordDate(medicalHistoryRepo.getRecord_date());
        medicalHistoryResponseDto.setVisitNotes(medicalHistoryRepo.getVisit_notes());

        return medicalHistoryResponseDto;
    }
}
