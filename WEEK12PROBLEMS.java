public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Define fee and discount percentage
        double fee = 125000;
        double discountPercent = 10;

        // Calculate discount and discounted fee
        double discount = (discountPercent / 100) * fee;
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + discountedFee);
    }
}