package com.bcadigital.credit.factory.implementations;

import com.bcadigital.credit.factory.InterestRateCalculator;

public class MobilInterestCalculator implements InterestRateCalculator {
    private static final double BASE_RATE = 8.0;

    @Override
    public double getBaseInterestRate() {
        return BASE_RATE; // Base 8% untuk Mobil
    }

    @Override
    public double calculateInterestRate(int currentTenorYear, double previousRate) {
        if (currentTenorYear > 0) {
            previousRate += (currentTenorYear % 2 == 0) ? 0.5 : 0.1;
        }
        return previousRate;
    }
}
