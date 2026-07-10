import java.util.Scanner;

public class AgeCategory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        if (age > 0 && age <= 4) {
            System.out.println("You're Infant");
        }
        else if (age > 4 && age <= 12) {
            System.out.println("You're Child");
        }
        else if (age > 12 && age <= 19) {
            System.out.println("You're Teen");
        }
        else if (age > 19 && age <= 50) {
            System.out.println("You're Adult");
        }
        else if (age > 50 && age <= 80) {
            System.out.println("You're Old");
        }
        else {
            System.out.println("K");
        }

        System.out.println("Thank You");

        sc.close();
    }
}