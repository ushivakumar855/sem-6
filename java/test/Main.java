 class Mammal{

    public Mammal() {
        System.out.println("this is from Mammal");
    }

   
}

class Horse extends Mammal{
    // I have not declared string name.
    public Horse() {
        System.out.println("This is form Horse");
    }

}


class Main{
    public static void main(String[] args){
        Horse h = new Horse();

    }
}
