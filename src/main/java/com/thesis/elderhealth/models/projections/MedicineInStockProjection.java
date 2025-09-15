package com.thesis.elderhealth.models.projections;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface MedicineInStockProjection {
    Long getUmId();
    Integer getAmount();
    LocalDateTime getInStockDate();
    LocalDate getExpiringDate();
    String getMedicineName();
    String getPackaging();
}

