package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.LoanCalculation;
import com.bcadigital.credit.model.LoanCalculationHistory;

import java.util.Map;

public interface LoanCalculationService {
    LoanCalculation calculateLoan(String vehicleType, String condition, int year, double totalLoanAmount, int tenor, double downPayment) throws ValidationException;
    void saveLoanCalculationHistory(Map<Integer, LoanCalculationHistory> loanHistoryMap, LoanCalculation result, String sheetName);
}
