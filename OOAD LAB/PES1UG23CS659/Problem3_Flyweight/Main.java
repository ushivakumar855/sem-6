package Problem3_Flyweight;

public class Main {
    public static void main(String[] args) {
        Forest forest = new Forest();

        forest.plantTree(10, 20, "Oak", "Green", "Rough");
        forest.plantTree(15, 25, "Oak", "Green", "Rough");
        forest.plantTree(30, 40, "Pine", "Dark Green", "Needle");
        forest.plantTree(50, 60, "Oak", "Green", "Rough");

        System.out.println("\nDrawing the entire forest:");
        forest.draw();
    }
}
