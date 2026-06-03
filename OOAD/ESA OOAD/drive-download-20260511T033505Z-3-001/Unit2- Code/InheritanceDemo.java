class Employee{
    void work(){
        System.out.println("Employee is working");
    }
}

class Developer extends Employee{
    void doCoding(){
        System.out.println("Developer is coding");
    }
}

class Manager extends Employee{
    void manage(){
        System.out.println("Manager is managing team");
    }
}

class SeniorManager extends Manager{
    void makeDecision(){
        System.out.println("Senior Manager takes high level decisions");
    }
}
// Muliti-level iheritance

public class InheritanceDemo{

    public static void main(String[] args) {
        SeniorManager obj = new SeniorManager();
        obj.work();// from Employee
        obj.manage(); // from Manager
        obj.makeDecision(); // from SeniorManager


        if (obj instanceof Manager) {
            System.out.println("It is Manager");
        }

        if (obj instanceof Employee) {
            System.out.println("It is Employee");
        }

        Employee john = new Developer();

        john = new Manager();
        
    }
}