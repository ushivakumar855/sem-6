public class PushNotification implements Notification {
    private static PushNotification instance;
    private PushNotification() {}
    public static synchronized PushNotification getInstance() {
        if (instance == null) {
            instance = new PushNotification();
        }
        return instance;
    }
    @Override
    public void send(String message) {
        System.out.println("Push Notification Sent: " + message);
    }
}
