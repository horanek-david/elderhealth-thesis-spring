package com.thesis.elderhealth.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ScheduleResponseDTO {
    private Long id;

    private Long medicineId;

    private Date fromDate;

    private Date toDate;

    private int amount;

    private DaysDTO days;

    private List<TimesDTO> times;

    private String medicineName;

    private String colour;

    public ScheduleResponseDTO(Long id, Long medicineId, Date fromDate, Date toDate, int amount, DaysDTO days, List<TimesDTO> times, String medicineName, String colour) {
        this.id = id;
        this.medicineId = medicineId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.amount = amount;
        this.days = days;
        this.times = times;
        this.medicineName = medicineName;
        this.colour = colour;
    }

    public ScheduleResponseDTO(Long id, Long medicineId, Date fromDate, Date toDate, int amount, DaysDTO days, List<TimesDTO> times, String colour) {
        this.id = id;
        this.medicineId = medicineId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.amount = amount;
        this.days = days;
        this.times = times;
        this.colour = colour;
    }

    public ScheduleResponseDTO() {
        this.times = new ArrayList<>();
        this.days = new DaysDTO();
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getMedicineName() {
        return this.medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getColour() {
        return this.colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }
}
