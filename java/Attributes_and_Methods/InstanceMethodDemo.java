class Mobile{
    String model;
    String camera;

    public Mobile(String model, String camera) {
        //Instance attribute
        this.model = model;
        this.camera = camera;
    }

    // Instance method
    void makeCall(long phNum){
        System.out.println("Calling.."+phNum);
    }

}

class InstanceMethodDemo{
    public static void main(String[] args) {
        Mobile m1 = new Mobile("IPhone 16 pro","12 MP");

        System.out.println("m1.model :"+m1.model);
        System.out.println("m1.camera :"+m1.camera);

        //Calling instance method. 
        m1.makeCall(8884607380L);
    }
}