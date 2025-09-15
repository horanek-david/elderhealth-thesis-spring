package com.thesis.elderhealth.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.MedicineInStock;
import com.thesis.elderhealth.models.projections.MedicineInStockProjection;
import com.thesis.elderhealth.models.projections.MedicineInStockTotalAmountProjection;

@Repository
public interface MedicineInStockRepository extends JpaRepository<MedicineInStock, Long>{
    
    @Query(
        value = "SELECT ums.in_stock_date, m.nev AS medicine_name, m.kiszereles AS packaging, um.id AS um_id, ums.amount, ums.expiring_date " +
                "FROM elderhealth.medicine AS m " +
                "LEFT JOIN elderhealth.user_medicine AS um ON m.id = um.medicine_id " +
                "LEFT JOIN elderhealth.usermedicineinstock AS ums ON ums.um_id = um.id " +
                "WHERE um.user_id = :userId AND amount IS NOT NULL;", 
        nativeQuery = true
    )
    List<MedicineInStockProjection> getMedicineAmountOfUser(@Param("userId") Long userId);

    @Query(
        value = "SELECT m.nev AS medicine_name, m.kiszereles AS packaging, um.id AS um_id, SUM(ums.amount) AS amount " +
                "FROM elderhealth.medicine AS m " +
                "LEFT JOIN elderhealth.user_medicine AS um ON m.id = um.medicine_id " +
                "LEFT JOIN elderhealth.usermedicineinstock AS ums ON ums.um_id = um.id " +
                "WHERE um.user_id = :userId AND amount IS NOT NULL AND ums.expiring_date > NOW() GROUP BY um_id;", 
        nativeQuery = true
    )
    List<MedicineInStockTotalAmountProjection> getSumOfMedicine(@Param("userId") Long userId);

}
