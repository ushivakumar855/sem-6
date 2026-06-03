abstract class BankAccount{
    String accHolder;
    protected  int acccNumber;
    int balance;

    int getAccount(){
        return acccNumber;
    }

    abstract void calculateInterest();

    void display(){
        System.out.printf("Name : %s\naccNo : %d\nbalance : %s\n",accHolder,acccNumber,balance);
    }
}

//interface

interface creditInterface{

    boolean credit(int amount); // defalult public and abstract

}

interface debitInterface{
    boolean debit(int amount);

}

//Multiple Inheritance
class SavingAccount extends BankAccount implements creditInterface,debitInterface{
    double interestRate=7.5;

    public SavingAccount(String name,int accNo){
        this.accHolder = name;
        this.acccNumber = accNo;

    }

    @Override
    void calculateInterest(){
        double interest = balance*interestRate /100;
        System.out.printf("Interest : %.2f\n",interest);
    }

    @Override
    public boolean credit(int amount){
        balance+=amount;
        return true;
    }

    @Override
    public boolean debit(int amount){
        if(amount<balance){
            balance-=amount;
            return true;
        }
        return false;
    }

    @Override         // The object class to string 
    public String toString(){          
        return "saving acc : "+accHolder;
    }

    @Override
    public boolean equals(Object obj){   // obj is account2
        //type casting
        // String anotheNewString = ((SavingAccount)obj);

        SavingAccount accountToCompare = (SavingAccount)obj;
        if(this.accHolder==accountToCompare.accHolder){   // this referes to account1
            if(this.acccNumber==accountToCompare.acccNumber){
                return true;
            }
        }
        System.out.println("equals");
        return false;
    }
    

}

class MultipleInheritance{
    public static void main(String[] args) {

        // SavingAccount account = new SavingAccount("shiva",1);

        // account.credit(1000);
        // account.debit(500);
        // account.calculateInterest();
        // account.display();

        SavingAccount account1 = new SavingAccount("shiva",11);
        SavingAccount account2 = new SavingAccount("shiva",11);

        System.out.println(account1);
        System.out.println(account2);
        // String str1 = account1.toString();

        // if (account1==account2) {
        //     System.out.println("Same Account");
        // }

        if (account1.equals(account2)) {
            System.out.println("Same Account");
        }
        else{
            System.out.println("Different Account");
        }

        Object obj = account1;

        if(obj instanceof String){
            int len = ((String)obj).length();
            System.out.println("Length : "+len);
        }
        else{
            System.out.println("It's not the type of string. ");
        }
    }
}