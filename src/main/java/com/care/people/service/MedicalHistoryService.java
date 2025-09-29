package com.care.people.service;

import com.care.people.dto.MedicalHistoryRequestDto;
import com.care.people.dto.MedicalHistoryResponseDto;

public interface MedicalHistoryService {
    MedicalHistoryResponseDto getById(Integer id);
    MedicalHistoryResponseDto updateMedicalHistory(int id, MedicalHistoryRequestDto medicalHistoryRequestDto);
}
