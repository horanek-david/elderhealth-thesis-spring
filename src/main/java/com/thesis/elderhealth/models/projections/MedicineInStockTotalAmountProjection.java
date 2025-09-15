package com.thesis.elderhealth.models.projections;

public interface MedicineInStockTotalAmountProjection {
    Long getUmId();
    Integer getAmount();
    String getMedicineName();
    String getPackaging();
}

