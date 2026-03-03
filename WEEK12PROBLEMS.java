public class WEEK12PROBLEMS {
    public static void main(String[] args) {
        // Define radius of Earth in km
        double radiusKm = 6378;

        // Calculate volume in cubic kilometers using (4/3) * pi * r^3
        double volumeKm = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);

        // Convert volume to cubic miles using 1 km = 1.6 miles => 1 km^3 = 1.6^3 miles^3
        double volumeMiles = volumeKm / Math.pow(1.6, 3);

        // Display the result
        System.out.println("The volume of earth in cubic kilometers is " + volumeKm + " and cubic miles is " + volumeMiles);
    }
}