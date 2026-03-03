import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Take user input for height in centimeters
        double heightCm = input.nextDouble();

        // Convert cm to total inches (1 inch = 2.54 cm)
        double totalInches = heightCm / 2.54;

        // Convert total inches to feet and remaining inches (1 foot = 12 inches)
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        // Display the result
        System.out.println("Your Height in cm is " + heightCm + " while in feet is " + feet + " and inches is " + inches);

        input.close();
    }
}