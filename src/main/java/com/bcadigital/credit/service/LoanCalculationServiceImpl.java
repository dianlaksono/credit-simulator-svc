package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.factory.InterestRateCalculator;
import com.bcadigital.credit.factory.InterestRateCalculatorFactory;
import com.bcadigital.credit.model.LoanCalculation;
import com.bcadigital.credit.model.LoanCalculationDetail;
import com.bcadigital.credit.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanCalculationServiceImpl implements LoanCalculationService {
    private static final Logger logger = LoggerFactory.getLogger(LoanCalculationServiceImpl.class);

    private final ValidationService validationService;
    private final InterestRateCalculatorFactory factory;

    public LoanCalculationServiceImpl(ValidationService validationService, InterestRateCalculatorFactory factory) {
        this.validationService = validationService;
        this.factory = factory;
    }

    @Override
    public LoanCalculation calculateLoan(String vehicleType, String condition, int year, long totalLoanAmount, int tenor, long downPayment) throws ValidationException {
        logger.info("Starting loan calculation for {} {}", vehicleType, condition);
        return calculateMonthlyInstallmentAndInterestRate(vehicleType, condition, year, totalLoanAmount, tenor, downPayment);
    }

    private LoanCalculation calculateMonthlyInstallmentAndInterestRate(String vehicleType, String condition, int year, long totalLoanAmount, int tenor, long downPayment) throws ValidationException {
        List<LoanCalculationDetail> loanCalculationDetailList = new ArrayList<>();

        InterestRateCalculator calculator = factory.createCalculator(vehicleType);

        double baseInterestRate = calculator.getBaseInterestRate();
        double finalInterestRate = baseInterestRate;
        double remainingPrincipalLoan = (double) (totalLoanAmount - downPayment);
        double remainingPrincipalLoanAfterInterest;
        double yearlyInstallment;
        double monthlyInstallment;

        for (int i = 0; i < tenor; i++) {
            finalInterestRate = calculator.calculateInterestRate(i, finalInterestRate);

            remainingPrincipalLoanAfterInterest = remainingPrincipalLoan + (remainingPrincipalLoan * finalInterestRate);

            int remainingYears = tenor - i;
            yearlyInstallment = remainingPrincipalLoanAfterInterest / remainingYears;
            monthlyInstallment = yearlyInstallment / 12;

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
}
