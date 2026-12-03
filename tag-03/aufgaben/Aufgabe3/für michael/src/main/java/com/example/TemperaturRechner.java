package com.example;


public class TemperaturRechner {

    public double celsiusZuFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public double fahrenheitZuCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
