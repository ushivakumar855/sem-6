public class SMSNotification implements Notification {
    private static SMSNotification instance;
    private SMSNotification() {}
    public static synchronized SMSNotification getInstance() {
        if (instance == null) {
            instance = new SMSNotification();
        }
        return instance;
    }
    @Override
    public void send(String message) {
        System.out.println("SMS Sent: " + message);
    }
}
