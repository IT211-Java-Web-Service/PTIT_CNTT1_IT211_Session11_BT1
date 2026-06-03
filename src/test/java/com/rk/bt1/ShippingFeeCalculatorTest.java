
package com.rk.bt1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void shouldCalculateFee_WhenWeightLessThanOrEqualOneKg_AndDistanceLessThanTenKm() {

        double result = calculator.calculateFee(1, 5);

        assertThat(result)
                .isEqualTo(50000);
    }

    @Test
    void shouldCalculateFee_WhenWeightGreaterThanOneKg_AndDistanceBetweenTenAndFifty() {

        double result = calculator.calculateFee(3, 20);

        assertThat(result)
                .isEqualTo(120000);
    }

    @Test
    void shouldCalculateFeeCorrectly_WhenWeightIsDecimal_AndDistanceGreaterThanFifty() {

        double result = calculator.calculateFee(1.5, 60);

        assertThat(result)
                .isEqualTo(300000);
    }

    @Test
    void shouldCalculateCorrectly_WhenDistanceExactlyTenKm() {

        double result = calculator.calculateFee(1, 10);

        assertThat(result)
                .isEqualTo(50000);
    }

    @Test
    void shouldCalculateCorrectly_WhenDistanceExactlyFiftyKm() {

        double result = calculator.calculateFee(1, 50);

        assertThat(result)
                .isEqualTo(250000);
    }

    @Test
    void shouldThrowException_WhenWeightIsZero() {

        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowException_WhenDistanceIsNegative() {

        assertThatThrownBy(() ->
                calculator.calculateFee(1, -5)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
