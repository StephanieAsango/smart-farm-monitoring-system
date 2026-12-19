
package com.smartfarm.model;

import java.time.LocalDateTime;

public class WeatherMonitoring {

    // 1. Sensor objects
    private Sensor temperatureSensor;
    private Sensor humiditySensor;
    private Sensor rainfallSensor;
    private Sensor windSpeedSensor;

    // 2. Weather measurements
    private double airTemperature;
    private double humidity;
    private double rainfall;
    private double windSpeed;

    private LocalDateTime lastUpdated;
    private boolean dataCollected;

    // 3. Constructor
    public WeatherMonitoring() {

        temperatureSensor = new Sensor(
            "W001", "Air Temperature", "C", -5, 50
        );

        humiditySensor = new Sensor(
            "W002", "Air Humidity", "%", 0, 100
        );

        rainfallSensor = new Sensor(
            "W003", "Rainfall", "mm", 0, 30
        );

        windSpeedSensor = new Sensor(
            "W004", "Wind Speed", "km/h", 0, 120
        );

        dataCollected = false;
    }

    // 4. Collect weather data
    public void updateWeatherData() {

        airTemperature = temperatureSensor.readSensor();

        humidity = humiditySensor.readSensor();

        rainfall = rainfallSensor.readSensor();

        windSpeed = windSpeedSensor.readSensor();

        lastUpdated = LocalDateTime.now();

        dataCollected = true;
    }

    // 5. Check whether weather data is available
    private void checkDataAvailability() {

        if (!dataCollected) {
            throw new IllegalStateException(
                "Weather data has not been collected yet."
            );
        }
    }

    // 6. Getter methods
    public double getAirTemperature() {
        checkDataAvailability();
        return airTemperature;
    }

    public double getHumidity() {
        checkDataAvailability();
        return humidity;
    }

    public double getRainfall() {
        checkDataAvailability();
        return rainfall;
    }

    public double getWindSpeed() {
        checkDataAvailability();
        return windSpeed;
    }

    public LocalDateTime getLastUpdated() {
        checkDataAvailability();
        return lastUpdated;
    }

    // 7. Display weather report
    public void displayWeatherReport() {

        checkDataAvailability();

        System.out.println("\n===== WEATHER MONITORING REPORT =====");

        System.out.printf(
            "Air Temperature: %.2f C%n", airTemperature
        );

        System.out.printf(
            "Humidity: %.2f%%%n", humidity
        );

        System.out.printf(
            "Rainfall: %.2f mm%n", rainfall
        );

        System.out.printf(
            "Wind Speed: %.2f km/h%n", windSpeed
        );

        System.out.println(
            "Last Updated: " + lastUpdated
        );

        System.out.println("=====================================");
    }
}
