class Person{

    // attributes
    String name;
    private int age; // data hiding

    public void setAge(int newAge){
        age = newAge;
    }

    public int getAge(){
        return age;
    }
    // methods
    void display(){
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
    }

}

public class ClassDemo{
    public static void main(String[] args) {
        Person p1 = new Person(); // memory allocated

        p1.name = "John";
       // p1.age = 24;
       p1.setAge(24);

        Person p2 = new Person();

        p2.name = "Merry";
        p2.age = 20;
        

        p1.display();
        p2.display();
    }
}