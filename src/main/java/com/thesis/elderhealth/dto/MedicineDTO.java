package com.thesis.elderhealth.dto;

import java.time.LocalDate;

public class MedicineDTO {
    
    private Long id;

    private String tkSzam;

    private String name;

    private String packaging;

    private String packagingDetails;

    private String inn;

    private String atcCodes;

    private String distributor;

    private String dispensingStatus;

    private String dispensingStatusGroup;

    private boolean safetyFeatures;

    private LocalDate tkDate;

    private boolean referenceSample;

    private boolean appearanceDefect;

    private boolean affectedBy;

    public MedicineDTO(){

    }

    public MedicineDTO(Long id, String tkSzam, String name, String packaging, String packagingDetails, String inn, String atcCodes, String distributor, String dispensingStatus,
                        String dispensingStatusGroup, boolean safetyFeatures, LocalDate tkDate, boolean referenceSample, boolean appearanceDefect, boolean affectedBy){
        this.id = id;
        this.tkSzam = tkSzam;
        this.name = name;
        this.packaging = packaging;
        this.packagingDetails = packagingDetails;
        this.inn = inn;
        this.atcCodes = atcCodes;
        this.distributor = distributor;
        this.dispensingStatus = dispensingStatus;
        this.dispensingStatusGroup = dispensingStatusGroup;
        this.safetyFeatures = safetyFeatures;
        this.tkDate = tkDate;
        this.referenceSample = referenceSample;
        this.appearanceDefect = appearanceDefect;
        this.affectedBy = affectedBy;
    }

    public MedicineDTO(String tkSzam, String name, String packaging, String packagingDetails, String inn, String atcCodes, String distributor, String dispensingStatus,
                        String dispensingStatusGroup, boolean safetyFeatures, LocalDate tkDate, boolean referenceSample, boolean appearanceDefect, boolean affectedBy){
        this.id = 0L;
        this.tkSzam = tkSzam;
        this.name = name;
        this.packaging = packaging;
        this.packagingDetails = packagingDetails;
        this.inn = inn;
        this.atcCodes = atcCodes;
        this.distributor = distributor;
        this.dispensingStatus = dispensingStatus;
        this.dispensingStatusGroup = dispensingStatusGroup;
        this.safetyFeatures = safetyFeatures;
        this.tkDate = tkDate;
        this.referenceSample = referenceSample;
        this.appearanceDefect = appearanceDefect;
        this.affectedBy = affectedBy;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public void setTkSzam(String tkSzam){
        this.tkSzam = tkSzam;
    }

    public String getTkSzam(){
        return this.tkSzam;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setPackaging(String packaging){
        this.packaging = packaging;
    }

    public String getPackaging(){
        return this.packaging;
    }

    public void setPackagingDetails(String packagingDetails){
        this.packagingDetails = packagingDetails;
    }

    public String getPackagingDetails(){
        return this.packagingDetails;
    }

    public void setInn(String inn){
        this.inn = inn;
    }

    public String getInn(){
        return this.inn;
    }

    public void setAtcCodes(String atcCodes){
        this.atcCodes = atcCodes;
    }

    public String getAtcCodes(){
        return this.atcCodes;
    }

    public void setDistributor(String distributor){
        this.distributor = distributor;
    }

    public String getDistributor(){
        return this.distributor;
    }

    public void setDispensingStatus(String dispensingStatus){
        this.dispensingStatus = dispensingStatus;
    }

    public String getDispensingStatus(){
        return this.dispensingStatus;
    }

    public void setDispensingStatusGroup(String dispensingStatusGroup){
        this.dispensingStatusGroup = dispensingStatusGroup;
    }

    public String getDispensingStatusGroup(){
        return this.dispensingStatusGroup;
    }

    public void setSafetyFeatures(boolean safetyFeatures){
        this.safetyFeatures = safetyFeatures;
    }

    public boolean getSafetyFeatures(){
        return this.safetyFeatures;
    }

    public void setTkDate(LocalDate tkDate){
        this.tkDate = tkDate;
    }

    public LocalDate getTkDate(){
        return this.tkDate;
    }

    public void setReferenceSample(boolean referenceSample){
        this.referenceSample = referenceSample;
    }

    public boolean getReferenceSample(){
        return this.referenceSample;
    }

    public void setAppearanceDefect(boolean appearanceDefect){
        this.appearanceDefect = appearanceDefect;
    }

    public boolean getAppearanceDefect(){
        return this.appearanceDefect;
    }

    public void setAffectedBy(boolean affectedBy){
        this.affectedBy = affectedBy;
    }

    public boolean getAffectedBy(){
        return this.affectedBy;
    }

}
