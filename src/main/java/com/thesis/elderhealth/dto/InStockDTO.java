package com.thesis.elderhealth.dto;

public class InStockDTO {
    
    private Long id;

    private Long umId;

    private int amount;

    private Long batchId;


    public InStockDTO(Long id, Long umId, int amount, Long batchID){
        this.id = id;
        this.umId = umId;
        this.amount = amount;
        this.batchId = batchID;
    }

    public InStockDTO(){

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

    public void setBatchId(Long batchId){
        this.batchId = batchId;
    }

    public Long getBatchId(){
        return this.batchId;
    }

}
