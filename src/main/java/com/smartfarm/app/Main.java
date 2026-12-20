package com.smartfarm.app;
/**
 * Main Class
 *
 * Entry point of the Smart Farm Monitoring and Management System.
 *
 * Initializes the application and starts program execution.
 */
public class Main {

    /**
     * Main method.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {

        // Display application introduction.
        System.out.println("==========================================");
        System.out.println(" SMART FARM MONITORING AND MANAGEMENT");
        System.out.println("              SYSTEM");
        System.out.println("==========================================");

        System.out.println("Initializing application...");

        // Create the central system controller.
        SmartFarmSystem farmSystem = new SmartFarmSystem();

        // Launch the application menu.
        farmSystem.displayMenu();
    }
}
