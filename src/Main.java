import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double tempC = 0;
        double tempF;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("Enter the temperature in Celsius: ");

            if (in.hasNextDouble()) {
                tempC = in.nextDouble();
                in.nextLine(); // clear the newline buffer
                done = true;   // valid number, end the loop
            } else {
                trash = in.nextLine(); // read the bad input as a String
                System.out.println("\nYou said the temperature was: " + trash);
                System.out.println("You have to enter a valid numeric amount!");
            }
        } while (!done);

        // Calculate Fahrenheit
        tempF = (tempC * 9.0 / 5.0) + 32.0;

        // Output results
        System.out.printf("A temperature of %.2f Celsius is equivalent to %.2f Fahrenheit.\n", tempC, tempF);
    }
}