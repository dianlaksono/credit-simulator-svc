package com.bcadigital.credit.runner;

import com.bcadigital.credit.controller.ConsoleController;
import com.bcadigital.credit.service.ValidationService;
import com.bcadigital.credit.strategy.FileInputStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConsoleRunner implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleRunner.class);
    private final ConsoleController consoleController;
    private final FileInputStrategy fileInputStrategy;
    private final ValidationService validationService;

    public ConsoleRunner(ConsoleController consoleController, FileInputStrategy fileInputStrategy, ValidationService validationService) {
        this.consoleController = consoleController;
        this.fileInputStrategy = fileInputStrategy;
        this.validationService = validationService;
    }

    @Override
    public void run(String... args) {
        logger.info("Memulai Aplikasi Credit Simulator...");
        try {
            if (args.length > 0) {
                String filepath = args[0];
                FileInputStrategy strategy = new FileInputStrategy(validationService);
                strategy.setFilePath(filepath);
                consoleController.processFileInput(strategy);
                logger.info("Mode File Input terdeteksi. Membaca file: {}", filepath);
            } else {
                logger.info("Mode Interaktif (Console) terdeteksi.");
                consoleController.startInteractiveMode();
            }
        } catch (Exception e) {
            logger.error("Terjadi kesalahan sistem: ", e);
            System.out.println("Fatal Error: " + e.getMessage());
        }
    }
}
