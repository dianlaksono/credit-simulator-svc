package com.bcadigital.credit.model;

import java.util.List;

public class LoanCalculation {
    private Vehicle vehicle;
    private double totalLoanAmount;
    private double downPayment;
    private int loanTenure;
    List<LoanCalculationDetail> data;

    public LoanCalculation(Vehicle vehicle, double totalLoanAmount, double downPayment, int loanTenure, List<LoanCalculationDetail> data) {
        this.vehicle = vehicle;
        this.totalLoanAmount = totalLoanAmount;
        this.downPayment = downPayment;
        this.loanTenure = loanTenure;
        this.data = data;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public double getTotalLoanAmount() {
        return totalLoanAmount;
    }

    public void setTotalLoanAmount(double totalLoanAmount) {
        this.totalLoanAmount = totalLoanAmount;
    }

    public double getDownPayment() {
        return downPayment;
    }

    public void setDownPayment(double downPayment) {
        this.downPayment = downPayment;
    }

    public int getLoanTenure() {
        return loanTenure;
    }

    public void setLoanTenure(int loanTenure) {
        this.loanTenure = loanTenure;
    }

    public List<LoanCalculationDetail> getData() {
        return data;
    }

    public void setData(List<LoanCalculationDetail> data) {
        this.data = data;
    }
}
