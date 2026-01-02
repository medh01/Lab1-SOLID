package solution;

import java.util.ArrayList;
import java.util.List;

/**
 * DIP Solution - Refactored to follow the Dependency Inversion Principle
 * 
 * Now:
 * 1. High-level module (NotificationService) depends on abstraction (MessageSender)
 * 2. Low-level modules (EmailSender, etc.) also depend on the abstraction
 * 3. Dependencies are injected, not created internally
 * 
 * Benefits:
 * - Easy to add new notification types without modifying NotificationService
 * - Easy to test with mock implementations
 * - Loose coupling between modules
 */

// Abstraction that both high-level and low-level modules depend on
interface MessageSender {
    void send(String recipient, String message);
    String getType();
}

// Low-level module - Email (implements abstraction)
class EmailSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending EMAIL to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "Email";
    }
}

// Low-level module - SMS (implements abstraction)
class SMSSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "SMS";
    }
}

// Low-level module - Push Notification (implements abstraction)
class PushNotificationSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending PUSH to device " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "Push";
    }
}

// New notification type - added WITHOUT modifying NotificationService!
class WhatsAppSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending WhatsApp to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "WhatsApp";
    }
}

// High-level module - Now depends on abstraction!
public class NotificationService {
    // Depends on abstraction, not concrete implementations
    private List<MessageSender> senders;

    // Dependencies are INJECTED, not created internally
    public NotificationService(List<MessageSender> senders) {
        this.senders = senders;
    }

    // Single method to send via any sender
    public void notify(String recipient, String message, String senderType) {
        for (MessageSender sender : senders) {
            if (sender.getType().equalsIgnoreCase(senderType)) {
                sender.send(recipient, message);
                return;
            }
        }
        System.out.println("No sender found for type: " + senderType);
    }

    // Send to all channels
    public void notifyAll(String recipient, String message) {
        for (MessageSender sender : senders) {
            sender.send(recipient, message);
        }
    }

    // Add a new sender at runtime
    public void addSender(MessageSender sender) {
        senders.add(sender);
    }
}

// Mock sender for testing
class MockSender implements MessageSender {
    private List<String> sentMessages = new ArrayList<>();

    @Override
    public void send(String recipient, String message) {
        sentMessages.add(recipient + ": " + message);
        System.out.println("MOCK: Would send to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "Mock";
    }

    public List<String> getSentMessages() {
        return sentMessages;
    }
}

class Main {
    public static void main(String[] args) {
        // Create senders
        List<MessageSender> senders = new ArrayList<>();
        senders.add(new EmailSender());
        senders.add(new SMSSender());
        senders.add(new PushNotificationSender());

        // Inject dependencies
        NotificationService service = new NotificationService(senders);

        // Use the service
        service.notify("user@example.com", "Welcome!", "Email");
        service.notify("+1234567890", "Your code is 123456", "SMS");
        service.notify("device-abc-123", "New message", "Push");

        // Add new sender at runtime - no code changes needed!
        service.addSender(new WhatsAppSender());
        service.notify("+1234567890", "Hello via WhatsApp!", "WhatsApp");

        System.out.println("\n=== Notify All Channels ===");
        service.notifyAll("user123", "Important announcement!");

        // Easy to test with mock
        System.out.println("\n=== Testing with Mock ===");
        MockSender mockSender = new MockSender();
        List<MessageSender> testSenders = new ArrayList<>();
        testSenders.add(mockSender);
        NotificationService testService = new NotificationService(testSenders);
        testService.notify("test@test.com", "Test message", "Mock");
        System.out.println("Messages sent: " + mockSender.getSentMessages());
    }
}
