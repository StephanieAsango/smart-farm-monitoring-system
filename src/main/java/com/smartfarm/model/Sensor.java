
package com.smartfarm.model;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

public class Sensor {

    // 1. Attributes
    private String sensorId;
    private String sensorType;
    private String unit;

    private double minValue;
    private double maxValue;

    private double lastReading;
    private boolean hasReading;

    private boolean operational;

    private LocalDateTime lastReadAt;

    // 2. Constructor
    public Sensor(String sensorId, String sensorType,
                  String unit, double minValue,
                  double maxValue) {

        if (sensorId == null || sensorId.isBlank()
                || sensorType == null || sensorType.isBlank()
                || unit == null || unit.isBlank()) {
            throw new IllegalArgumentException(
                "Sensor details cannot be empty."
            );
        }

        if (!Double.isFinite(minValue)
                || !Double.isFinite(maxValue)
                || minValue >= maxValue) {
            throw new IllegalArgumentException(
                "Invalid sensor reading range."
            );
        }

        this.sensorId = sensorId;
        this.sensorType = sensorType;
        this.unit = unit;
        this.minValue = minValue;
        this.maxValue = maxValue;

        this.operational = true;
        this.hasReading = false;
    }

    // 3. Simulate a sensor reading
    public double readSensor() {

        if (!operational) {
            throw new IllegalStateException(
                "Sensor is not operational."
            );
        }

        lastReading = ThreadLocalRandom.current()
                .nextDouble(minValue, maxValue);

        hasReading = true;
        lastReadAt = LocalDateTime.now();

        return lastReading;
    }

    // 4. Get the latest reading
    public double getLastReading() {

        if (!hasReading) {
            throw new IllegalStateException(
                "No sensor reading available yet."
            );
        }

        return lastReading;
    }

    // 5. Getters
    public String getSensorId() {
        return sensorId;
    }

    public String getSensorType() {
        return sensorType;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isOperational() {
        return operational;
    }

    public LocalDateTime getLastReadAt() {
        return lastReadAt;
    }

    public boolean hasReading() {
        return hasReading;
    }

    // 6. Update sensor operational status
    public void setOperational(boolean operational) {
        this.operational = operational;
    }

    // 7. Display sensor information
    public void displaySensorInfo() {

        System.out.println("Sensor ID: " + sensorId);
        System.out.println("Sensor Type: " + sensorType);
        System.out.println("Unit: " + unit);
        System.out.println("Operational: " + operational);

        if (hasReading) {
            System.out.println(
                "Latest Reading: " + lastReading + " " + unit
            );

            System.out.println("Recorded At: " + lastReadAt);
        } else {
            System.out.println("No readings recorded yet.");
        }
    }
}

