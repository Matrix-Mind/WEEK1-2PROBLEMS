import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for a, b, and c as double values
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        // Compute double operations (operator precedence: * and / before + and %)
        double result1 = a + b * c;   // b*c is evaluated first, then added to a
        double result2 = a * b + c;   // a*b is evaluated first, then c is added
        double result3 = c + a / b;   // a/b is evaluated first, then added to c
        double result4 = a % b + c;   // a%b is evaluated first, then added to c

        // Display the result
        System.out.println("The results of Double Operations are "
                + result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        input.close();
    }
}