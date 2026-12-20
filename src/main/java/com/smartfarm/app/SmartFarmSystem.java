package com.smartfarm.app;

import com.smartfarm.control.CropMonitoring;
import com.smartfarm.control.IrrigationControl;
import com.smartfarm.control.PestMonitoring;
import com.smartfarm.model.SoilMonitoring;
import com.smartfarm.model.WeatherMonitoring;
import com.smartfarm.storage.FarmDatabase;
import java.util.Scanner;



/**
 * SmartFarmSystem Class
 *
 * Central controller of the Smart Farm Monitoring and Management System.
 * Aligned with the current team classes in model, control, and app packages.
 */
public class SmartFarmSystem {

    private final Scanner scanner;

    private final SoilMonitoring soilMonitoring;
    private final WeatherMonitoring weatherMonitoring;
    private final IrrigationControl irrigationControl;
    private final CropMonitoring cropMonitoring;
    private final PestMonitoring pestMonitoring;
    private final AlertSystem alertSystem;
    private final FarmDatabase farmDatabase;

    public SmartFarmSystem() {
        scanner = new Scanner(System.in);

        // Matches  SoilMonitoring constructor:
        // (int id, String soilType, double moistureLevel, double pHLevel, String location)
        soilMonitoring = new SoilMonitoring(1, "Loam", 25.0, 6.5, "Field A");
        weatherMonitoring = new WeatherMonitoring();

        irrigationControl = new IrrigationControl();
        cropMonitoring = new CropMonitoring();
        pestMonitoring = new PestMonitoring();
        alertSystem = new AlertSystem();
        farmDatabase = new FarmDatabase();
    }

    public void displayMenu() {
        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println(" SMART FARM MONITORING SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Monitor Farm Conditions");
            System.out.println("2. Manage Irrigation");
            System.out.println("3. Monitor Crop Health");
            System.out.println("4. Monitor Pests and Animals");
            System.out.println("5. View Farm Monitoring Records");
            System.out.println("6. Exit Application");
            System.out.println("--------------------------------------");

            choice = readMenuChoice();

            switch (choice) {
                case 1 -> monitorFarm();
                case 2 -> manageIrrigation();
                case 3 -> monitorCrops();
                case 4 -> monitorPests();
                case 5 -> generateReports();
                case 6 -> {
                    System.out.println("\nExiting Smart Farm System...");
                    System.out.println("Thank you for using SFMMS!");
                }
                default -> System.out.println(
                    "Invalid selection. Please choose between 1 and 6."
                );
            }
        } while (choice != 6);
    }

    private int readMenuChoice() {
        System.out.print("Enter your choice: ");
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void monitorFarm() {
        System.out.println("\n========== FARM MONITORING ==========");

        // Soil monitoring (uses SoilMonitoring getters)
        System.out.println("\n--- SOIL MONITORING ---");
        System.out.println("Soil ID: " + soilMonitoring.getId());
        System.out.println("Location: " + soilMonitoring.getLocation());
        System.out.println("Soil Type: " + soilMonitoring.getSoilType());
        System.out.println("Moisture Level: " + soilMonitoring.getMoistureLevel() + "%");
        System.out.println("Soil pH: " + soilMonitoring.getPHLevel());

        // Weather monitoring 
        System.out.println("\n--- WEATHER MONITORING ---");
        weatherMonitoring.updateWeatherData();
        weatherMonitoring.displayWeatherReport();

        // Alert checks
        if (soilMonitoring.getMoistureLevel() < 30.0) {
            alertSystem.generateAlert("Warning: Soil moisture is low (" + soilMonitoring.getMoistureLevel() + "%).");
        }
        if (soilMonitoring.getPHLevel() < 5.5 || soilMonitoring.getPHLevel() > 7.5) {
            alertSystem.generateAlert("Warning: Soil pH is unsuitable (" + soilMonitoring.getPHLevel() + ").");
        }
        alertSystem.generateAlert("Farm soil and environmental monitoring completed.");

        
        farmDatabase.saveRecord("General farm monitoring completed.");
    }

    public void manageIrrigation() {
        System.out.println("\n========== IRRIGATION MANAGEMENT ==========");

        System.out.print("Enter latest soil moisture reading (0-100): ");
        String input = scanner.nextLine().trim();
        double moisture;

        try {
            moisture = Double.parseDouble(input);
            soilMonitoring.setMoistureLevel(moisture);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Using last recorded moisture: " + soilMonitoring.getMoistureLevel() + "%");
            moisture = soilMonitoring.getMoistureLevel();
        }

        // irrigation control method already checks threshold, toggles sprinklers, and displays status
        irrigationControl.receiveSoilMoistureReading(moisture);

        if (irrigationControl.areSprinklersOn()) {
            alertSystem.generateAlert("Warning: Low soil moisture detected. Sprinklers activated.");
        } else {
            alertSystem.generateAlert("Irrigation assessment completed. Moisture is sufficient.");
        }

        
        farmDatabase.saveRecord("Irrigation checked. Soil moisture: " + moisture + "%");
    }

    public void monitorCrops() {
        System.out.println("\n========== CROP MONITORING ==========");

        System.out.print("Enter crop name (e.g., Maize): ");
        String crop = scanner.nextLine().trim();

        System.out.print("Enter observed leaf color (e.g., green, yellow): ");
        String color = scanner.nextLine().trim();

        System.out.print("Enter camera result (e.g., weed / clear): ");
        String camera = scanner.nextLine().trim();

        double moisture = soilMonitoring.getMoistureLevel();

        // Useing CropMonitoring methods
        cropMonitoring.monitor(crop, color, moisture, camera);
        cropMonitoring.genarateReport();

        if (cropMonitoring.isUnhealthy(color, moisture) || cropMonitoring.isWeed(camera)) {
            alertSystem.generateAlert("Warning: Crop health issue or weeds detected for " + crop + ".");
        } else {
            alertSystem.generateAlert("Crop monitoring completed. " + crop + " looks healthy.");
        }

        
        farmDatabase.saveRecord("Crop monitoring completed for " + crop + ".");
    }

    public void monitorPests() {
        System.out.println("\n========== PEST MONITORING ==========");

        System.out.print("Motion detected? (true/false): ");
        boolean motion = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Camera detection (e.g., monkey, goat, bird, locust, aphid, caterpillar, none): ");
        String camera = scanner.nextLine().trim();

        // Uses PestMonitoring methods
        pestMonitoring.monitor(motion, camera);

        String threatType = pestMonitoring.classify(camera);
        if (threatType.equals("Animal") || threatType.equals("Insect")) {
            alertSystem.generateAlert("Critical: " + threatType + " detected (" + camera + ")!");
        } else if (motion) {
            alertSystem.generateAlert("Warning: Unknown movement detected on the farm.");
        } else {
            alertSystem.generateAlert("Pest and animal monitoring completed. No threats detected.");
        }

       
        farmDatabase.saveRecord("Pest monitoring completed. Detected: " + camera);
    }

    public void generateReports() {
        System.out.println("\n========== FARM MONITORING RECORDS ==========");
        System.out.println("(Crop reports available below; )");
        cropMonitoring.genarateReport();

    
        farmDatabase.displayRecords();
    }
}