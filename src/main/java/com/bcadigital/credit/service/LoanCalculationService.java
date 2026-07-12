package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.LoanCalculation;

public interface LoanCalculationService {
    LoanCalculation calculateLoan(String vehicleType, String condition, int year, long totalLoanAmount, int tenor, long downPayment) throws ValidationException;
}
