class Employee {
    String name;
    int empId;

    // parameterized constructor - child class has to call
    public Employee(String name, int id) {
        System.out.println("Employee constructor");
        this.name = name;
        empId = id;
    }

    void work() {
        System.out.println("Employee: working on assigned task");
    }

    void display(){
        System.out.println("Name:" + name);
        System.out.println("EMp ID:" + empId);
    }
}

class Developer extends Employee {

    String skill;
    public Developer(String name, int id, String skill) {
        super(name, id);
        System.out.println("Developer constructor");
        this.skill = skill; 
    }

    // method overriding 
    void work(){
        System.out.println("Developer: doing coding");
    }

    void display(){
        super.display();
        System.out.println("Skill: " + skill);
    }
}

class Tester extends Employee {

    String tool;

    public Tester(String name, int id, String testingTool) {
        super(name, id);
        tool = testingTool;
        System.out.println("Tester Constructor");
    }

    @Override // optional annotation - good to have
    void work() {
        System.out.println("Tester: doing testing");
    }
    
    void display(){
        super.display();
        System.out.println("Testing tool: " + tool);
    }
}

public class OverridingDemo {

    public static void main(String[] args) {
        
       Employee emp1 = new Employee("John", 10);

        Employee emp2 = new Developer("Merry", 11, "Java");
       Employee emp3 = new Tester("Robert", 12, "Selenium");

    emp1.display();
    emp2.display();
    emp3.display();

        // emp1.work(); // Employee work() executed
        // emp2.work(); // develepor's work() executed
        // emp3.work(); // Tester work() executed
    }

}