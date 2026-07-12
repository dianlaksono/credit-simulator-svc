package com.bcadigital.credit.factory;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.factory.implementations.MobilInterestCalculator;
import com.bcadigital.credit.factory.implementations.MotorInterestCalculator;
import org.springframework.stereotype.Component;

@Component
public class InterestRateCalculatorFactory {
    public InterestRateCalculator createCalculator(String vehicleType) throws ValidationException {
        String upperType = vehicleType.toUpperCase();

        if ("MOBIL".equals(upperType)) {
            return new MobilInterestCalculator();
        } else if ("MOTOR".equals(upperType)) {
            return new MotorInterestCalculator();
        } else {
            throw new ValidationException("Invalid vehicle type: " + vehicleType);
        }
    }
}
