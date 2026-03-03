import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for a, b, and c as int values
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        // Compute integer operations (operator precedence: * and / before + and %)
        int result1 = a + b * c;   // b*c is evaluated first, then added to a
        int result2 = a * b + c;   // a*b is evaluated first, then c is added
        int result3 = c + a / b;   // a/b is evaluated first, then added to c
        int result4 = a % b + c;   // a%b is evaluated first, then added to c

        // Display the result
        System.out.println("The results of Int Operations are "
                + result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        input.close();
    }
}