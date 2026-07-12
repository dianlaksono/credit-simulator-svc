package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.LoanCalculation;

public interface LoanCalculationService {
    LoanCalculation calculateLoan(String vehicleType, String condition, int year, double totalLoanAmount, int tenor, double downPayment) throws ValidationException;
}
