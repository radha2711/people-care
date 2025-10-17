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

public PatientServiceImpl(PatientRepository patientRepository){
    this.patientRepository = patientRepository;
}


    @Override
    public PatientResponseDto savePatient(PatientRequestDto patientRequestDto) {
        if (patientRepository.existsByUserId(patientRequestDto.getUserId())) {
            throw new RuntimeException(
                    "Patient with userId %d already exists".formatted(patientRequestDto.getUserId()));
        }
         Patient patient =new Patient();
         patient.setUserId(patientRequestDto.getUserId());
         patient.setFirstName(patientRequestDto.getFirstName());
         patient.setLastName(patientRequestDto.getLastName());
         patient.setDob(patientRequestDto.getDob());
         patient.setGender((patientRequestDto.getGender()));
         patient.setContactInfo(patientRequestDto.getContactInfo());
         patient.setAddress(patientRequestDto.getAddress());
         patient.setCreatedAt(patientRequestDto.getCreatedAt());
         patient.setUpdatedAt(patientRequestDto.getUpdatedAt());
         patient.setPatientType(patientRequestDto.getPatientType());


         Patient patientRepo = patientRepository.save(patient);

         PatientResponseDto patientResponseDto = new PatientResponseDto();
        patientResponseDto.setId(patientRepo.getId());
        patientResponseDto.setUserId(patientRepo.getUserId());
        patientResponseDto.setFirstName(patientRepo.getFirstName());
        patientResponseDto.setLastName(patientRepo.getLastName());
        patientResponseDto.setAddress(patientRepo.getAddress());
        patientResponseDto.setContactInfo(patientRepo.getContactInfo());
        patientResponseDto.setDob(patientRepo.getDob());
        patientResponseDto.setGender(patientRepo.getGender());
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
        patientResponseDto.setUserId(patientRepo.getUserId());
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
    public PatientResponseDto updatePatientInfo(int id, PatientRequestDto patientRequestDto) {


       Patient patientRepo = patientRepository.findById(id).orElseThrow( () -> new RuntimeException("Patient not found with id: " + id));
        patientRepo.setUserId(patientRequestDto.getUserId());
        patientRepo.setFirstName(patientRequestDto.getFirstName());
        patientRepo.setLastName(patientRequestDto.getLastName());
        patientRepo.setAddress(patientRequestDto.getAddress());
        patientRepo.setGender(patientRequestDto.getGender());
        patientRepo.setDob(patientRequestDto.getDob());
        patientRepo.setPatientType(patientRequestDto.getPatientType());
        patientRepo.setContactInfo(patientRequestDto.getContactInfo());
        patientRepo.setCreatedAt(patientRequestDto.getCreatedAt());
        patientRepo.setUpdatedAt(patientRequestDto.getUpdatedAt());

       Patient updatedRepo = patientRepository.save(patientRepo);
       PatientResponseDto patientResponseDto = new PatientResponseDto();
       patientResponseDto.setId(updatedRepo.getId());
       patientResponseDto.setFirstName(updatedRepo.getFirstName());
       patientResponseDto.setLastName(updatedRepo.getLastName());
       patientResponseDto.setDob(updatedRepo.getDob());
       patientResponseDto.setGender(updatedRepo.getGender());
       patientResponseDto.setAddress(updatedRepo.getAddress());
       patientResponseDto.setContactInfo(updatedRepo.getContactInfo());
       patientResponseDto.setPatientType(updatedRepo.getPatientType());
       patientResponseDto.setUpdatedAt(updatedRepo.getUpdatedAt());
       patientResponseDto.setCreatedAt(updatedRepo.getCreatedAt());
        return patientResponseDto;
    }
}
