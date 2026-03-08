package com.thesis.elderhealth.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.thesis.elderhealth.models.MedicineInStock;
import com.thesis.elderhealth.models.projections.MedicineInStockExpiredOrUsed;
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
        value = "SELECT b.id AS batch_id, b.um_id, b.expiring_date, b.in_stock_date, b.amount AS added, COALESCE(c.consumed, 0) AS consumed, " +
                    "CASE " +
                        "WHEN b.expiring_date <= NOW() " +
                            "THEN 0 " +
                        "ELSE (b.amount - COALESCE(c.consumed, 0)) " +
                    "END AS usable_stock " +
                "FROM usermedicineinstock b " +
                "LEFT JOIN ( " +
                    "SELECT batch_id, SUM(-amount) AS consumed " +
                    "FROM usermedicineinstock " +
                    "WHERE amount < 0 " +
                    "GROUP BY batch_id " +
                ") c ON c.batch_id = b.id " +
                "WHERE b.amount > 0", 
        nativeQuery = true
    )
    List<MedicineInStockTotalAmountProjection>  getSumOfMedicine(@Param("userId") Long userId);

    @Query(
        value = "SELECT b.id AS batch_id, b.um_id, b.expiring_date, b.in_stock_date, b.amount AS added, COALESCE(c.consumed, 0) AS consumed, " +
                    "CASE " +
                        "WHEN b.expiring_date <= NOW() " +
                            "THEN 0 " +
                        "ELSE (b.amount - COALESCE(c.consumed, 0)) " +
                    "END AS usable_stock " +
                "FROM usermedicineinstock b " +
                "LEFT JOIN ( " +
                    "SELECT batch_id, SUM(-amount) AS consumed " +
                    "FROM usermedicineinstock " +
                    "WHERE amount < 0 " +
                    "GROUP BY batch_id " +
                ") c ON c.batch_id = b.id " +
                "WHERE b.amount > 0 AND DATE(b.in_stock_date) BETWEEN :fromDate AND :toDate", 
        nativeQuery = true
    )
    List<MedicineInStockExpiredOrUsed> getSumOfExpiredOrUsedMedicine(@Param("userId") Long userId, @Param("fromDate") LocalDate fromDate,
                                                                    @Param("toDate") LocalDate toDate);

}
