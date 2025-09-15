package com.thesis.elderhealth.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MedicineInStock {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "um_id")
    private Long umId;

    @Column(name = "amount")
    private int amount;

    @CreationTimestamp
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    @Column(name = "in_stock_date")
    private LocalDateTime inStockDate;
    
    @Column(name = "expiring_date", updatable = false)
    private LocalDate expiringDate;

    @Column(name = "medicine_name")
    private String medicineName;

    @Column(name = "kiszereles")
    private String packaging;


    public MedicineInStock(Long id, Long umId, LocalDateTime inStockDate, String medicineName, String packaging, int amount, LocalDate expiringDate){
        this.id = id;
        this.umId = umId;
        this.inStockDate = inStockDate;
        this.medicineName = medicineName;
        this.packaging = packaging;
        this.amount = amount;
        this.expiringDate = expiringDate;
    }

    public MedicineInStock(){

    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public void setUmId(Long umId){
        this.umId = umId;
    }

    public Long getUmId(){
        return this.umId;
    }

    public void setAmount(int amount){
        this.amount = amount;
    }

    public int getAmount(){
        return this.amount;
    }

    public void setInStockDate(LocalDateTime inStockDate){
        this.inStockDate = inStockDate;
    }

    public LocalDateTime getInStockDate(){
        return this.inStockDate;
    }

    public void setMedicineName(String medicineName){
        this.medicineName = medicineName;
    }

    public String getMedicineName(){
        return this.medicineName;
    }

    public void setPackaging(String packaging){
        this.packaging = packaging;
    }

    public String getPackaging(){
        return this.packaging;
    }

}
