class Person{
    //attributes
    String name;
    private int age;

    public static setAge(int newAge){
        age = newAge;
    }

    public static getAge(){
        return age;
    }

    //method
    void display(){
        System.out.println("Name "+name );
        System.out.println("Age "+age );
    }
}

class classDemo{
    public static void main(String[] args) {
        System.out.println("Hola shiva");

        Person p1 = new Person();
        p1.name = "shivaKumar";
        p1.age = 21;

        Person p2 = new Person();
        p2.name = "Tarun";
        p2.age = 20;

        p1.display();
        
    }
}