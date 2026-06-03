class Mobile{
    String model;
    String camera;

    public Mobile(String model, String camera) {
        this.model = model;
        this.camera = camera;
    }

}

class InstanceAttributeDemo{
    public static void main(String[] args) {
        Mobile m1 = new Mobile("IPhone 16 pro","12 MP");

        System.out.println("m1.model :"+m1.model);
        System.out.println("m1.camera :"+m1.camera);
    }
}