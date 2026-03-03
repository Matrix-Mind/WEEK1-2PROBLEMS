import java.util.Scanner;

public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Take user input for fee and discount percentage
        double fee = input.nextDouble();
        double discountPercent = input.nextDouble();

        // Compute the discount and discounted fee
        double discount = (discountPercent / 100) * fee;
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + discountedFee);

        input.close();
    }
}