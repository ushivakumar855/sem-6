class Overloaded {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(double a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        Overloaded d = new Overloaded();
        d.add(5, 3);       // int version
        d.add(5.5, 2.5);   // double version
    }
}
