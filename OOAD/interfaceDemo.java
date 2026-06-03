
// 6/2/26

// interface tell what to do
interface Payment{
    void pay(int amount);
}

//calss implemnt interface
class CreditCard implements Payment{
    public void pay(int amount){    // if u don't make public u get error
        System.out.println("Paying by the Credit card : "+amount);
    }
}

class CashPayemnt implements Payment{
     @Override // indication to the compiler
    public void pay(int amount){
        System.out.println("Paying by the cash : "+amount);
    }
}

class interfaceDemo{
    //@Override // indication to the compiler
    public static void main(String[] args) {

        Payment p1;
        // System.out.println(p1);
        p1 = new CreditCard();   // p1 : reference to obj 
        System.out.println(p1);
        //p1.pay(100);

        Payment p2 ;
        p2 = new CashPayemnt();
        //p2.pay((200));
        
    }
}