package com.thesis.elderhealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.Medicine;

@Repository
public interface UserMedicineUsedRepository extends JpaRepository<Medicine, Long>{

}
