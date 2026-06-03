package Problem4_Facade;

public class Main {
    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade();
        checkout.completePurchase("Shivakumar", "Gaming Laptop", 1200.0, "ORD12345");
    }
}
