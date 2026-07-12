package com.bcadigital.credit.strategy;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;
import com.bcadigital.credit.service.ValidationService;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

@Component
public class FileInputStrategy implements InputStrategy {
    private String filePath;
    private final ValidationService validationService;

    public FileInputStrategy(ValidationService validationService) {
        this.validationService = validationService;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public InputData getInput() throws ValidationException {
        File inputFile = new File(filePath);

        try (Scanner scanner = new Scanner(inputFile)) {
            if (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length != 6) {
                    throw new ValidationException("Format file tidak valid. Membutuhkan 6 kolom.");
                }

                String vehicleType = parts[0].trim();
                String condition = parts[1].trim();
                int year = Integer.parseInt(parts[2].trim());
                double totalLoanAmount = Double.parseDouble(parts[3].trim());
                int loanTenure = Integer.parseInt(parts[4].trim());
                double downPayment = Double.parseDouble(parts[5].trim());

                validationService.validateAllInputs(vehicleType, condition, year, totalLoanAmount, loanTenure, downPayment);

                return new InputData(vehicleType, condition, year, totalLoanAmount, loanTenure, downPayment);
            }
        } catch (FileNotFoundException e) {
            throw new ValidationException("File input tidak ditemukan: " + filePath);
        }
        throw new ValidationException("File kosong atau tidak memiliki data.");
    }
}
