package com.thesis.elderhealth.models.projections;

import java.time.LocalDate;

public interface MedicineInStockExpiredOrUsed {
    Long getBatchId();
    Long getUmId();
    LocalDate getExpiringDate();
    LocalDate getInStockDate();
    Integer getAdded();
    Integer getConsumed();
    Integer getUsableStock();
}

