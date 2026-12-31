package SOLID.DIP;


/*
D - DEPENDENCY INVERSION PRINCIPLE (DIP)

Purpose:
High-level class ko directly low-level class par
dependent nahi hona chahiye.

Dono ko abstraction (interface) par depend hona chahiye.

Example:
NotificationService = High-level module
EmailService        = Low-level module
SMSService          = Low-level module
Notification        = Abstraction

Bad Design:
NotificationService ke andar:
EmailService email = new EmailService();

Good Design:
NotificationService ko Notification interface
constructor ke through provide karo.
*/

// 1. Abstraction
interface Notification {

    void send(String message);
}

// 2. Low-level implementation: Email
class EmailService implements Notification {

    @Override
    public void send(String message) {

        System.out.println("Email: " + message);
    }
}

// 3. Low-level implementation: SMS
class SMSService implements Notification {

    @Override
    public void send(String message) {

        System.out.println("SMS: " + message);
    }
}

// 4. High-level module
class NotificationService {

    private Notification notification;

    // Constructor Injection
    // Dependency bahar se provide ki ja rahi hai.
    NotificationService(Notification notification) {

        this.notification = notification;
    }

    public void notifyUser(String message) {

        notification.send(message);
    }
}

// Main class
public class DIP {

    public static void main(String[] args) {

        // Email notification
        Notification email = new EmailService();

        NotificationService emailService =
            new NotificationService(email);

        emailService.notifyUser("Welcome to our application!");

        // SMS notification
        Notification sms = new SMSService();

        NotificationService smsService =
            new NotificationService(sms);

        smsService.notifyUser("Your OTP is 1234");
    }
}
