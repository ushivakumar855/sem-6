package Problem4_Facade;

public class CheckoutFacade {
    private AccountService account;
    private InventoryService inventory;
    private PaymentService payment;
    private OrderTrackingService tracking;

    public CheckoutFacade() {
        this.account = new AccountService();
        this.inventory = new InventoryService();
        this.payment = new PaymentService();
        this.tracking = new OrderTrackingService();
    }

    public void completePurchase(String user, String product, double amount, String orderId) {
        System.out.println("Starting checkout process...");
        account.login(user);
        inventory.selectProduct(product);
        payment.makePayment(amount);
        tracking.trackOrder(orderId);
        System.out.println("Purchase completed successfully!\n");
    }
}
