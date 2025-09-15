package com.thesis.elderhealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.UserMedicineInStock;

@Repository
public interface UserMedicineInStockRepository extends JpaRepository<UserMedicineInStock, Long>{

}
