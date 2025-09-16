package com.thesis.elderhealth.models.projections;

import java.time.LocalDate;

public interface MedicineInStockTotalAmountProjection {
    Long getBatchId();
    Long getUmId();
    LocalDate getExpiringDate();
    Integer getAdded();
    Integer getConsumed();
    Integer getUsableStock();
}

