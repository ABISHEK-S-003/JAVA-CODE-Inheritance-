class Notification {
    String recipient, message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("To: " + recipient);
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
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("\nEmail Notification");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        System.out.println("\nSMS Notification");
        System.out.println("Phone: " + phone);

        if (message.length() > limit)
            message = message.substring(0, limit);

        super.send();
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("\nPush Notification");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

class Inheritance9 {
    public static void main(String[] args) {
        EmailNotification e = new EmailNotification(
            "Kumar", "Your order has been shipped",
            "Order Update", true);

        SMSNotification s = new SMSNotification(
            "Kumar", "Your order has been shipped",
            "9876543210", 20);

        PushNotification p = new PushNotification(
            "Kumar", "Your order has been shipped",
            "DEV101", "High");

        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);

        e2.send();
        s2.send();
        p2.send();
    }
}