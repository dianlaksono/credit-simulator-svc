package com.bcadigital.credit.controller;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;
import com.bcadigital.credit.model.LoanCalculation;
import com.bcadigital.credit.model.LoanCalculationHistory;
import com.bcadigital.credit.service.LoanCalculationService;
import com.bcadigital.credit.strategy.ApiInputStrategy;
import com.bcadigital.credit.strategy.ConsoleInputStrategy;
import com.bcadigital.credit.strategy.FileInputStrategy;
import org.springframework.stereotype.Controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static com.bcadigital.credit.util.CurrencyFormatter.formatCurrency;
import static com.bcadigital.credit.util.CurrencyFormatter.formatPercentage;

@Controller
public class ConsoleController {
    private final MenuController menuController;
    private final FileInputStrategy fileInputStrategy;
    private final ConsoleInputStrategy consoleInputStrategy;
    private final ApiInputStrategy apiInputStrategy;
    private final LoanCalculationService loanCalculationService;
    private final Scanner scanner;
    private Map<Integer, LoanCalculationHistory> loanHistoryMap;


    public ConsoleController(MenuController menuController,
                             FileInputStrategy fileInputStrategy,
                             ConsoleInputStrategy consoleInputStrategy,
                             ApiInputStrategy apiInputStrategy,
                             LoanCalculationService loanCalculationService) {
        this.menuController = menuController;
        this.fileInputStrategy = fileInputStrategy;
        this.consoleInputStrategy = consoleInputStrategy;
        this.apiInputStrategy = apiInputStrategy;
        this.loanCalculationService = loanCalculationService;
        this.scanner = new Scanner(System.in);
        this.loanHistoryMap = new HashMap<>();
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
                    handleLoadFromApi();
                    break;
                case "3":
                    handleLoadHistory(loanHistoryMap);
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

    public void processFileInput(String filePath) {
        try {
            fileInputStrategy.setFilePath(filePath);
            InputData input = fileInputStrategy.getInput();
            processCalculation(input);
        } catch (ValidationException e) {
            System.err.println("\n[ERROR] Validasi Gagal: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("\n[ERROR] Terjadi kesalahan saat memproses file: " + e.getMessage());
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

    private void handleLoadFromApi() {
        try {
            apiInputStrategy.setApiUrl("https://mocki.io/v1/9d186f4b-d067-401f-b016-b9016eb0e21d");
            InputData input = apiInputStrategy.getInput();

            processCalculation(input);
        } catch (ValidationException e) {
            System.out.println("\n[ERROR] Validasi Gagal: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERROR] Koneksi API gagal: " + e.getMessage());
        }
    }

    private void handleLoadHistory(Map<Integer, LoanCalculationHistory> loanHistoryMap) {
        if(!loanHistoryMap.isEmpty()){
            getListLoanCalulationHistoryData(loanHistoryMap);
        }
    }

    private void getListLoanCalulationHistoryData(Map<Integer, LoanCalculationHistory> loanHistoryMap) {
        System.out.println("===== Daftar Data Riwayat Simulasi Perhitungan Pinjaman =====");
        for (int key : loanHistoryMap.keySet()) {
            System.out.println(key + ". " + loanHistoryMap.get(key).getSheetName());
        }

        System.out.print("Masukkan nomor data riwayat simulasi perhitungan yang ingin anda lihat : ");
        int sheetNumber = scanner.nextInt();
        scanner.nextLine();

        if (loanHistoryMap.containsKey(sheetNumber)) {
            displayResult(loanHistoryMap.get(sheetNumber).getData());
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

        Boolean isSaved = getConfirmationSaveLoanCalculationHistory();
        if (isSaved){
            String sheetName = getSheetLoanHistory();
            loanCalculationService.saveLoanCalculationHistory(loanHistoryMap, result, sheetName);
        }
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
    }

    private Boolean getConfirmationSaveLoanCalculationHistory() {
        System.out.println("\nApakah anda ingin menyimpan riwayat simulasi perhitungan pinjaman ? ");
        System.out.print("Masukkan pilihan anda (1. Simpan / 2. Tidak) : ");
        int userConfirmation = scanner.nextInt();
        scanner.nextLine();

        return userConfirmation == 1 ? true : false;
    }

    private String getSheetLoanHistory() {
        System.out.print("Masukkan nama sheet untuk menyimpan data riwayat simulasi perhitungan pinjaman : ");
        String sheetName = scanner.nextLine();

        return sheetName;
    }
}
