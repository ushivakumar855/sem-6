interface Flyable{

    void fly();
}

interface Walkable {
    void walk();
}

class Dog implements Walkable {

    @Override
    public void walk() {
        System.out.println("Dog is walking");
    }
    
}

class Bird implements Flyable, Walkable {

    @Override
    public void walk() {
        System.out.println("Bird is walking");
     }

    @Override
    public void fly() {
        System.out.println("Bird is flying");
    }

}


public class MultipleInterfaces{

    public static void main(String[] args) {
        Dog tommy = new Dog();
        tommy.walk();

        Bird birdy = new Bird();
        birdy.walk();
        birdy.fly();

    }
}