import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double gallons = 0;
        double mpg = 0;
        double pricePerGallon = 0;
        String trash = "";
        boolean done = false;

        // 1. Bulletproof input for Gallons of Gas
        do {
            System.out.print("Enter the number of gallons of gas in the tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid numeric amount for gallons!");
            }
        } while (!done);

        done = false; // Reset done to false for the next loop

        // 2. Bulletproof input for Fuel Efficiency (MPG)
        do {
            System.out.print("Enter the fuel efficiency in miles per gallon: ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid numeric amount for MPG!");
            }
        } while (!done);

        done = false; // Reset done to false for the last loop

        // 3. Bulletproof input for Price of Gas
        do {
            System.out.print("Enter the price of gas per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                in.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid numeric amount for price!");
            }
        } while (!done);

        // Calculations
        double costPer100Miles = (100.0 / mpg) * pricePerGallon;
        double maxDistance = gallons * mpg;

        // Displaying Results
        System.out.println("\n--- Fuel Cost Analysis ---");
        System.out.printf("The cost to drive 100 miles is: $%.2f\n", costPer100Miles);
        System.out.printf("With %.1f gallons, the car can go: %.1f miles\n", gallons, maxDistance);
    }
}