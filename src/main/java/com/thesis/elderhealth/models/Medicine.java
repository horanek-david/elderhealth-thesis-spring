package com.thesis.elderhealth.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medicine")
public class Medicine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tk_szam", unique = true)
    private String tkSzam;

    @Column(name = "nev")
    private String name;

    @Column(name = "kiszereles")
    private String packaging;

    @Column(name = "csomagolas_reszletezes")
    private String packagingDetails;

    @Column(name = "inn", length = 65535)
    private String inn;

    @Column(name = "atckod1_atckod2")
    private String atcCodes;

    @Column(name = "forg_eng_jog")
    private String distributor;

    @Column(name = "kiadhatosag")
    private String dispensingStatus;

    @Column(name = "kiadhatosag_alcsop")
    private String dispensingStatusGroup;

    @Column(name = "biztonsagi_elemek", columnDefinition = "TINYINT(1)")
    private boolean safetyFeatures;

    @Column(name = "tk_datum", nullable = true)
    private LocalDate tkDate;

    @Column(name = "veglegminta", columnDefinition = "TINYINT(1)")
    private boolean referenceSample;

    @Column(name = "alak_hiba", columnDefinition = "TINYINT(1)")
    private boolean appearanceDefect;

    @Column(name = "termekhiannyal_erintett", columnDefinition = "TINYINT(1)")
    private boolean affectedBy;

    public Medicine(){

    }

    public Medicine(Long id, String tkSzam, String name, String packaging, String packagingDetails, String inn, String atcCodes, String distributor, String dispensingStatus,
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

    public Medicine(String tkSzam, String name, String packaging, String packagingDetails, String inn, String atcCodes, String distributor, String dispensingStatus,
                        String dispensingStatusGroup, boolean safetyFeatures, LocalDate tkDate, boolean referenceSample, boolean appearanceDefect, boolean affectedBy){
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
