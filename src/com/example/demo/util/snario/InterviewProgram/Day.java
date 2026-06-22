package com.example.demo.util.snario.InterviewProgram;

class Day {
    private int serialNo;
    private String date;
    private int temperature;

    
    public Day(int serialNo, String date, int temperature) {
        this.serialNo = serialNo;
        this.date = date;
        this.temperature = temperature;
    }

    public int getSerialNo() {
        return serialNo;
    }

    public String getDate() {
        return date;
    }

    public int getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return "Day " + serialNo + ": Date=" + date + ", Temperature=" + temperature + "°C";
    }
       

}
