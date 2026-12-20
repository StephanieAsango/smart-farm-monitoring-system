package com.smartfarm.app;

    /**
 * AlertSystem Class
 *
 * Responsible for generating and displaying notifications
 * whenever the farm monitoring system identifies an issue.
 */
public class AlertSystem {

    // Stores the notification message.
    private String alertMessage;

    // Stores the severity level of the alert.
    private String alertLevel;

    /**
     * Generates an alert based on the supplied message.
     *
     * @param message The notification message.
     */
    public void generateAlert(String message) {

        // Store the supplied notification.
        alertMessage = message;

        // Determine the severity of the notification.
        String lowerMessage = message.toLowerCase();

        if (lowerMessage.contains("critical")
                || lowerMessage.contains("danger")
                || lowerMessage.contains("severe")) {

            alertLevel = "HIGH";

        } else if (lowerMessage.contains("warning")
                || lowerMessage.contains("low")
                || lowerMessage.contains("detected")) {

            alertLevel = "MEDIUM";

        } else {

            alertLevel = "INFORMATION";
        }

        // Display the generated notification.
        displayAlert();
    }

    /**
     * Displays the current notification.
     */
    public void displayAlert() {

        if (alertMessage == null || alertMessage.isEmpty()) {
            System.out.println("No alerts available.");
            return;
        }

        System.out.println("\n========== FARM ALERT ==========");
        System.out.println("Alert Level: " + alertLevel);
        System.out.println("Message: " + alertMessage);
        System.out.println("================================");
    }
}
    

