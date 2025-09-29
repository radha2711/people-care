package com.care.people.service.impl;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.entity.Patient;
import com.care.people.repository.PatientRepository;
import com.care.people.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

@Autowired
    PatientRepository patientRepository;

    @Override
    public PatientResponseDto savePatient(PatientRequestDto patientRequestDto) {
         Patient patient =new Patient();

         patient.setFirstName(patientRequestDto.getFirstName());
         patient.setLastName(patientRequestDto.getLastName());
         patient.setDob(patientRequestDto.getDob());

         Patient patientRepo = patientRepository.save(patient);

         PatientResponseDto patientResponseDto = new PatientResponseDto();
        patientResponseDto.setId(patientRepo.getId());
        patientResponseDto.setPatientType(patientRepo.getPatientType());
        patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());
        patientResponseDto.setUpdatedAt(patientRepo.getUpdatedAt());

        return patientResponseDto;
    }

    @Override
    public PatientResponseDto getById(int id) {

        Patient patientRepo = patientRepository.findById(id).orElseThrow( () -> new RuntimeException("Patient not found with id: " + id));

        PatientResponseDto patientResponseDto = new PatientResponseDto();
        patientResponseDto.setId(patientRepo.getId());
        patientResponseDto.setPatientType(patientRepo.getPatientType());
        patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());
        patientResponseDto.setUpdatedAt(patientRepo.getUpdatedAt());

        return patientResponseDto;
    }

    @Override
    public PatientResponseDto updatePatientInfo(int id, PatientRequestDto patientRequestDto) {


       Patient patientRepo = patientRepository.findById(id).orElseThrow( () -> new RuntimeException("Patient not found with id: " + id));

        patientRepo.setFirstName(patientRequestDto.getFirstName());
        patientRepo.setLastName(patientRequestDto.getLastName());
        patientRepo.setAddress(patientRequestDto.getAddress());
        patientRepo.setContactInfo(patientRequestDto.getContactInfo());

        patientRepository.save(patientRepo);
       PatientResponseDto patientResponseDto = new PatientResponseDto();
       patientResponseDto.setId(patientRepo.getId());
       patientResponseDto.setFirstName(patientRepo.getFirstName());
       patientResponseDto.setLastName(patientRepo.getLastName());
       patientResponseDto.setAddress(patientRepo.getAddress());
       patientResponseDto.setContactInfo(patientRepo.getContactInfo());
       patientResponseDto.setPatientType(patientRepo.getPatientType());
       patientResponseDto.setUpdatedAt(patientRepo.getUpdatedAt());
       patientResponseDto.setCreatedAt(patientRepo.getCreatedAt());
        return patientResponseDto;
    }
}
