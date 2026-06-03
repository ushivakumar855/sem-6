interface Payment {

    void pay(int amount);
}

class CreditCardPayment implements Payment {

    public void pay(int amount){
        System.out.println("Paying by Credit Card: " + amount);
    }
}

class CashPayment implements Payment {

    @Override
    public void pay(int amount) {
        System.out.println("Paying by cash:" + amount);
    }
    
}



public class InterfaceDemo {

    public static void main(String[] args) {
        
        Payment p1;

        p1 = new CreditCardPayment();
        p1.pay(1000);

        p1 = new CashPayment();
        p1.pay(2000);
    }
}