package com.care.people.repository;

import com.care.people.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Integer> {
    boolean existsByUserId(Integer userId);
}
