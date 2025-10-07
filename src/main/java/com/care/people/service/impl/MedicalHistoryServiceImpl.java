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

  public  MedicalHistoryServiceImpl(MedicalHistoryRepository medicalHistoryRepository){
        this.medicalHistoryRepository = medicalHistoryRepository;
    }

    @Override
    public MedicalHistoryResponseDto getById(Integer id) {
        MedicalHistory medicalHistoryRepo = medicalHistoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
        MedicalHistoryResponseDto medicalHistoryResponseDto = new MedicalHistoryResponseDto();
        medicalHistoryResponseDto.setId(medicalHistoryRepo.getId());
        medicalHistoryResponseDto.setPatientId(medicalHistoryRepo.getPatientId());
        medicalHistoryResponseDto.setRecordDate(medicalHistoryRepo.getRecordDate());
        medicalHistoryResponseDto.setVisitNotes(medicalHistoryRepo.getVisitNotes());
        medicalHistoryResponseDto.setPrescriptionSummary(medicalHistoryRepo.getPrescriptionSummary());
        medicalHistoryResponseDto.setDisease(medicalHistoryRepo.getDisease());
        return medicalHistoryResponseDto;
    }

    @Override
    public MedicalHistoryResponseDto addMedicalHistory(MedicalHistoryRequestDto medicalHistoryRequestDto) {
      MedicalHistory medicalHistory = new MedicalHistory();
      medicalHistory.setPatientId(medicalHistoryRequestDto.getPatientId());
      medicalHistory.setDisease(medicalHistoryRequestDto.getDisease());
      medicalHistory.setPrescriptionSummary(medicalHistoryRequestDto.getPrescriptionSummary());
      medicalHistory.setVisitNotes(medicalHistoryRequestDto.getVisitNotes());
      medicalHistory.setRecordDate(medicalHistoryRequestDto.getRecordDate());

        MedicalHistory medicalHistoryRepo = medicalHistoryRepository.save(medicalHistory);
        MedicalHistoryResponseDto medicalHistoryResponseDto = new MedicalHistoryResponseDto();
        medicalHistoryResponseDto.setId(medicalHistoryRepo.getId());
        medicalHistoryResponseDto.setVisitNotes(medicalHistoryRepo.getVisitNotes());
        medicalHistoryResponseDto.setPrescriptionSummary(medicalHistoryRepo.getPrescriptionSummary());
        medicalHistoryResponseDto.setPatientId(medicalHistoryRepo.getPatientId());
        medicalHistoryResponseDto.setDisease(medicalHistoryRepo.getDisease());
        medicalHistoryResponseDto.setRecordDate(medicalHistoryRepo.getRecordDate());


        return medicalHistoryResponseDto;
    }
}
