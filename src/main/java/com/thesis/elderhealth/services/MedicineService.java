package com.thesis.elderhealth.services;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.dto.mapper.MedicineMapper;
import com.thesis.elderhealth.exceptions.MedicineAlreadyExistsException;
import com.thesis.elderhealth.models.Medicine;
import com.thesis.elderhealth.repository.MedicineRepository;

@Service
public class MedicineService {
    
    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository){
        this.medicineRepository = medicineRepository;
    }

    public MedicineDTO createNewMedicine(MedicineDTO medicine){
        Medicine convertMedicine = MedicineMapper.toEntityWithoutId(medicine);
        try {
            Medicine savedMedicine = medicineRepository.save(convertMedicine);
            return MedicineMapper.toDtoWithoutId(savedMedicine);
        } catch (DataIntegrityViolationException e) {
            throw new MedicineAlreadyExistsException("This medicine is already added!");
        }
    }

    public MedicineDTO getMedicineById(Long id){
        Medicine medicine = medicineRepository.findById(id).orElseThrow(() -> new RuntimeException("Medicine not found"));
        MedicineDTO medicineDto = MedicineMapper.toDto(medicine);
        return medicineDto;
    }

    public List<MedicineDTO> getMedicineByName(String name){
        List<Medicine> medicines = medicineRepository.findByNameContainingIgnoreCase(name);
        return MedicineMapper.toDtoList(medicines);
    }

    public List<MedicineDTO> getAllMedicine(){
        List<Medicine> medicines = medicineRepository.findAll();
        return MedicineMapper.toDtoList(medicines);
    }

    public void deleteMedicine(Long id){
        medicineRepository.deleteById(id);
    }

    public void changeMedicineDetails(MedicineDTO medicine){
        Medicine newMedicine = medicineRepository.findById(medicine.getId()).orElseThrow(() -> new RuntimeException("Medicine not found"));
        newMedicine.setTkSzam(medicine.getTkSzam());
        newMedicine.setName(medicine.getName());
        newMedicine.setPackaging(medicine.getPackaging());
        newMedicine.setPackagingDetails(medicine.getPackagingDetails());
        newMedicine.setInn(medicine.getInn());
        newMedicine.setAtcCodes(medicine.getAtcCodes());
        newMedicine.setDistributor(medicine.getDistributor());
        newMedicine.setDispensingStatus(medicine.getDispensingStatus());
        newMedicine.setDispensingStatusGroup(medicine.getDispensingStatusGroup());
        newMedicine.setSafetyFeatures(medicine.getSafetyFeatures());
        newMedicine.setTkDate(medicine.getTkDate());
        newMedicine.setReferenceSample(medicine.getReferenceSample());
        newMedicine.setAppearanceDefect(medicine.getAppearanceDefect());
        newMedicine.setAffectedBy(medicine.getAffectedBy());
        medicineRepository.save(newMedicine);
    }
    
}
