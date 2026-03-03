import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for perimeter
        double perimeter = input.nextDouble();

        // Calculate side using Perimeter = 4 * side => side = perimeter / 4
        double side = perimeter / 4;

        // Display the result
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);

        input.close();
    }
}