package Problem4_Facade;

public class OrderTrackingService {
    public void trackOrder(String orderId) {
        System.out.println("Tracking order ID: " + orderId + ". Status: Shipped.");
    }
}
