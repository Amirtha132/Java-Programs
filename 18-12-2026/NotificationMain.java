//Question 4: Notification System 
class Notification {
    void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
  
    void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotification extends Notification {
  
    void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotification extends Notification {
  
    void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationMain {
    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        n.sendNotification("Hello!");

        n = new SMSNotification();
        n.sendNotification("Your OTP is 1234");

        n = new PushNotification();
        n.sendNotification("New message received");
    }
}
