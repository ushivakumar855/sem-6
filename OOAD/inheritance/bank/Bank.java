class BankAccount{    // cannot have final 
    int accNumber ;
    String accHolderName;

    public BankAccount(int accountNumer, String accountHolderName) {
        this.accNumber = accountNumer;
        this.accHolderName = accountHolderName;
    }

    void displayDetails(){
        System.out.printf("%s have Account Number : %s\n",accHolderName,accNumber);
    }
}

final class savingAccount extends BankAccount{         
    // savingAccount => subclass , BankAccount => supercalss
    int rate;

    public savingAccount(int accountNumer, String accountHolderName) {
        super(accountNumer,accountHolderName);
    }
    void displayDetails(){
        System.out.println("rate : "+rate);
    }
}


class Bank{
    public static void main(String[] args) {
        // BankAccount customer = new BankAccount(1234,"Shiva");
        // customer.displayDetails();

        savingAccount s1 = new savingAccount(1234,"Shiva");
        System.out.println("accHolderNAme : "+s1.accHolderName);
        System.out.println("accNo : "+s1.accNumber);
        s1.rate = 10;
        s1.displayDetails();
    }
}