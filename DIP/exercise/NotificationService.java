package exercise;

/**
 * DIP Exercise - This code violates the Dependency Inversion Principle
 * 
 * Problem: The NotificationService (high-level module) directly depends on
 * concrete implementations (EmailSender, SMSSender) instead of abstractions.
 * 
 * DIP states: 
 * 1. High-level modules should not depend on low-level modules. 
 *    Both should depend on abstractions.
 * 2. Abstractions should not depend on details. 
 *    Details should depend on abstractions.
 * 
 * Your task: Refactor this code to follow the Dependency Inversion Principle
 */

// Low-level module - Email
class EmailSender {
    public void sendEmail(String to, String message) {
        System.out.println("Sending EMAIL to " + to + ": " + message);
    }
}

// Low-level module - SMS
class SMSSender {
    public void sendSMS(String phoneNumber, String message) {
        System.out.println("Sending SMS to " + phoneNumber + ": " + message);
    }
}

// Low-level module - Push Notification
class PushNotificationSender {
    public void sendPush(String deviceId, String message) {
        System.out.println("Sending PUSH to device " + deviceId + ": " + message);
    }
}

// High-level module - VIOLATES DIP!
// This class directly depends on concrete implementations
public class NotificationService {
    // Direct dependencies on concrete classes - BAD!
    private EmailSender emailSender;
    private SMSSender smsSender;
    private PushNotificationSender pushSender;

    public NotificationService() {
        // Creating dependencies internally - tightly coupled!
        this.emailSender = new EmailSender();
        this.smsSender = new SMSSender();
        this.pushSender = new PushNotificationSender();
    }

    public void notifyByEmail(String email, String message) {
        emailSender.sendEmail(email, message);
    }

    public void notifyBySMS(String phone, String message) {
        smsSender.sendSMS(phone, message);
    }

    public void notifyByPush(String deviceId, String message) {
        pushSender.sendPush(deviceId, message);
    }

    // Problem: To add a new notification type (e.g., WhatsApp),
    // we must modify this class!
    // Also: Testing is difficult because we can't mock the dependencies
}

class Main {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.notifyByEmail("user@example.com", "Welcome to our service!");
        service.notifyBySMS("+1234567890", "Your code is 123456");
        service.notifyByPush("device-abc-123", "You have a new message");
    }
}
