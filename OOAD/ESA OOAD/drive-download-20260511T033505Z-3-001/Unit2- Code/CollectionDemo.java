
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class CollectionDemo {

    static void arrayDemo(){
        // create array - fixed size - contigious memory allocation
        int[] numbers = new int[10];
       // int[] numbers = {1, 2, 3, 4}; // size fixed to 4

        // traditional for loop
        for(int i = 0; i < numbers.length ; i++){
            numbers[i] = i * 2;
        }

        System.out.println("Numbers:" + Arrays.toString(numbers));

        // for-each loop - no index
        for(int num: numbers){
            System.out.printf("\nSquare of %d = %d", num, num * num);
        }
    }

    static void arrayListDemo(){
        // ArrayList - ordered collection of non-primitive type
        // use wrapper classes corresponding to primitive type like 
        // Integer, Float, Double etc..

        // dynamic - no fixed size; can add(), remove()

        ArrayList<String> names = new ArrayList<>();
        names.add("john"); // append
        names.add("merry");
        names.add("robert");

        System.out.println("Names Before: " + names);
        names.add(1, "Tom"); // insert
        System.out.println("Names After: " + names);

    }

    static void stackDemo(){
        // LIFO
        // ordered collection of non-premitive types
        // push(), pop()
        Stack<Integer> numbers = new Stack<>();
        numbers.push(10);
        numbers.push(20);
        numbers.push(30);

        System.out.println("Stack:" + numbers);
        System.out.println("Top element:" + numbers.peek());

        while (!numbers.isEmpty()){
            Integer num = numbers.pop();
            System.out.println("Popped: " + num);
        }
    }


    public static void main(String[] args) {
       // arrayDemo();
       //arrayListDemo();
       stackDemo();
    }
}