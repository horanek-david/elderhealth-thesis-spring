package com.thesis.elderhealth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.UserMedicineInStock;

@Repository
public interface UserMedicineInStockRepository extends JpaRepository<UserMedicineInStock, Long>{

    @Query(value = """
            SELECT id, (amount * -1) AS amount, expiring_date, in_stock_date, um_id, batch_id FROM usermedicineinstock
            WHERE um_id IN (:umIds) AND amount < 0 AND DATE(in_stock_date) = CURDATE() 
            """, 
            nativeQuery = true)
    List<UserMedicineInStock> findAllTodaysMedicineByUmId(@Param("umIds") List<Long> userMedicineId);

}
