import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for base and height in cm
        double base   = input.nextDouble();
        double height = input.nextDouble();

        // Calculate area in square centimeters
        double areaSqCm = 0.5 * base * height;

        // Convert area to square inches (1 in = 2.54 cm => 1 sq in = 2.54^2 sq cm)
        double areaSqIn = areaSqCm / (2.54 * 2.54);

        // Display the result
        System.out.println("The Area of the triangle in sq in is " + areaSqIn + " and sq cm is " + areaSqCm);

        input.close();
    }
}