//9.Notification Service
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\n--- Email Notification ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phoneNumber = s.phoneNumber;
        characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\n--- SMS Notification ---");

        if (message.length() > characterLimit) {
            message = message.substring(0, characterLimit);
        }

        super.send();
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceID, String priority) {
        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceID = p.deviceID;
        priority = p.priority;
    }

    void send() {
        System.out.println("\n--- Push Notification ---");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification(
            "Amirtha", "Your order has been shipped successfully",
            "Order Update", true
        );

        SMSNotification sms = new SMSNotification(
            "Amirtha", "Your order has been shipped successfully",
            "9876543210", 20
        );

        PushNotification push = new PushNotification(
            "Amirtha", "Your order has been shipped successfully",
            "DEV101", "High"
        );

        
        email.send();
        sms.send();
        push.send();

        
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        System.out.println("\n--- Resending Copies ---");
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
