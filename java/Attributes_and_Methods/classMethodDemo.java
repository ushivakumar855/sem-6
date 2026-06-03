

class Person{
    static String name = "Shiva";
    static int age = 21;

    static void setAge(int newAge){
        age = newAge;
    }
}

class classMethodDemo{

    public static void main(String[] args) {

        //  Accessing class method using class 
        Person.setAge(22);
        System.out.println("Person.age : "+Person.age);

        // Accessing the class method using an object 
        Person p = new Person();
        p.age = 22;
        System.out.println("p.age : "+p.age);

    }

}