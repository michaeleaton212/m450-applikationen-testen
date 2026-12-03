package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperaturRechnerTest {
    private final TemperaturRechner rechner = new TemperaturRechner();

    @ParameterizedTest
    @CsvSource({"0, 32", "100, 212", "-40, -40", "37.5, 99.5", "-10.5, 13.1"})
    void rechnetCelsiusInFahrenheitUm(double celsius, double erwartet) {
        assertEquals(erwartet, rechner.celsiusZuFahrenheit(celsius), 0.000001);
    }

    @ParameterizedTest
    @CsvSource({"32, 0", "212, 100", "-40, -40", "99.5, 37.5", "0, -17.7777778"})
    void rechnetFahrenheitInCelsiusUm(double fahrenheit, double erwartet) {
        assertEquals(erwartet, rechner.fahrenheitZuCelsius(fahrenheit), 0.000001);
    }

    @Test
    void rechnetSehrGrosseCelsiuswerteOhneUeberlaufUm() {
        assertEquals(1.62e308, rechner.celsiusZuFahrenheit(9e307), 1e293);
    }

    @Test
    void rechnetSehrGrosseFahrenheitwerteOhneUeberlaufUm() {
        assertEquals(5.555555555555556e307, rechner.fahrenheitZuCelsius(1e308), 1e293);
    }
}
