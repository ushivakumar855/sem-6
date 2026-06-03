public class NotificationFactory {
    public static Notification getNotification(String type) {
        if (type == null) return null;
        if (type.equalsIgnoreCase("EMAIL")) {
            return EmailNotification.getInstance();
        } else if (type.equalsIgnoreCase("SMS")) {
            return SMSNotification.getInstance();
        } else if (type.equalsIgnoreCase("PUSH")) {
            return PushNotification.getInstance();
        }
        return null;
    }
}
