package com.bcadigital.credit.runner;

import com.bcadigital.credit.controller.ConsoleController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConsoleRunner implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleRunner.class);
    private final ConsoleController consoleController;

    public ConsoleRunner(ConsoleController consoleController) {
        this.consoleController = consoleController;
    }

    @Override
    public void run(String... args) {
        logger.info("Memulai Aplikasi Credit Simulator...");
        try {
            if (args.length > 0) {
                String filepath = args[0];
                // TODO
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
