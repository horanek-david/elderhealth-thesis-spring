package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.models.UserMedicine;
import com.thesis.elderhealth.services.UserMedicineService;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/usermedicine")
public class UserMedicineController {
    private final UserMedicineService userMedicineService;
    
    public UserMedicineController(UserMedicineService userMedicineService){
        this.userMedicineService = userMedicineService;
    }

    /**
     * Pair the given medicine with the currently logged in User.
     *
     * @param medicineId The medicine's ID we pair with the user.
     * @return A UserMedicine object with the Medicine and User ID inside.
     */
    @PostMapping("/")
    public UserMedicine postAddMedicineToUser(@RequestParam Long medicineId) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        UserMedicine uMedicine = userMedicineService.addMedicineToUser(userName, medicineId);
        return uMedicine;
    }

    /**
     * Return the medicines that was added to the currently logged in User.
     *
     * @return Returns a list of UserMedicine object.
     */
    @GetMapping("/")
    public List<MedicineDTO> getAllMedicineOfUser() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<MedicineDTO> medicines = userMedicineService.getAllMedicineOfUser(userName);
        return medicines;
    }

    /**
     * Removes a medicine from the User.
     *
     * @param medicineId The medicine's ID we paired with the user.
     */
    @DeleteMapping("/delete/{medicineId}")
    public void deleteMedicineFromUser(@PathVariable Long medicineId) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        userMedicineService.removeMedicineFromUser(userName, medicineId);
    }
    
}
