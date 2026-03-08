package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.InStockDTO;
import com.thesis.elderhealth.models.UserMedicine;
import com.thesis.elderhealth.models.projections.MedicineInStockExpiredOrUsed;
import com.thesis.elderhealth.models.projections.MedicineInStockProjection;
import com.thesis.elderhealth.models.projections.MedicineInStockTotalAmountProjection;
import com.thesis.elderhealth.services.UserMedicineInStockService;
import com.thesis.elderhealth.services.UserMedicineService;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/api/usermedicineinstock")
public class UserMedicineInStockController {
    
    private final UserMedicineInStockService userMedicineInStockService;
    private final UserMedicineService userMedicineService;
    
    public UserMedicineInStockController(UserMedicineInStockService userMedicineInStockService, UserMedicineService userMedicineService){
        this.userMedicineInStockService = userMedicineInStockService;
        this.userMedicineService = userMedicineService;
    }

    @PostMapping("/")
    public ResponseEntity<Void> postAmountToMedicine(@RequestParam Long umId, @RequestParam int amount, @RequestParam(required = false) LocalDate expiringDate, @RequestParam(required = false) Long batchId, @RequestParam int process) {
        if(process == 0){
            Boolean error = userMedicineInStockService.addAmountToMedicine(umId, amount, expiringDate);
            if (error) {
                 return ResponseEntity.status(HttpStatus.CREATED).build();  
            }else{
                 return ResponseEntity.badRequest().build();
            }
        }else{
            Boolean error = userMedicineInStockService.removeAmountOfMedicine(umId, amount * -1, batchId);
            if (error) {
                 return ResponseEntity.status(HttpStatus.CREATED).build();  
            }else{
                 return ResponseEntity.badRequest().build();
            }
        }
    }

    @GetMapping("/")
    public List<MedicineInStockProjection> getListOfMedicionTransaction() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        return userMedicineInStockService.getMedicineAmount(userName);
    }

    @GetMapping("/total")
    public List<MedicineInStockTotalAmountProjection> getTotalAmountOfMedicine() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        return userMedicineInStockService.getMedicineTotalAmount(userName);
    }

    @GetMapping("/expiredused")
    public List<MedicineInStockExpiredOrUsed> getExpiredAndUsedMedicine(@RequestParam(required = false) LocalDate fromDate, @RequestParam(required = false) LocalDate toDate) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();

        if (fromDate == null && toDate == null) {
            fromDate = LocalDate.now().minusYears(1);
            toDate = LocalDate.now();
        } else if (fromDate != null && toDate == null) {
            toDate = fromDate.plusYears(1);
        } else if (fromDate == null && toDate != null) {
            fromDate = toDate.minusYears(1);
        }
        return userMedicineInStockService.getExpiredAndUsedMedicine(userName, fromDate, toDate);
    }

    @GetMapping("/dailytaken")
    public List<InStockDTO> getDailyTaken() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<UserMedicine> userMedicines = userMedicineService.getAllUserMedicine(userName);
        List<Long> medicineIds = userMedicines.stream().map(UserMedicine::getId).toList();
        return userMedicineInStockService.getTodaysMedicineOfUser(medicineIds);
    }
    


}
