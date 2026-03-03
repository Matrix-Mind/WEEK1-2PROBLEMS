import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for two numbers
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        // Calculate quotient using division operator and remainder using modulus operator
        int quotient  = number1 / number2;
        int remainder = number1 % number2;

        // Display the result
        System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder
                + " of two number " + number1 + " and " + number2);

        input.close();
    }
}