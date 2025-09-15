package com.thesis.elderhealth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.UserMedicine;

import jakarta.transaction.Transactional;

@Repository
public interface UserMedicineRepository extends JpaRepository<UserMedicine, Long>{

    List<UserMedicine> findAllByUserId(Long userId);

    @Modifying
    @Transactional
    void deleteByUserIdAndMedicineId(Long userId, Long medicineId);

}
