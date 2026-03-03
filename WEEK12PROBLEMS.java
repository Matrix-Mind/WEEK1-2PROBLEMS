import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Declare km variable and take user input
        double km;
        km = input.nextDouble();

        // Calculate miles using 1 mile = 1.6 km
        double miles = km / 1.6;

        // Display the result
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");

        input.close();
    }
}