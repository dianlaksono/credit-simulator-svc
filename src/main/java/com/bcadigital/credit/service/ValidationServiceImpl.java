package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ValidationServiceImpl implements ValidationService {
    private static final long MAX_LOAN_AMOUNT = 1_000_000_000L;
    private static final int MIN_YEAR = 1990;
    private static final int MAX_TENOR = 6;
    private static final int MIN_TENOR = 1;
    private static final double NEW_MIN_DP_PERCENTAGE = 0.35;
    private static final double USED_MIN_DP_PERCENTAGE = 0.25;

    @Override
    public void validateVehicleType(String type) throws ValidationException {
        if (type == null || type.trim().isEmpty()) {
            throw new ValidationException("Vehicle type cannot be empty");
        }

        String upperType = type.toUpperCase();
        if (!upperType.equals("MOBIL") && !upperType.equals("MOTOR")) {
            throw new ValidationException(
                    "Vehicle type must be either 'Mobil' or 'Motor', got: " + type
            );
        }
    }

    @Override
    public void validateVehincleCondition(String condition) throws ValidationException {
        if (condition == null || condition.trim().isEmpty()) {
            throw new ValidationException("Kondisi kendaraan tidak boleh kosong.");
        }
        if (!condition.equalsIgnoreCase("Baru") && !condition.equalsIgnoreCase("Bekas")) {
            throw new ValidationException("Kondisi kendaraan harus 'Baru' atau 'Bekas'.");
        }
    }

    @Override
    public void validateVehicleYear(String condition, int year) throws ValidationException {
        int currentYear = LocalDate.now().getYear();

        if (year < MIN_YEAR || year > currentYear) {
            throw new ValidationException(
                    String.format("Vehicle year must be between %d and %d, got: %d",
                            MIN_YEAR, currentYear, year)
            );
        }

        // For NEW vehicles, year must be >= currentYear - 1
        if ("BARU".equalsIgnoreCase(condition)) {
            if (year < currentYear - 1) {
                throw new ValidationException(
                        String.format(
                                "NEW vehicle year must be >= %d (currentYear - 1), got: %d",
                                currentYear - 1, year)
                );
            }
        }
    }

    @Override
    public void validateLoanAmount(double amount) throws ValidationException {
        if (amount <= 0) {
            throw new ValidationException("Loan amount must be greater than 0");
        }

        if (amount > MAX_LOAN_AMOUNT) {
            throw new ValidationException(
                    String.format("Loan amount cannot exceed %,d, got: %,d",
                            MAX_LOAN_AMOUNT, amount)
            );
        }
    }

    @Override
    public void validateTenor(int tenor) throws ValidationException {
        if (tenor < MIN_TENOR || tenor > MAX_TENOR) {
            throw new ValidationException(
                    String.format("Tenor must be between %d and %d years, got: %d",
                            MIN_TENOR, MAX_TENOR, tenor)
            );
        }
    }

    @Override
    public void validateDownPayment(String vehicleType, String condition,
                                    double loanAmount, double downPayment)
            throws ValidationException {
        if (downPayment < 0) {
            throw new ValidationException("Down payment cannot be negative");
        }

        if (downPayment >= loanAmount) {
            throw new ValidationException(
                    "Down payment must be less than loan amount"
            );
        }

        double minPercentage = "BARU".equalsIgnoreCase(condition)
                ? NEW_MIN_DP_PERCENTAGE : USED_MIN_DP_PERCENTAGE;
        double requiredAmount = loanAmount * minPercentage;

        if (downPayment < requiredAmount) {
            throw new ValidationException(
                    String.format(
                            "Down payment must be at least %.0f%% (%,d) for %s vehicle, got: %,d",
                            minPercentage * 100, (long)requiredAmount, condition, downPayment)
            );
        }
    }

    @Override
    public void validateAllInputs(String vehicleType, String condition, int year,
                                  double loanAmount, int tenor, double downPayment)
            throws ValidationException {
        validateVehicleType(vehicleType);
        validateVehicleYear(condition, year);
        validateLoanAmount(loanAmount);
        validateTenor(tenor);
        validateDownPayment(vehicleType, condition, loanAmount, downPayment);
    }
}
