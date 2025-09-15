package com.thesis.elderhealth.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.thesis.elderhealth.models.User;
import com.thesis.elderhealth.models.UserMedicineInStock;
import com.thesis.elderhealth.models.projections.MedicineInStockProjection;
import com.thesis.elderhealth.models.projections.MedicineInStockTotalAmountProjection;
import com.thesis.elderhealth.repository.*;

@Service
public class UserMedicineInStockService {

    private final MedicineInStockRepository medicineInStockRepository;
    
    private final UserMedicineInStockRepository userMedicineInStockRepository;
    private final UserRepository userRepository;

    public UserMedicineInStockService(UserMedicineInStockRepository userMedicineInStockRepository, UserRepository userRepository, MedicineInStockRepository medicineInStockRepository){
        this.userMedicineInStockRepository = userMedicineInStockRepository;
        this.userRepository = userRepository;
        this.medicineInStockRepository = medicineInStockRepository;
    }

    public Boolean addAmountToMedicine(Long umId, int amount, LocalDate expiringDate){
        UserMedicineInStock userMedicineInStock = new UserMedicineInStock(umId, amount, expiringDate);
        try {
            userMedicineInStockRepository.save(userMedicineInStock);
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    public Boolean removeAmountOfMedicine(Long umId, int amount, Long batchId){
        UserMedicineInStock userMedicineInStock = new UserMedicineInStock(umId, amount, batchId);
        try {
            userMedicineInStockRepository.save(userMedicineInStock);
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    public List<MedicineInStockProjection> getMedicineAmount(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        return medicineInStockRepository.getMedicineAmountOfUser(user.getId());
    }

    public List<MedicineInStockTotalAmountProjection> getMedicineTotalAmount(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        return medicineInStockRepository.getSumOfMedicine(user.getId());
    }
    

}
