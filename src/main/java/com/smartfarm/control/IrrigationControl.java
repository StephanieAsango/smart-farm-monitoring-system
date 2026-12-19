package com.smartfarm.control;
public class IrrigationControl {
    private double moistureThreshold = 30.0;
    private double soilMoisture;
    private boolean sprinklersOn = false;
    public IrrigationControl() {
        System.out.println("Irrigation Control System Initialized.");
        System.out.println("Moisture Threshold: "
                + moistureThreshold + "%");
    }
    public void receiveSoilMoistureReading(double moisture) {
        if (!Double.isFinite(moisture)
                || moisture < 0 || moisture > 100) {

            System.out.println("Invalid soil moisture reading!");
            System.out.println("Moisture must be between 0% and 100%.");
            return;
        }
        soilMoisture = moisture;
        System.out.println("\nNew Soil Moisture Reading: "
                + soilMoisture + "%");
        checkMoistureLevel();
    }
    private void checkMoistureLevel() {
        if (soilMoisture < moistureThreshold) {
            activateSprinklers();

        } else {
            deactivateSprinklers();
        }
        displayIrrigationStatus();
    }
    public void activateSprinklers() {

        if (!sprinklersOn) {

            sprinklersOn = true;

            System.out.println("ALERT: Soil moisture is too low!");
            System.out.println("Sprinklers have been ACTIVATED.");
        }
    }
    public void deactivateSprinklers() {

        if (sprinklersOn) {

            sprinklersOn = false;

            System.out.println("Soil moisture is sufficient.");
            System.out.println("Sprinklers have been DEACTIVATED.");
        }
    }
    public void displayIrrigationStatus() {
        System.out.println("\n===== IRRIGATION STATUS =====");
        System.out.println("Soil Moisture: "
                + soilMoisture + "%");
        System.out.println("Required Moisture: "
                + moistureThreshold + "%");
        if (sprinklersOn) {
            System.out.println("Sprinkler Status: ON");
            System.out.println("Irrigation Status: WATERING IN PROGRESS");
        } else {
            System.out.println("Sprinkler Status: OFF");
            System.out.println("Irrigation Status: NORMAL");
        }
        System.out.println("=============================");
    }
    public void setMoistureThreshold(double threshold) {
        if (!Double.isFinite(threshold)
                || threshold < 0 || threshold > 100) {
            System.out.println("Invalid moisture threshold!");
            return;
        }
        moistureThreshold = threshold;
        System.out.println("Moisture threshold updated to "
                + moistureThreshold + "%");
    }
    public boolean areSprinklersOn() {
        return sprinklersOn;
    }
    public double getSoilMoisture() {
        return soilMoisture;
    }
}
