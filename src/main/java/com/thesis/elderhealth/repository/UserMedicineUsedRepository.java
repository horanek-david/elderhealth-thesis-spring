package com.thesis.elderhealth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.UserMedicineUsed;

@Repository
public interface UserMedicineUsedRepository extends JpaRepository<UserMedicineUsed, Long>{

    List<UserMedicineUsed> findAllByUmId(Long umId);

}
