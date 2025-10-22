package com.care.people.controller;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.dto.PatientUpdateRequestDto;
import com.care.people.service.impl.PatientServiceImpl;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/people-care/req")
public class PatientController {

    @Autowired
    PatientServiceImpl patientServiceImpl;

    public PatientController(PatientServiceImpl patientServiceImpl){
        this.patientServiceImpl = patientServiceImpl;
    }

    @PostMapping("/patients")
    public ResponseEntity<PatientResponseDto> savePatient (@Valid @RequestBody PatientRequestDto patientrequestDto){
        return ResponseEntity.status(201).body(patientServiceImpl.savePatient(patientrequestDto));
    }

    @GetMapping("/patients/{id}")
    public ResponseEntity<PatientResponseDto> fetchPatientDetails(@PathVariable int id){
        return ResponseEntity.ok(patientServiceImpl.getById(id));
    }

    @PutMapping("/patients/{id}")
    public ResponseEntity<PatientResponseDto> updatePatient(@Valid @RequestBody PatientUpdateRequestDto patientUpdateDto, @PathVariable int id){
        return ResponseEntity.ok(patientServiceImpl.updatePatientInfo(id,patientUpdateDto));
    }


}
