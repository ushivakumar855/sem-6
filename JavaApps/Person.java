public class Person {
    private String firstName;
    private int age;

    public Person(String firstName, int age) {
        this.firstName = firstName;
        this.age = age;
        System.out.println("Hello World");
    }

    public static void main(String[] args) {
        new Person("John", 30);
    }
}