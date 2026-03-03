import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for unit price and quantity
        double unitPrice = input.nextDouble();
        int quantity     = input.nextInt();

        // Calculate total price
        double totalPrice = unitPrice * quantity;

        // Display the result
        System.out.println("The total purchase price is INR " + totalPrice
                + " if the quantity " + quantity + " and unit price is INR " + unitPrice);

        input.close();
    }
}