// default constructor - supplied by compiler
class Student {
    int rollNo;
    String name;

    void printInfo(){
        System.out.println("rollNo:" + rollNo);
        System.out.println("Name:" + name);
    }
}

class University{
    String name;
    String website;

    University(){
        name = "PES University";
        website = "www.pes.edu";
    }

    // Parameterized constructor
    public University(String name, String website) {
        this.name = name;
        this.website = website;
        System.out.println("Parameterized constructor called");
    }
    
    // copy constructor - no reference sharing
    University(University old) {
        this.name = new String(old.name);
        this.website = new String(old.website);
    }

    void displayInfo(){
        System.out.println("Name: "+ name);
        System.out.println("Website: " + website);
    }
}


public class ConstructorDemo{
    public static void main(String[] args) {
        Student std1 = new Student();
        std1.printInfo();

        University u1 = new University();
        u1.displayInfo();

        University iitr = new University("IIT Roorkee", 
                "www.iitr.com");

        iitr.displayInfo();

        University iitrOnline = new University(iitr);
        iitrOnline.displayInfo();
    }

}