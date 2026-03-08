package com.thesis.elderhealth.models;

import java.sql.Date;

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

    @Column(name = "from_date")
    private Date fromDate;

    @Column(name = "to_date")
    private Date toDate;

    @Column(name = "colour")
    private String colour;

    public UserMedicine(Long id, Long userId, Long medicineId, int alertBefore, Date fromDate, Date toDate, String colour){
        this.id = id;
        this.userId = userId;
        this.medicineId = medicineId;
        this.alertBefore = alertBefore;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.colour = colour;
    }

    public UserMedicine(){
    }

    public UserMedicine(Long id, Long userId, Long medicineId, Date fromDate, Date toDate, String colour){
        this.id = id;
        this.userId = userId;
        this.medicineId = medicineId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.colour = colour;
    }

    public UserMedicine(Long userId, Long medicineId, Date fromDate, Date toDate, String colour){
        this.userId = userId;
        this.medicineId = medicineId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.colour = colour;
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

    public void setFromDate(Date fromDate){
        this.fromDate = fromDate;
    }

    public Date getFromDate(){
        return this.fromDate;
    }

    public void setToDate(Date toDate){
        this.toDate = toDate;
    }

    public Date getToDate(){
        return this.toDate;
    }

    public void setColour(String colour){
        this.colour = colour;
    }

    public String getColour(){
        return this.colour;
    }
    
}
