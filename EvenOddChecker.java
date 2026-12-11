import java.util.Scanner;

public class EvenOddChecker {
    public static String checkEvenOdd(int number) {
        return (number % 2 == 0) ? "Even" : "Odd";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");

        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            System.out.println(number + " is " + checkEvenOdd(number) + ".");
        } else {
            System.out.println("Please enter a valid integer.");
        }

        scanner.close();
    }
}
