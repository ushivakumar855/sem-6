class Vehicle{
    String vehicleName;

    public Vehicle(String name) {
        System.out.println("parent constructor called ");
        this.vehicleName = name;
    }
    
    void vehicleInfo(){
        System.out.println("Vehicle info inside the class vehicle is being called.");
        System.out.println("vehicle : "+vehicleName);
    }
}

class Car extends Vehicle{
    String model;
    Car(String name , String model){
        System.out.println("Constructor inside the car class is being called. ");
        this.model = model;
        super(name);
    }

    void carInfo(){
        super.vehicleInfo();
        System.out.println("carName : "+ super.vehicleName);
    }

    void vehicleInfo(){
        System.out.println("Vehicle info inside the class Car is being called.");
        System.out.println("vehicle : "+vehicleName);
    }
}

class CarDemo{
    public static void main(){

        Vehicle c1 = new Car("BMW","12f");
        // System.out.println(c1.model);
        // c1.carInfo();
        c1.vehicleInfo();

    }
}