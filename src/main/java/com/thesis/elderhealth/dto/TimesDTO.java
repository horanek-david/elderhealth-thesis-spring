package com.thesis.elderhealth.dto;

public class TimesDTO {
    private int hour;

    private int minute;

    public TimesDTO(int hour, int minute){
        this.hour = hour;
        this.minute = minute;
    }

    public TimesDTO(){
        
    }

    public void setHour(int hour){
        this.hour = hour;
    }

    public int getHour(){
        return this.hour;
    }

    public void setMinute(int minute){
        this.minute = minute;
    }

    public int getMinute(){
        return this.minute;
    }

}
