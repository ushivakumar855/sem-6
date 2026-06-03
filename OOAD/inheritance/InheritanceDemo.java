class Employee{

    String name;
    int empId;

    //The parent has a parameterized constructor. The rule id child class has to supply that. 
    public Employee(String name, int id) {
        System.out.println("Employee class constructor is being called. ");
        this.name = name;
        this.empId = id;
    }

    void work(){
        System.out.println("Employee working on the assigned task.");
    }
}

class Developer extends Employee{
    
    public Developer(String name,int id){
        super(name, id);
        System.out.println("Developer Constructor.");
    }

    //overriding
    void work(){
        System.out.println("Developer working on code.");
    }

}

class Tester extends Employee{

    public Tester(String name,int id){
        super(name, id);
        System.out.println("Developer Constructor.");
    }
    
    //overriding
    void work(){
        System.out.println("Tested doing testing.");
    }

}

// class OverridingDemo{

// }

class InheritanceDemo{

    public static void main(String[] args) {
        Employee emp1 = new Employee("Shiva",1);

        // Employee emp2 = new Developer("Tarun",2);   //  Because of inheritance 
        // Employee emp3 = new Tester("Vamshi",3); 
        emp1.work();
        System.out.println("==============================================");
        // emp2.work();
        System.out.println("==============================================");
        // emp3.work();

    }

}