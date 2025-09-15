package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.services.MedicineService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/medicine")
public class MedicineController {
    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService){
        this.medicineService = medicineService;
    }

    @PostMapping("/")
    public MedicineDTO postCreateNewMedicine(@Valid @RequestBody MedicineDTO medicine){
        MedicineDTO addMedicine = medicineService.createNewMedicine(medicine);
        return addMedicine;
    }

    @GetMapping("/{id}")
    public MedicineDTO getMedicineById(@PathVariable Long id) {
        MedicineDTO medicine = medicineService.getMedicineById(id);
        return medicine;
    }

    @GetMapping("/byname/{name}")
    public List<MedicineDTO> getMedicineByName(@PathVariable String name) {
        List<MedicineDTO> medicines = medicineService.getMedicineByName(name);
        return medicines;
    }

    @GetMapping("/")
    public List<MedicineDTO> getAllMedicine() {
        List<MedicineDTO> medicines = medicineService.getAllMedicine();
        return medicines;
    }
    
    @DeleteMapping("/delete/{id}")
    public void deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
    }

    @PatchMapping("/changeMedicine")
    public void patchMedicineDetails(@Valid @RequestBody MedicineDTO medicine ){
        medicineService.changeMedicineDetails(medicine);
    }
    
}
