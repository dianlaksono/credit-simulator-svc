package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.factory.InterestRateCalculator;
import com.bcadigital.credit.factory.InterestRateCalculatorFactory;
import com.bcadigital.credit.model.LoanCalculation;
import com.bcadigital.credit.model.LoanCalculationDetail;
import com.bcadigital.credit.model.LoanCalculationHistory;
import com.bcadigital.credit.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class LoanCalculationServiceImpl implements LoanCalculationService {
    private static final Logger logger = LoggerFactory.getLogger(LoanCalculationServiceImpl.class);
    private final InterestRateCalculatorFactory factory;
    private int sheetNumber;

    public LoanCalculationServiceImpl() {
        this.factory = new InterestRateCalculatorFactory();
        this.sheetNumber = 1;
    }

    @Override
    public LoanCalculation calculateLoan(String vehicleType, String condition, int year, double totalLoanAmount, int tenor, double downPayment) throws ValidationException {
        logger.info("Starting loan calculation for {} {}", vehicleType, condition);
        return calculateMonthlyInstallmentAndInterestRate(vehicleType, condition, year, totalLoanAmount, tenor, downPayment);
    }

    private LoanCalculation calculateMonthlyInstallmentAndInterestRate(String vehicleType, String condition, int year, double totalLoanAmount, int tenor, double downPayment) throws ValidationException {
        List<LoanCalculationDetail> loanCalculationDetailList = new ArrayList<>();

        InterestRateCalculator calculator = factory.createCalculator(vehicleType);

        double baseInterestRate = calculator.getBaseInterestRate();
        double finalInterestRate = baseInterestRate;
        double remainingPrincipalLoan = (totalLoanAmount - downPayment);
        double remainingPrincipalLoanAfterInterest;
        double yearlyInstallment;
        double monthlyInstallment;

        for (int i = 0; i < tenor; i++) {
            finalInterestRate = calculator.calculateInterestRate(i, finalInterestRate);
            remainingPrincipalLoanAfterInterest = calculateRemainingPrincipalLoanAfterInterest(remainingPrincipalLoan, finalInterestRate);
            monthlyInstallment = calculateMonthlyInstallment(remainingPrincipalLoanAfterInterest, tenor, i);
            yearlyInstallment = calculateYearlyInstallment(monthlyInstallment);

            loanCalculationDetailList.add(new LoanCalculationDetail(
                    i + 1,
                    finalInterestRate,
                    remainingPrincipalLoan,
                    remainingPrincipalLoanAfterInterest,
                    yearlyInstallment,
                    monthlyInstallment
            ));

            remainingPrincipalLoan = remainingPrincipalLoanAfterInterest - yearlyInstallment;
        }

        Vehicle vehicle = new Vehicle(vehicleType, condition, year);

        return new LoanCalculation(vehicle, totalLoanAmount, downPayment, tenor, loanCalculationDetailList);
    }

    private double calculateRemainingPrincipalLoanAfterInterest(double remainingPrincipalLoan, double finalInterestRate) {
        return (remainingPrincipalLoan * finalInterestRate/100) + remainingPrincipalLoan;
    }

    private double calculateMonthlyInstallment(double remainingPrincipalLoanAfterInterest, int tenor, int year) {
        int remainingMonths = (12 * tenor) - (12 * year);
        return remainingPrincipalLoanAfterInterest / remainingMonths;
    }

    private double calculateYearlyInstallment(double monthlyInstallment) {
        return monthlyInstallment * 12;
    }

    @Override
    public void saveLoanCalculationHistory(Map<Integer, LoanCalculationHistory> loanHistoryMap, LoanCalculation result, String sheetName) {
        loanHistoryMap.put(sheetNumber, new LoanCalculationHistory(sheetName, result));
        sheetNumber++;
    }
}
