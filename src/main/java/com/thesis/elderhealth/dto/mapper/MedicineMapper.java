package com.thesis.elderhealth.dto.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.models.Medicine;

@Component
public class MedicineMapper {
    
    public static MedicineDTO toDto(Medicine medicine){
        return new MedicineDTO(medicine.getId(), medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy());
    }

    public static Medicine toEntity(MedicineDTO medicine){
        return new Medicine(medicine.getId(), medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy());
    }

     public static MedicineDTO toDtoWithoutId(Medicine medicine){
        return new MedicineDTO(0L, medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy());
    }

    public static Medicine toEntityWithoutId(MedicineDTO medicine){
        return new Medicine(0L, medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy());
    }

    public static List<MedicineDTO> toDtoListWithoutId(List<Medicine> medicines){
        return medicines.stream().map(medicine -> new MedicineDTO(0L, medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy())).collect(Collectors.toList());
    }

    public static List<Medicine> toEntityListWithoutId(List<MedicineDTO> medicines){
        return medicines.stream().map(medicine -> new Medicine(0L, medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy())).collect(Collectors.toList());
    }

    public static List<MedicineDTO> toDtoList(List<Medicine> medicines){
        return medicines.stream().map(medicine -> new MedicineDTO(medicine.getId(), medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy())).collect(Collectors.toList());
    }

    public static List<Medicine> toEntityList(List<MedicineDTO> medicines){
        return medicines.stream().map(medicine -> new Medicine(medicine.getId(), medicine.getTkSzam(), medicine.getName(), medicine.getPackaging(), medicine.getPackagingDetails(),
                            medicine.getInn(), medicine.getAtcCodes(), medicine.getDistributor(), medicine.getDispensingStatus(), 
                            medicine.getDispensingStatusGroup(), medicine.getSafetyFeatures(), medicine.getTkDate(), medicine.getReferenceSample(), 
                            medicine.getAppearanceDefect(), medicine.getAffectedBy())).collect(Collectors.toList());
    }


}
