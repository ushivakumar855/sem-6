

interface Flyable{
    void fly();
    void walk();
}

interface Walkable{
    void walk();
}


class Dog implements Walkable{

    @Override
    public void walk(){
        System.out.println("Dog is walkable");
    }
}

class Bird implements Flyable,Walkable{
    @Override
    public void walk(){
        System.out.println("Bird is wakable");
    }

    @Override
    public void fly(){
        System.out.println("Bird is flyable");
    }
}


class MultipleInterface{
    public static void main(String[] args) {
        Bird b1 ;
        b1 = new Bird();
        b1.walk();
        b1.fly();
    }
}