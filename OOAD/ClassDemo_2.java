
import java.time.LocalDate;
import java.util.Scanner;




class ClassDemo_2{
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        // System.out.println("today :"+today);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date_of_birth = LocalDate.parse(sc.next());
        System.out.println(date);

        LocalDate age = today - date_of_birth;
        System.out.println(age);
    }
}