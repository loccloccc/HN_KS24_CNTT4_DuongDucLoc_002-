package refactoring.notification;

import refactoring.model.Patient;

@FunctionalInterface
public interface NotificationSender {
    void send(Patient patient, String message);

    NotificationSender SMS = (patient, message) -> 
        System.out.println("Sending SMS to " + patient.phone() + " for " + message + "...");

    NotificationSender ZALO = (patient, message) -> 
        System.out.println("Sending ZALO to " + patient.phone() + " for " + message + "...");
}
