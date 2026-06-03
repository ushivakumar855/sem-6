class Employee{
    int eId ;
    String name;
    int salary;

    // int eCount;
    static int eCount;
    // private static int eCount;

    public Employee(int eId, String name, int salary){  //constructor
        this.eId = eId;
        this.name = name;
        this.salary = salary;
        // this.eCount++;
        eCount++;
    }



    // instance method
    void display(){
        System.out.printf("eId : %d \nname : %s \nsalary : %d\n",eId,name,salary);
        System.out.printf("ECount : %d\n",eCount);
        System.out.println("==========================================================================");

    }


    // int getEmpCount(){
    //     return eCount;
    // }
}


class StaticInstance{

    public static void main(String[] args) {
        Employee e1 = new Employee(1,"abc",100);
        Employee e2 = new Employee(1,"def",1000);


        e1.display();
        e2.display();   
        System.out.println("Emp count using class : "+Employee.eCount);
        // System.out.println("Emp count using get : "+e1.getEmpCount());
    }

}