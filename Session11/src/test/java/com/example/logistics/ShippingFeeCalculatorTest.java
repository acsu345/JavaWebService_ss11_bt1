package com.example.logistics;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void testSmallWeightAndShortDistance() {
        // Cân nặng <= 1kg, khoảng cách < 10km
        // Mong đợi: 50,000 + 0 = 50,000
        assertThat(calculator.calculateFee(0.5, 5)).isEqualTo(50000);
    }

    @Test
    void testIntegerWeightAndMediumDistance() {
        // Cân nặng > 1kg (số nguyên), khoảng cách 10km - 50km
        // 2kg -> 50,000 + (2-1)*10,000 = 60,000
        // 20km -> 20 * 5,000 = 100,000
        // Tổng: 160,000
        assertThat(calculator.calculateFee(2.0, 20)).isEqualTo(160000);
    }

    @Test
    void testDecimalWeightAndLongDistance() {
        // Cân nặng là số lẻ (1.5kg), khoảng cách > 50km (60km)
        // 1.5kg -> tính là 2kg -> 50,000 + (2-1)*10,000 = 60,000
        // 60km -> 60 * 4,000 = 240,000
        // Tổng: 300,000
        assertThat(calculator.calculateFee(1.5, 60)).isEqualTo(300000);
    }

    @Test
    void testBoundaryDistances() {
        // Đúng 10km: 10 * 5,000 = 50,000
        // Đúng 50km: 50 * 4,000 = 200,000
        // Giả sử cân nặng 1kg (50,000)
        assertThat(calculator.calculateFee(1, 10)).isEqualTo(50000 + 50000);
        assertThat(calculator.calculateFee(1, 50)).isEqualTo(50000 + 200000);
    }

    @Test
    void testInvalidInputs() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> calculator.calculateFee(-1, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
