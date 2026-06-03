class Loan {

    double calculateEmi(int amount){
       int duration = 12;
       double rate = 10.0;
        double emi = amount * rate / duration;
       return emi; 
    }

    double calculateEmi(int amount, double rate){
       int duration = 12;
    
       double emi = amount * rate / duration;
       return emi; 
    }

    double calculateEmi(int amount, double rate, int duration){
      
       double emi = amount * rate / duration;
       return emi; 
    }
}

public class Overloading {
    public static void main(String[] args) {
        Loan loan = new Loan();
        double emi = loan.calculateEmi(1000);
        System.out.println("EMI with default rate and duration:" + emi);
        emi = loan.calculateEmi(1000, 7.5);
        System.out.println("EMI with 7.5 rate and default duration:" + emi);
        emi = loan.calculateEmi(1000, 7.5, 24);
        System.out.println("EMI with 7.5 rate and duration 24 months:"
                         + emi);
        
    }
}