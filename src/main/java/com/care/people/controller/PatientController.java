package com.care.people.controller;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.service.impl.PatientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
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
    public PatientResponseDto savePatient (@RequestBody PatientRequestDto patientrequestDto){
        return patientServiceImpl.savePatient(patientrequestDto);
    }

    @GetMapping("/patients/{id}")
    public PatientResponseDto fetchPatientDetails(@PathVariable int id){
        return patientServiceImpl.getById(id);
    }

    @PutMapping("/patients/{id}")
    public PatientResponseDto updatePatient(@RequestBody PatientRequestDto patientDto,@PathVariable int id){
        return patientServiceImpl.updatePatientInfo(id,patientDto);
    }


}
