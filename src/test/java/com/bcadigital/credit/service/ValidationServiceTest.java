package com.bcadigital.credit.service;

import com.bcadigital.credit.exception.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationServiceTest {
    private ValidationServiceImpl validationService;

    @BeforeEach
    void setUp() {
        validationService = new ValidationServiceImpl();
    }

    @Test
    @DisplayName("VehicleType: 'Mobil' harus valid")
    void testVehicleType_Mobil_valid() {
        assertDoesNotThrow(() -> validationService.validateVehicleType("Mobil"));
    }

    @Test
    @DisplayName("VehicleType: 'motor' (lowercase) harus valid")
    void testVehicleType_MotorLowercase_valid() {
        assertDoesNotThrow(() -> validationService.validateVehicleType("motor"));
    }

    @Test
    @DisplayName("VehicleType: 'MOBIL' (uppercase) harus valid")
    void testVehicleType_MobilUppercase_valid() {
        assertDoesNotThrow(() -> validationService.validateVehicleType("MOBIL"));
    }

    @Test
    @DisplayName("VehicleType: 'Sepeda' harus gagal")
    void testVehicleType_Invalid_throwsException() {
        ValidationException ex = assertThrows(ValidationException.class,
                () -> validationService.validateVehicleType("Sepeda"));
        assertTrue(ex.getMessage().contains("Mobil") || ex.getMessage().contains("Motor"));
    }

    @Test
    @DisplayName("VehicleType: kosong harus gagal")
    void testVehicleType_Empty_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateVehicleType(""));
    }

    @Test
    @DisplayName("VehicleType: null harus gagal")
    void testVehicleType_Null_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateVehicleType(null));
    }

    @Test
    @DisplayName("Condition: 'Baru' harus valid")
    void testCondition_Baru_valid() {
        assertDoesNotThrow(() -> validationService.validateVehincleCondition("Baru"));
    }

    @Test
    @DisplayName("Condition: 'bekas' (lowercase) harus valid")
    void testCondition_BekasLowercase_valid() {
        assertDoesNotThrow(() -> validationService.validateVehincleCondition("bekas"));
    }

    @Test
    @DisplayName("Condition: 'Second' harus gagal")
    void testCondition_Invalid_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateVehincleCondition("Second"));
    }

    @Test
    @DisplayName("Year: kendaraan Baru dengan tahun current harus valid")
    void testYear_NewVehicle_CurrentYear_valid() {
        int currentYear = LocalDate.now().getYear();
        assertDoesNotThrow(() -> validationService.validateVehicleYear("Baru", currentYear));
    }

    @Test
    @DisplayName("Year: kendaraan Baru dengan tahun 2 tahun lalu harus gagal")
    void testYear_NewVehicle_TwoYearsAgo_throwsException() {
        int oldYear = LocalDate.now().getYear() - 2;
        assertThrows(ValidationException.class,
                () -> validationService.validateVehicleYear("Baru", oldYear));
    }

    @Test
    @DisplayName("Year: kendaraan Bekas dengan tahun lama harus valid")
    void testYear_UsedVehicle_OldYear_valid() {
        assertDoesNotThrow(() -> validationService.validateVehicleYear("Bekas", 2010));
    }

    @Test
    @DisplayName("Year: hanya 3 digit harus gagal")
    void testYear_ThreeDigit_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateVehicleYear("Bekas", 999));
    }

    @Test
    @DisplayName("LoanAmount: 500 juta harus valid")
    void testLoanAmount_500Juta_valid() {
        assertDoesNotThrow(() -> validationService.validateLoanAmount(500000000));
    }

    @Test
    @DisplayName("LoanAmount: tepat 1 miliar harus valid")
    void testLoanAmount_1Miliar_valid() {
        assertDoesNotThrow(() -> validationService.validateLoanAmount(1000000000));
    }

    @Test
    @DisplayName("LoanAmount: lebih dari 1 miliar harus gagal")
    void testLoanAmount_Over1Miliar_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateLoanAmount(1000000001));
    }

    @Test
    @DisplayName("LoanAmount: 0 harus gagal")
    void testLoanAmount_Zero_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateLoanAmount(0));
    }

    @Test
    @DisplayName("LoanAmount: negatif harus gagal")
    void testLoanAmount_Negative_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateLoanAmount(-100000));
    }

    @Test
    @DisplayName("Tenor: 1 tahun harus valid")
    void testTenor_1_valid() {
        assertDoesNotThrow(() -> validationService.validateTenor(1));
    }

    @Test
    @DisplayName("Tenor: 6 tahun harus valid")
    void testTenor_6_valid() {
        assertDoesNotThrow(() -> validationService.validateTenor(6));
    }

    @Test
    @DisplayName("Tenor: 7 tahun harus gagal")
    void testTenor_7_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateTenor(7));
    }

    @Test
    @DisplayName("Tenor: 0 harus gagal")
    void testTenor_0_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateTenor(0));
    }

    @Test
    @DisplayName("DP Mobil Baru: tepat 35% harus valid")
    void testDP_MobilBaru_35Persen_valid() {
        // Pinjaman 1 miliar, DP 350 juta = 35%
        assertDoesNotThrow(() -> validationService.validateDownPayment(
                "Mobil", "Baru", 1000000000, 350000000));
    }

    @Test
    @DisplayName("DP Mobil Baru: 30% harus gagal (min 35%)")
    void testDP_MobilBaru_30Persen_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateDownPayment(
                        "Mobil", "Baru", 1000000000, 300000000));
    }

    @Test
    @DisplayName("DP Motor Bekas: tepat 25% harus valid")
    void testDP_MotorBekas_25Persen_valid() {
        assertDoesNotThrow(() -> validationService.validateDownPayment(
                "Motor", "Bekas", 100000000, 25_000000));
    }

    @Test
    @DisplayName("DP Motor Bekas: 20% harus gagal (min 25%)")
    void testDP_MotorBekas_20Persen_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateDownPayment(
                        "Motor", "Bekas", 100000000, 20000000));
    }

    @Test
    @DisplayName("DP negatif harus gagal")
    void testDP_Negative_throwsException() {
        assertThrows(ValidationException.class,
                () -> validationService.validateDownPayment(
                        "Mobil", "Baru", 500000000, -1));
    }
}
