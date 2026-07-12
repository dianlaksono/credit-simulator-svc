package com.bcadigital.credit.strategy;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;
import com.bcadigital.credit.service.ValidationService;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Component
public class ApiInputStrategy implements InputStrategy{
    private String apiUrl;
    private final ValidationService validationService;

    public ApiInputStrategy(ValidationService validationService) {
        this.validationService = validationService;
    }

    public void setApiUrl(String apiUrl) {
        this.apiUrl = apiUrl;
    }

    @Override
    public InputData getInput() throws ValidationException {
        try {
            String jsonResponse = fetchJsonData(apiUrl);
            return parseJsonValuetoLoanModel(jsonResponse);
        } catch (Exception e) {
            throw new ValidationException("Gagal mengambil data dari API: " + e.getMessage());
        }
    }

    private static String fetchJsonData(String urlString) throws Exception {
        StringBuilder result = new StringBuilder();

        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
        }
        return result.toString();
    }

    private InputData parseJsonValuetoLoanModel(String jsonString) throws ValidationException {
        String vehicleType = "";
        String condition = "";
        int year = 0;
        double totalLoanAmount = 0;
        int loanTenure = 0;
        double downPayment = 0;

        jsonString = jsonString.substring(1, jsonString.length() - 1);
        String[] keyValuePairs = jsonString.split(",");
        for (String pair : keyValuePairs) {
            String[] keyValue = pair.split(":");
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim().replace("\"", "");

            switch (key) {
                case "vehicleType":
                    vehicleType = value;
                    break;
                case "condition":
                    condition = value;
                    break;
                case "year":
                    year = Integer.parseInt(value);
                    break;
                case "totalLoanAmount":
                    totalLoanAmount = Double.parseDouble(value);
                    break;
                case "loanTenure":
                    loanTenure = Integer.parseInt(value);
                    break;
                case "downPayment":
                    downPayment = Double.parseDouble(value);
                    break;
            }
        }

        validationService.validateAllInputs(vehicleType, condition, year, totalLoanAmount, loanTenure, downPayment);

        return new InputData(vehicleType, condition, year, totalLoanAmount, loanTenure, downPayment);
    }
}
