package com.bcadigital.credit.controller;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;
import com.bcadigital.credit.model.LoanCalculation;
import com.bcadigital.credit.service.LoanCalculationService;
import com.bcadigital.credit.strategy.ConsoleInputStrategy;
import com.bcadigital.credit.strategy.FileInputStrategy;
import org.springframework.stereotype.Controller;

import java.util.Scanner;

import static com.bcadigital.credit.util.CurrencyFormatter.formatCurrency;
import static com.bcadigital.credit.util.CurrencyFormatter.formatPercentage;

@Controller
public class ConsoleController {
    private final MenuController menuController;
    private final ConsoleInputStrategy consoleInputStrategy;
    private final LoanCalculationService loanCalculationService;
    private final Scanner scanner;

    public ConsoleController(MenuController menuController,
                             ConsoleInputStrategy consoleInputStrategy,
                             LoanCalculationService loanCalculationService) {
        this.menuController = menuController;
        this.consoleInputStrategy = consoleInputStrategy;
        this.loanCalculationService = loanCalculationService;
        this.scanner = new Scanner(System.in);
    }

    public void startInteractiveMode() {
        boolean running = true;
        while (running) {
            menuController.displayMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleNewCalculation();
                    break;
                case "2":
//                    handleLoadFromApi();
                    break;
                case "3":
//                    handleLoadHistory();
                    break;
                case "4":
                    menuController.displayCommands();
                    break;
                case "5":
                    System.out.println("Terima kasih telah menggunakan Credit Simulator. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan ketik 1, 2, 3, 4 atau 5.");
            }
        }
    }

    private void handleNewCalculation() {
        try {
            InputData input = consoleInputStrategy.getInput();
            processCalculation(input);
        } catch (ValidationException e) {
            System.out.println("\n[ERROR] Validasi Gagal: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERROR] Terjadi kesalahan: " + e.getMessage());
        }
    }

    private void processCalculation(InputData input) throws ValidationException {
        LoanCalculation result = loanCalculationService.calculateLoan(
                input.getVehicleType(),
                input.getCondition(),
                input.getYear(),
                input.getTotalLoanAmount(),
                input.getLoanTenure(),
                input.getDownPayment()
        );
        displayResult(result);
    }

    private void displayResult(LoanCalculation calc) {
        System.out.println("\n=== HASIL SIMULASI KREDIT ===");
        System.out.printf("Tipe Kendaraan    : %s\n", calc.getVehicle().getVehicleType());
        System.out.printf("Kondisi Kendaraan : %s\n", calc.getVehicle().getCondition());
        System.out.printf("Jumlah Pinjaman   : %s\n", formatCurrency(calc.getTotalLoanAmount()));
        System.out.printf("Jumlah Uang Muka  : %s\n", formatCurrency(calc.getDownPayment()));
        System.out.printf("Tenor pinjaman    : %s\n", calc.getLoanTenure());

        calc.getData().forEach(data -> {
            System.out.printf("\nPembayaran cicilan tahun ke        : %d\n", data.getYear());
            System.out.printf("Bunga                              : %s\n", formatPercentage(data.getInterestRate()));
            System.out.printf("Sisa pinjaman pokok                : %s\n", formatCurrency(data.getRemainingPrincipalLoanAmt()));
            System.out.printf("Sisa pinjaman pokok seteleah bunga : %s\n", formatCurrency(data.getRemainingPrincipalLoanAfterInterestAmt()));
            System.out.printf("Pembayaran cicilan pertahun        : %s\n", formatCurrency(data.getYearlyInstallmentAmt()));
            System.out.printf("Pembayaran cicilan perbulan        : %s\n", formatCurrency(data.getMonthlyInstallmentAmt()));
        });
        System.out.println("=======================================\n");
        System.out.println();
    }

    public void processFileInput(FileInputStrategy strategy) {
        try {
            InputData input = strategy.getInput();
            processCalculation(input);
        } catch (ValidationException e) {
            System.err.println("\n[ERROR] Validasi Gagal: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\n[ERROR] Terjadi kesalahan saat memproses file: " + e.getMessage());
        }
    }
}
