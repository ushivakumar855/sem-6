
class Student {
    int marks;
    double percentage;

}

class Utility {


    // pass by value - for premitive type- changes to formal parameters 
    // are not reflected outside
    void add(int a, int b){
        int result = a + b;
        System.out.println("Sum result: " + result);
        a=100;
    }

    // pass-by-reference - non-premitive type- 
    // changes done are reflected outside
    void calculatePercentage(Student s, int total){

        s.percentage = (double) s.marks / total * 100;
    }

    void getPercentage(Student s, int total){
        s = new Student(); // reassignment
        s.percentage = (double) s.marks / total * 100;
        System.out.println("inside percentage:" + s.percentage);
    }

}

public class PassByReferenceDemo{

    public static void main(String[] args) {
        Utility util = new Utility();
        int arg1 = 10;
        int arg2 = 20;
        util.add(arg1, arg2);
        System.out.println("arg1: " + arg1);

        Student std = new Student();
        std.marks = 150;

        System.out.println("Percentage before: " + std.percentage);
        util.calculatePercentage(std, 200);
        System.out.println("Percentage: " + std.percentage);

        util.getPercentage(std, 200);
        System.out.println("Percentage:" + std.percentage);
    }
}