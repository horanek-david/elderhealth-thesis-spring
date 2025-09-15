package com.thesis.elderhealth.models;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * The Class is for showing what medicines the user takes.
 */
public class UserMedicineUsed {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "um_id")
    private Long umId;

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
    private LocalTime hourTaken;

}
