package com.thesis.elderhealth.dto;

public class DaysDTO {

    private boolean monday;

    private boolean tuesday;

    private boolean wednesday;

    private boolean thursday;

    private boolean friday;

    private boolean saturday;
    
    private boolean sunday;

    public DaysDTO(boolean monday, boolean tuesday, boolean wednesday, boolean thursday, boolean friday, boolean saturday, boolean sunday){
        this.monday = monday;
        this.tuesday = tuesday;
        this.wednesday = wednesday;
        this.thursday = thursday;
        this.friday = friday;
        this.saturday = saturday;
        this.sunday = sunday;
    }

    public DaysDTO(){
        
    }

    public void setMonday(boolean monday){
        this.monday = monday;
    }

    public boolean getMonday(){
        return this.monday;
    }

    public void setTuesday(boolean tuesday) {
        this.tuesday = tuesday;
    }
    public boolean getTuesday() {
        return this.tuesday;
    }

    public void setWednesday(boolean wednesday) {
        this.wednesday = wednesday;
    }
    public boolean getWednesday() {
        return this.wednesday;
    }

    public void setThursday(boolean thursday) {
        this.thursday = thursday;
    }
    public boolean getThursday() {
        return this.thursday;
    }

    public void setFriday(boolean friday) {
        this.friday = friday;
    }
    public boolean getFriday() {
        return this.friday;
    }

    public void setSaturday(boolean saturday) {
        this.saturday = saturday;
    }
    public boolean getSaturday() {
        return this.saturday;
    }

    public void setSunday(boolean sunday) {
        this.sunday = sunday;
    }
    public boolean getSunday() {
        return this.sunday;
    }

}
