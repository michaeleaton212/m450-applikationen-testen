package com.example;


public class TemperaturRechner {

    public double celsiusZuFahrenheit(double celsius) {
        return celsius * (9.0 / 5.0) + 32;
    }

    public double fahrenheitZuCelsius(double fahrenheit) {
        return (fahrenheit - 32) * (5.0 / 9.0);
    }
}
