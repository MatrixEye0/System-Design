
public class SimpleFactory {

    // =====================================================
    // 1. PRODUCT INTERFACE
    // =====================================================

    // Sabhi notification classes common interface implement karengi.

    interface Notification {
        void send();
    }


    // =====================================================
    // 2. CONCRETE PRODUCTS
    // =====================================================

    static class EmailNotification implements Notification {

        @Override
        public void send() {
            System.out.println("Email Notification Sent");
        }
    }


    static class SMSNotification implements Notification {

        @Override
        public void send() {
            System.out.println("SMS Notification Sent");
        }
    }


    static class WhatsAppNotification implements Notification {

        @Override
        public void send() {
            System.out.println("WhatsApp Notification Sent");
        }
    }


    // =====================================================
    // 3. SIMPLE FACTORY
    // =====================================================

    static class NotificationFactory {

        // Factory object creation ki responsibility handle karti hai.

        public static Notification createNotification(String type) {

            if (type == null) {
                throw new IllegalArgumentException("Type cannot be null");
            }

            switch (type.toUpperCase()) {

                case "EMAIL":
                    return new EmailNotification();

                case "SMS":
                    return new SMSNotification();

                case "WHATSAPP":
                    return new WhatsAppNotification();

                default:
                    throw new IllegalArgumentException(
                        "Invalid notification type"
                    );
            }
        }
    }


    // =====================================================
    // 4. MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        // Client factory se object request karega.

        Notification n1 =
            NotificationFactory.createNotification("EMAIL");

        n1.send();


        Notification n2 =
            NotificationFactory.createNotification("SMS");

        n2.send();


        Notification n3 =
            NotificationFactory.createNotification("WHATSAPP");

        n3.send();
    }
}
