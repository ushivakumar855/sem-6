class Student {

    void register(int rollNo){
        // registering student
        System.out.println("Registering student with roll no :" 
            + rollNo);
    }

    void register(int rollNo, String name){
        System.out.println("Registering student with roll no :" 
            + rollNo + " and name: " + name);
    }

    void register(int marks, int rollNo) {
        System.out.println("Registering student with roll no :" 
            + rollNo + " and marks: " + marks);
    }
}



public class MethodOverloadingDemo {

    public static void main(String[] args) {
        
        Student std = new Student();
        std.register(1);
        std.register(100, 2);
        std.register(3, "john");
    }
}