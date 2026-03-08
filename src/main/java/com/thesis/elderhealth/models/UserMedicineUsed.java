package com.thesis.elderhealth.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * The Class is for showing what medicines the user takes.
 */
@Entity
@Table(name = "user_medicine_used")
public class UserMedicineUsed {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "um_id")
    private Long umId;

    /**
     * How much medicine to take at once at a certain hour.
     */
    @Column(name = "amount")
    private int amount;

    /**
     * It tells which day should the user take the medicine.
     */
    @Column(name = "day_taken")
    private int dayTaken;

    /**
     * It tells which hour should the user take the medicine.
     */
    @Column(name = "hour_taken")
    private int hourTaken;

     public UserMedicineUsed() {
    }

    public UserMedicineUsed(Long id, Long umId, int amount, int dayTaken, int hourTaken) {
        this.id = id;
        this.umId = umId;
        this.amount = amount;
        this.dayTaken = dayTaken;
        this.hourTaken = hourTaken;
    }

    public UserMedicineUsed(Long umId, int amount, int dayTaken, int hourTaken) {
        this.umId = umId;
        this.amount = amount;
        this.dayTaken = dayTaken;
        this.hourTaken = hourTaken;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUmId() {
        return umId;
    }

    public void setUmId(Long umId) {
        this.umId = umId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getDayTaken() {
        return dayTaken;
    }

    public void setDayTaken(int dayTaken) {
        this.dayTaken = dayTaken;
    }

    public int getHourTaken() {
        return hourTaken;
    }

    public void setHourTaken(int hourTaken) {
        this.hourTaken = hourTaken;
    }
}

