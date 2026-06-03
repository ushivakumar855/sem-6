// in java int/int is int 
// if u want to het float value , then float/int 

// method overloading in java : method name, different parameters


class Student{
    int p,q;

    // Student() {
    // }

    // Student(Student s){

    //     this.p = s.p;
    //     this.q = s.q;
    // }

    void add(Student s){

        int res = s.p+s.q;
        System.out.printf("(inside student class)p: %d, q: %d",s.p,s.q);
        System.out.println();
        s.p = 200;
    }
}

// class Utility{
//     // pass by value
//     void add(int a, int b){
//         // here a, b are formal parameters
//         int result = a + b;
//         System.out.println("Result : "+ result);
//         a = 100;
        
//         System.out.printf("a : %d",a);
//         System.out.println();
//     }
// }

// public class PassByReference{
//     public static void main(String[] args){
//         // Utility util = new Utility();
//         // int arg1 = 10;
//         // int arg2 = 20;

//         // util.add(arg1, arg2);
//         // System.out.printf("a : %d , b : %d",arg1,arg2);

//         //pass by reerence
//         Student s1 = new Student();
//         int arg1 = 10;
//         int arg2 = 20;

//         Student s2 = new Student();
//         s2.add(s1);
//         System.out.printf("(inside main) p : %d , q : %d",s1.arg1,s1.arg2);

//     }
// }



public class PassByReference {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.p = 10;
        s1.q = 20;

        Student s2 = new Student();
        s2.add(s1);

        System.out.printf("(inside main) p : %d , q : %d", s1.p, s1.q);
    }
}
