package com.thesis.elderhealth.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.Medicine;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long>{

    Optional<Medicine> findByName(String name);

    List<Medicine> findByNameContainingIgnoreCase(String name);
}
