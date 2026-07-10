




import java.util.Scanner;

public class NestedIf {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		if (!sc.hasNextInt()) {
			System.out.println("Please enter a valid integer.");
			sc.close();
			return;
		}
		int num = sc.nextInt();

		if (num > 0) {
			// positive -> check even or odd
			if (num % 2 == 0) {
				System.out.println("The number is positive and even.");
			} else {
				System.out.println("The number is positive and odd.");
			}
		} else if (num < 0) {
			// n
			if (num < -100) {
				System.out.println("The number is negative and less than -100.");
			} else {
				System.out.println("The number is negative and not less than -100.");
			}
		} else {
			// zero
			System.out.println("The number is zero");
		}

		sc.close();
	}
}