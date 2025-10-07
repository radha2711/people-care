package com.care.people.controller;

import com.care.people.dto.MedicalHistoryRequestDto;
import com.care.people.dto.MedicalHistoryResponseDto;
import com.care.people.service.MedicalHistoryService;
import com.care.people.service.impl.MedicalHistoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@Controller
public class MedicalHistoryController {

    @Autowired
    MedicalHistoryServiceImpl medicalHistoryImpl;

    public MedicalHistoryController(MedicalHistoryServiceImpl medicalHistoryImpl){
        this.medicalHistoryImpl = medicalHistoryImpl;
    }

    @GetMapping("patients/{id}/history")
    public MedicalHistoryResponseDto fetchMedicalHistory(@PathVariable Integer id){
        return medicalHistoryImpl.getById(id);
    }

    @PostMapping("patients/{id}/history")
    public  MedicalHistoryResponseDto saveMedicalHistory(@PathVariable int id, @RequestBody MedicalHistoryRequestDto medicalHistoryRequestDto){
        return medicalHistoryImpl.addMedicalHistory(medicalHistoryRequestDto);
    }
}
