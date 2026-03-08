package com.thesis.elderhealth.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ScheduleDTO {
    private Long medicineId;

    private Date fromDate;

    private Date toDate;

    private int amount;

    private DaysDTO days;

    private List<TimesDTO> times;

    public ScheduleDTO(Long medicineId, Date fromDate, Date toDate, int amount, DaysDTO days, List<TimesDTO> times) {
        this.medicineId = medicineId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.amount = amount;
        this.days = days;
        this.times = times;
    }

    public ScheduleDTO() {
        this.times = new ArrayList<>();
    }

    public Long getMedicineId() {
        return this.medicineId;
    }

    public void setMedicineId(Long medicineId) {
        this.medicineId = medicineId;
    }

    public Date getFromDate() {
        return this.fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return this.toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public DaysDTO getDays() {
        return this.days;
    }

    public void setDays(DaysDTO days) {
        this.days = days;
    }

    public List<TimesDTO> getTimes() {
        return this.times;
    }

    public void setTimes(List<TimesDTO> times) {
        this.times = times;
    }
}
