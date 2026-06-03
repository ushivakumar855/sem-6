// use actual emi formula

// p = loan
// r = monthly interest rate
// n = months

// emi = (amount*rate)/ duration

// java do not provide defalut parameters , while python supports

class Loan{

    double calculateEmi(double amount){
        double rate = 7.5;
        int duration = 12;
        return calculateEmi(amount,rate,duration);
    }

    double calculateEmi(double amount,double rate){
        int duration = 12;
        return calculateEmi(amount, rate, duration);

    }

    double calculateEmi(double amount,double rate, double duration){
        double monthlyRate = rate/(12*100);
        double emi = (amount*monthlyRate * Math.pow(1+monthlyRate,duration))/(Math.pow(1+monthlyRate,duration)-1);
        return emi;
    }


}

class  Overloaded_loan{
    public static void main(String[] args){

    Loan loan = new Loan();

    System.out.println("EMI (only amount): "+loan.calculateEmi(100000));   
    System.out.println("EMI ( amount + rate): "+loan.calculateEmi(100000,8));   
    System.out.println("EMI ( amount + rate + duration): "+loan.calculateEmi(100000,8,24));   
}
}