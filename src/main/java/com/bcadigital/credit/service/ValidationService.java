package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;

public interface ValidationService {
    void validateVehicleType(String type) throws ValidationException;
    void validateVehincleCondition(String contion) throws ValidationException;
    void validateVehicleYear(String condition, int year) throws ValidationException;
    void validateLoanAmount(long amount) throws ValidationException;
    void validateTenor(int tenor) throws ValidationException;
    void validateDownPayment(String vehicleType, String condition, long loanAmount, long downPayment) throws ValidationException;
    void validateAllInputs(String vehicleType, String condition, int year, long loanAmount, int tenor, long downPayment) throws ValidationException;
}
