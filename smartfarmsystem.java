import java.util.Scanner;

/**
 * SmartFarmSystem Class
 *
 * Acts as the central controller of the Smart Farm Monitoring
 * and Management System.
 *
 * Coordinates soil monitoring, weather monitoring, irrigation,
 * crop monitoring, pest detection, alerts and record management.
 */
public class SmartFarmSystem {

    // Scanner for accepting user input.
    private Scanner scanner;

    // Objects representing the different system components.
    private SoilSensor soilSensor;
    private WeatherSensor weatherSensor;
    private IrrigationControl irrigationControl;
    private CropMonitoring cropMonitoring;
    private PestMonitoring pestMonitoring;
    private AlertSystem alertSystem;
    private FarmDatabase farmDatabase;

    /**
     * Constructor.
     *
     * Initializes all components required by the application.
     */
    public SmartFarmSystem() {

        scanner = new Scanner(System.in);

        soilSensor = new SoilSensor();
        weatherSensor = new WeatherSensor();
        irrigationControl = new IrrigationControl();
        cropMonitoring = new CropMonitoring();
        pestMonitoring = new PestMonitoring();
        alertSystem = new AlertSystem();
        farmDatabase = new FarmDatabase();
    }

    /**
     * Displays the main application menu and handles
     * the user's selections.
     */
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

                case 1:
                    monitorFarm();
                    break;

                case 2:
                    manageIrrigation();
                    break;

                case 3:
                    monitorCrops();
                    break;

                case 4:
                    monitorPests();
                    break;

                case 5:
                    generateReports();
                    break;

                case 6:
                    System.out.println("\nExiting Smart Farm System...");
                    System.out.println("Thank you for using SFMMS!");
                    break;

                default:
                    System.out.println(
                        "Invalid selection. Please choose between 1 and 6."
                    );
            }

        } while (choice != 6);
    }

    /**
     * Reads and validates the user's menu selection.
     *
     * Prevents the application from crashing when
     * the user enters non-numeric input.
     *
     * @return A valid integer selection or -1.
     */
    private int readMenuChoice() {

        System.out.print("Enter your choice: ");

        String input = scanner.nextLine();

        try {

            return Integer.parseInt(input.trim());

        } catch (NumberFormatException e) {

            return -1;
        }
    }

    /**
     * Coordinates soil and environmental monitoring.
     */
    public void monitorFarm() {

        System.out.println("\n========== FARM MONITORING ==========");

        // Collect soil information.
        System.out.println("\n--- SOIL MONITORING ---");

        soilSensor.collectData();
        soilSensor.checkSoilConditions();
        soilSensor.displaySoilReport();

        // Collect environmental information.
        System.out.println("\n--- WEATHER MONITORING ---");

        weatherSensor.collectData();
        weatherSensor.checkWeatherConditions();
        weatherSensor.displayWeatherReport();

        // Save the monitoring activity.
        farmDatabase.saveRecord(
            "General farm monitoring completed."
        );

        // Generate an informational notification.
        alertSystem.generateAlert(
            "Farm soil and environmental monitoring completed."
        );
    }

    /**
     * Coordinates irrigation operations using soil moisture data.
     */
    public void manageIrrigation() {

        System.out.println("\n========== IRRIGATION MANAGEMENT ==========");

        // Collect updated soil moisture information.
        soilSensor.collectData();

        // Pass the moisture reading to the irrigation controller.
        double moisture = soilSensor.getSoilMoisture();

        irrigationControl.checkMoisture(moisture);

        // Display the current sprinkler status.
        irrigationControl.displayIrrigationStatus();

        // Save the irrigation activity.
        farmDatabase.saveRecord(
            "Irrigation management performed. Soil moisture: "
            + moisture + "%"
        );

        alertSystem.generateAlert(
            "Irrigation assessment completed."
        );
    }

    /**
     * Coordinates crop health and weed monitoring.
     */
    public void monitorCrops() {

        System.out.println("\n========== CROP MONITORING ==========");

        // Initiate crop monitoring.
        cropMonitoring.monitorCrop();

        // Evaluate crop health.
        cropMonitoring.checkCropHealth();

        // Check for possible weed presence.
        cropMonitoring.detectWeeds();

        // Display the crop monitoring report.
        cropMonitoring.displayCropReport();

        // Save the monitoring activity.
        farmDatabase.saveRecord(
            "Crop health and weed monitoring completed."
        );

        alertSystem.generateAlert(
            "Crop monitoring assessment completed."
        );
    }

    /**
     * Coordinates pest and animal detection operations.
     */
    public void monitorPests() {

        System.out.println("\n========== PEST MONITORING ==========");

        // Initiate pest detection.
        pestMonitoring.detectPest();

        // Determine the severity of the detected threat.
        pestMonitoring.classifyThreat();

        // Initiate the appropriate preventive response.
        // The PestMonitoring class should determine whether
        // a threat was detected before activating control.
        pestMonitoring.activateControl();

        // Display the pest monitoring report.
        pestMonitoring.displayPestReport();

        // Save the monitoring activity.
        farmDatabase.saveRecord(
            "Pest and animal monitoring completed."
        );

        alertSystem.generateAlert(
            "Pest and animal monitoring assessment completed."
        );
    }

    /**
     * Displays previously stored farm monitoring records.
     */
    public void generateReports() {

        System.out.println("\n========== FARM MONITORING RECORDS ==========");

        farmDatabase.displayRecords();
    }
}
