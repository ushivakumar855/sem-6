class Person{
    static String name = "Shiva";
    static int age = 21;
}

class classAttributeDemo{

    public static void main(String[] args) {

        //  Accessing class attributes using class 
        System.out.println("Person.name : "+Person.name);
        System.out.println("Person.age : "+Person.age);

        //Accessing class attributes using objects 
        Person p = new Person();
        System.out.println("p.name : "+p.name);
        System.out.println("p.age : "+p.age);

    }

}