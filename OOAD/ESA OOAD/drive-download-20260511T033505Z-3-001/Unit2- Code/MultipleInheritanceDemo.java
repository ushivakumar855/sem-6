

abstract class BankAccount{
    String accHolder;
    protected int accNumber;
    int balance;

    int getAccountNumber(){
        return accNumber;
    }

    abstract void calculateInterest();

    void display() {
        System.out.println("Name: " + accHolder);
        System.out.println("Number: " + accNumber);
        System.out.println("Balance: " + balance);
    } 

}

// interfaces
interface CreditInterface {
    boolean credit(int amount);
}

interface DebitInterface {
    boolean debit(int amount);
}

// Multiple inheritance
class SavingAccount  extends BankAccount
     implements CreditInterface, DebitInterface
    {
    double interestRate = 7.5;

    public SavingAccount(String name, int accNo) {
        this.accHolder = name;
        this.accNumber = accNo;
    }

    @Override
    void calculateInterest() {
       double interest = balance * interestRate / 100;
       System.out.printf("interest: %.2f \n", interest);
    }

    @Override
    public boolean credit(int amount) {
        balance += amount; // balance = balance + amount;
        return true;
    }

    @Override
    public boolean debit(int amount) {
       if (amount < balance){
        balance -= amount;
        return true;
       } 
       return false;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Interest Rate:" + interestRate);
    }

    @Override
    public String toString() {
        return "Saving Account holder: " + accHolder;
    }

    @Override
    public boolean equals(Object obj) {
        //Type Casting
        SavingAccount accountToCompare = (SavingAccount)obj;
        
        if(this.accHolder.equals(accountToCompare.accHolder)){
            if(this.accNumber == accountToCompare.accNumber ){
                return true;
            }
        }
        return false;
    }
  
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        
        //SavingAccount account = new SavingAccount("John Smith", 123);

        // account.credit(1000);
        // account.debit(400);
        // account.calculateInterest();
        // account.display();

        SavingAccount account1 = new SavingAccount("John Smith", 123);
        SavingAccount account2 = new SavingAccount("John Smith", 123);

        System.out.println(account1);
        String str = account1.toString();

        // == operator - checks references 
        if(account1 == account2){
            System.out.println("referencing the same object");
        }else {
            System.out.println("referencing Different objects");
        }
        
        if(account1.equals(account2)){
            System.out.println("Same accounts");
        }else {
            System.out.println("Different accounts");
        }


        Object obj = account1;
        System.out.println(((SavingAccount)obj).accHolder);

        obj = "123";
        if(obj instanceof String){
            int len = (obj).length();
            System.out.println("Length:" + len);
        } else {
            System.out.println("The object is not of type String");
        }
    }
}