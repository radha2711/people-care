package com.care.people.service.impl;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.dto.PatientUpdateRequestDto;
import com.care.people.entity.Patient;
import com.care.people.exception.DuplicateMobileException;
import com.care.people.exception.PatientNotFoundException;
import com.care.people.repository.PatientRepository;
import com.care.people.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

@Autowired
PatientRepository patientRepository;

public PatientServiceImpl(PatientRepository patientRepository){
    this.patientRepository = patientRepository;
}


    @Override
    public PatientResponseDto savePatient(PatientRequestDto patientRequestDto) {
        // 1. Check if the contact number already exists
        patientRepository.findByContactInfo(patientRequestDto.getContactInfo())
                .ifPresent(existing -> {
                    String msg = String.format(
                            "This contact number is already registered with patient ID %d",
                            existing.getId()
                    );
                    throw new DuplicateMobileException(msg);
                });

         Patient patient =new Patient();

         patient.setFirstName(patientRequestDto.getFirstName());
         patient.setLastName(patientRequestDto.getLastName());
         patient.setDob(patientRequestDto.getDob());
         patient.setGender((patientRequestDto.getGender()));
         patient.setContactInfo(patientRequestDto.getContactInfo());
         patient.setAddress(patientRequestDto.getAddress());
         patient.setPatientType(patientRequestDto.getPatientType());
         patient.setUpdatedAt(LocalDateTime.now());
         patient.setCreatedAt(LocalDateTime.now());

        Patient patientRepo = patientRepository.save(patient);
        String code = String.format("ptn_%04d", patient.getId());

         patientRepo.setPatientId(code);
         patientRepository.save(patientRepo);

         PatientResponseDto patientResponseDto = new PatientResponseDto();

        patientResponseDto.setId(patientRepo.getId());
        patientResponseDto.setPatientId(patientRepo.getPatientId());
        patientResponseDto.setFirstName(patientRepo.getFirstName());
        patientResponseDto.setLastName(patientRepo.getLastName());
        patientResponseDto.setAddress(patientRepo.getAddress());
        patientResponseDto.setContactInfo(patientRepo.getContactInfo());
        patientResponseDto.setDob(patientRepo.getDob());
        patientResponseDto.setGender(patientRepo.getGender());
        patientResponseDto.setPatientType(patientRepo.getPatientType());
        patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());
        patientResponseDto.setUpdatedAt(LocalDateTime.now());

        return patientResponseDto;
    }

    @Override
    public PatientResponseDto getById(int id) {

        Patient patientRepo = patientRepository.findById(id).orElseThrow( () -> new PatientNotFoundException(id));

        PatientResponseDto patientResponseDto = new PatientResponseDto();
        patientResponseDto.setId(patientRepo.getId());
        patientResponseDto.setPatientId(patientRepo.getPatientId());
        patientResponseDto.setFirstName(patientRepo.getFirstName());
        patientResponseDto.setLastName(patientRepo.getLastName());
        patientResponseDto.setDob(patientRepo.getDob());
        patientResponseDto.setGender(patientRepo.getGender());
        patientResponseDto.setPatientType(patientRepo.getPatientType());
        patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());
        patientResponseDto.setUpdatedAt(patientRepo.getUpdatedAt());
        patientResponseDto.setContactInfo(patientRepo.getContactInfo());
        patientResponseDto.setAddress(patientRepo.getAddress());

        return patientResponseDto;
    }

    @Override
    public PatientResponseDto updatePatientInfo(int id, PatientUpdateRequestDto patientUpdateRequestDto) {


       Patient patientRepo = patientRepository.findById(id).orElseThrow( () -> new PatientNotFoundException(id));
        patientRepo.setAddress(patientUpdateRequestDto.getAddress());
        patientRepo.setPatientType(patientUpdateRequestDto.getPatientType());
        patientRepo.setContactInfo(patientUpdateRequestDto.getContactInfo());

       Patient updatedRepo = patientRepository.save(patientRepo);
       PatientResponseDto patientResponseDto = new PatientResponseDto();
       patientResponseDto.setId(patientRepo.getId());
       patientResponseDto.setPatientId(patientRepo.getPatientId());
       patientResponseDto.setFirstName(patientRepo.getFirstName());
       patientResponseDto.setLastName(patientRepo.getLastName());
       patientResponseDto.setDob(patientRepo.getDob());
       patientResponseDto.setGender(patientRepo.getGender());
       patientResponseDto.setAddress(updatedRepo.getAddress());
       patientResponseDto.setContactInfo(updatedRepo.getContactInfo());
       patientResponseDto.setPatientType(updatedRepo.getPatientType());
       patientResponseDto.setUpdatedAt(updatedRepo.getUpdatedAt());
       patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());

        return patientResponseDto;
    }
}
