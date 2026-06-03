class Test {

    int x = 10;

    void change(Test t) {
        t.x = 50;
    }

    public static void main(String[] args) {

        Test obj = new Test();
        System.out.println(obj.x);

        obj.change(obj);

        System.out.println(obj.x);
    }
}