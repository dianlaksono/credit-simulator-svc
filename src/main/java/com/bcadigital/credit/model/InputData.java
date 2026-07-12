package com.bcadigital.credit.model;

public class InputData {
    private String vehicleType;
    private String condition;
    private int year;
    private double totalLoanAmount;
    private int loanTenure;
    private double downPayment;

    public InputData(String vehicleType, String condition, int year, double totalLoanAmount, int loanTenure, double downPayment) {
        this.vehicleType = vehicleType;
        this.condition = condition;
        this.year = year;
        this.totalLoanAmount = totalLoanAmount;
        this.loanTenure = loanTenure;
        this.downPayment = downPayment;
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

    public double getTotalLoanAmount() {
        return totalLoanAmount;
    }

    public void setTotalLoanAmount(double totalLoanAmount) {
        this.totalLoanAmount = totalLoanAmount;
    }

    public int getLoanTenure() {
        return loanTenure;
    }

    public void setLoanTenure(int loanTenure) {
        this.loanTenure = loanTenure;
    }

    public double getDownPayment() {
        return downPayment;
    }

    public void setDownPayment(double downPayment) {
        this.downPayment = downPayment;
    }
}
