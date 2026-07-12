package com.bcadigital.credit.model;

public class Vehicle {
    private String vehicleType;
    private String condition;
    private int year;

    public Vehicle(String vehicleType, String condition, int year) {
        this.vehicleType = vehicleType;
        this.condition = condition;
        this.year = year;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Helper methods
    public boolean isNew() {
        return "BARU".equalsIgnoreCase(condition);
    }

    public boolean isMobil() {
        return "MOBIL".equalsIgnoreCase(vehicleType);
    }
}
