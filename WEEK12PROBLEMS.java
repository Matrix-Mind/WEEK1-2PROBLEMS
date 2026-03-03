import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for temperature in Celsius
        double celsius = input.nextDouble();

        // Convert Celsius to Fahrenheit using (°C × 9/5) + 32 = °F
        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        // Display the result
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}