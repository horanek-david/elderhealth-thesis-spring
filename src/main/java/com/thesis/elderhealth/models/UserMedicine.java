package com.thesis.elderhealth.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * The Class is for showing what medicines the user currently takes.
 */

@Entity
@Table(name = "userMedicine")
public class UserMedicine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "medicine_id")
    private Long medicineId;

    @Column(name = "alert_before")
    private int alertBefore;

    public UserMedicine(Long id, Long userId, Long medicineId, int alertBefore){
        this.id = id;
        this.userId = userId;
        this.medicineId = medicineId;
        this.alertBefore = alertBefore;
    }

    public UserMedicine(){
    }

    public UserMedicine(Long id, Long userId, Long medicineId){
        this.id = id;
        this.userId = userId;
        this.medicineId = medicineId;
    }

    public UserMedicine(Long userId, Long medicineId){
        this.userId = userId;
        this.medicineId = medicineId;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public void setUserId(Long userId){
        this.userId = userId;
    }

    public Long getUserId(){
        return this.userId;
    }

    public void setMedicineId(Long medicineId){
        this.medicineId = medicineId;
    }

    public Long getMedicineId(){
        return this.medicineId;
    }

    public void setAlertBefore(int alertBefore){
        this.alertBefore = alertBefore;
    }

    public int getAlertBefore(){
        return this.alertBefore;
    }
    
}
