package com.bcadigital.credit.factory;

public interface InterestRateCalculator {
    double getBaseInterestRate();
    double calculateInterestRate(int currentTenorYear, double previousRate);
}
