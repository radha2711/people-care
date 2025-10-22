package com.care.people.repository;

import com.care.people.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient,Integer> {
    boolean existsByContactInfo(String contactInfo);
    Optional<Patient> findByContactInfo(String contactInfo);
    Optional<String> findIdByContactInfo(String mobile);
}
