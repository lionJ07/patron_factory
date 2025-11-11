package patron_factory;
public class NotificationFactory {
    public static Notification createNotification(String type) {
        if (type == null || type.isEmpty()) {
            return null;
        }

        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "whatsapp":
                return new WhatsappNotification();
            default:
                throw new IllegalArgumentException("Tipo de notificación no disponibke: " + type);
        }
    }
}
