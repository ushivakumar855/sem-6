public class Main {
    public static void main(String[] args) {
        Notification email = NotificationFactory.getNotification("EMAIL");
        email.send("Welcome to AWS!");

        Notification sms = NotificationFactory.getNotification("SMS");
        sms.send("Your OTP is 123456.");

        Notification push = NotificationFactory.getNotification("PUSH");
        push.send("New deal available!");

        Notification email2 = NotificationFactory.getNotification("EMAIL");
        System.out.println("Are email instances the same? " + (email == email2));
    }
}
