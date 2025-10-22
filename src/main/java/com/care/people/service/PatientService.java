package com.care.people.service;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.dto.PatientUpdateRequestDto;


public interface PatientService {
PatientResponseDto savePatient(PatientRequestDto patientRequestDto);

PatientResponseDto getById(int id );

PatientResponseDto updatePatientInfo(int id, PatientUpdateRequestDto patientUpdateRequestDto );
}

