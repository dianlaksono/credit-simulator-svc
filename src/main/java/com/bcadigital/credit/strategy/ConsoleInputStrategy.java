package com.bcadigital.credit.strategy;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;
import com.bcadigital.credit.service.ValidationService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleInputStrategy implements InputStrategy {
    private final Scanner scanner;
    private final ValidationService validationService;

    public ConsoleInputStrategy(ValidationService validationService) {
        this.scanner = new Scanner(System.in);
        this.validationService = validationService;
    }

    @Override
    public InputData getInput() throws ValidationException {
        System.out.println("\n=== CREDIT SIMULATOR ===");

        String vehicleType = prompt("Jenis Kendaraan (Mobil/Motor) : ");
        validationService.validateVehicleType(vehicleType);

        String condition = prompt("Kondisi Kendaraan (Baru/Bekas) : ");
        validationService.validateVehincleCondition(condition);

        int year = promptInt("Tahun Kendaraan (4 digit) : ", 1990, 2025);
        validationService.validateVehicleYear(condition, year);

        long loanAmount = promptLong("Jumlah Pinjaman (Rp) : ", 1, 1_000_000_000L);
        validationService.validateLoanAmount(loanAmount);

        int tenor = promptInt("Tenor Pinjaman (1-6 tahun) : ", 1, 6);
        validationService.validateTenor(tenor);

        long downPayment = promptLong("Jumlah DP (Rp) : ", 0, loanAmount - 1);
        validationService.validateDownPayment(vehicleType, condition, loanAmount, downPayment);

        return new InputData(vehicleType, condition, year, loanAmount, tenor, downPayment);
    }

    private String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private int promptInt(String message, int min, int max) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value < min || value > max) {
                    System.out.printf("Please enter a value between %d and %d%n", min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private long promptLong(String message, long min, long max) {
        while (true) {
            try {
                System.out.print(message);
                long value = Long.parseLong(scanner.nextLine().trim().replaceAll(",", ""));
                if (value < min || value > max) {
                    System.out.printf("Please enter a value between %,d and %,d%n", min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
