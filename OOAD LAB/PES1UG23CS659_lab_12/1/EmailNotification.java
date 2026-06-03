public class EmailNotification implements Notification {
    private static EmailNotification instance;
    private EmailNotification() {}
    public static synchronized EmailNotification getInstance() {
        if (instance == null) {
            instance = new EmailNotification();
        }
        return instance;
    }
    @Override
    public void send(String message) {
        System.out.println("Email Sent: " + message);
    }
}
