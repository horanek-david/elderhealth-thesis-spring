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
import jakarta.persistence.Table;

@Entity
@Table(name = "usermedicineinstock")
public class UserMedicineInStock {
    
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

    @Column(name = "batch_id")
    private Long batchId;


    public UserMedicineInStock(Long id, Long umId, int amount, LocalDate expiringDate){
        this.id = id;
        this.umId = umId;
        this.amount = amount;
        this.expiringDate = expiringDate;
        this.batchId = 0L;
    }

    public UserMedicineInStock(Long id, Long umId, int amount, Long batchId){
        this.id = id;
        this.umId = umId;
        this.amount = amount;
        this.expiringDate = null;
        this.batchId = batchId;
    }

    public UserMedicineInStock(Long umId, int amount, LocalDate expiringDate){
        this.umId = umId;
        this.amount = amount;
        this.expiringDate = expiringDate;
        this.batchId = 0L;
    }

    public UserMedicineInStock(Long umId, int amount, Long batchId){
        this.umId = umId;
        this.amount = amount;
        this.expiringDate = null;
        this.batchId = batchId;
    }

    public UserMedicineInStock(){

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

    public void setBatchId(Long batchId){
        this.batchId = batchId;
    }

    public Long getBatchId(){
        return this.batchId;
    }

}
