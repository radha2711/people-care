package com.care.people.controller;


import com.care.people.dto.PatientRequestDto;
import com.care.people.dto.PatientResponseDto;
import com.care.people.dto.PatientUpdateRequestDto;
import com.care.people.entity.Patient;
import com.care.people.service.impl.PatientServiceImpl;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/getAllPatients")
    public ResponseEntity<List<Patient>> fetchAllPatients(){
        List<Patient> allPatients = patientServiceImpl.getAllPatients();
        return ResponseEntity.ok(allPatients);
    }

    @GetMapping("/{field}")
    public ResponseEntity<List<Patient>> sortByField(@PathVariable String field){
        return ResponseEntity.ok(patientServiceImpl.sortingFields(field));
    }

    @GetMapping("/pagination")
    public ResponseEntity<Page<Patient>> pagination(){
        return ResponseEntity.ok(patientServiceImpl.pagination());
    }

    @GetMapping("/pageWithOffset/{offset}/{pageSize}")
    public ResponseEntity<Page<Patient>> paginationWithOffset(@PathVariable  int offset, @PathVariable int pageSize){
        return ResponseEntity.ok(patientServiceImpl.paginationWithOffset(offset,pageSize));
    }
    @GetMapping("/pageWithDefaultOffset")
    public ResponseEntity<Page<Patient>> paginationWithDefaultOffset(@RequestParam(defaultValue = "0") int offset, @RequestParam(defaultValue = "15") int pageSize){
        return ResponseEntity.ok(patientServiceImpl.paginationWithDefaultOffset(offset,pageSize));
    }


}
