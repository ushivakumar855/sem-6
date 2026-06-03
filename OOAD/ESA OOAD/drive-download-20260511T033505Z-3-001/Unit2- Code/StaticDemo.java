class Employee{

    // instance attributes
    int empId;
    String name;
    int salary;

    private static int empCount;

    public Employee(int empId, String name, int salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        empCount++;
    }

    // instance method - access static and non-static members
    void display(){
        System.out.println("Emp ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("--------------");
        System.out.println("Total Emp:" + empCount);
    }

    // static method - can access only static members
    static int getEmpCount(){
     
        return empCount;
    }
    
}


public class StaticDemo{
    public static void main(String[] args) {
        
        Employee emp1 = new Employee(1, "john", 1000);
        emp1.display();

        Employee emp2 = new Employee(2, "merry", 2000);
        emp2.display();

        System.out.println("All emp ids: " + emp1.empId + "," + emp2.empId);
    
        System.out.println("Emp Count:" + Employee.getEmpCount());
    }

}