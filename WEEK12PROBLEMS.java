import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for temperature in Fahrenheit
        double fahrenheit = input.nextDouble();

        // Convert Fahrenheit to Celsius using (°F - 32) x 5/9 = °C
        double celsiusResult = (fahrenheit - 32) * 5.0 / 9.0;

        // Display the result
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        input.close();
    }
}