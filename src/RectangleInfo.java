import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double width = 0;
        double height = 0;
        String trash = "";
        boolean done = false;

        // 1. Bulletproof input for Width
        do {
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                in.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid numeric amount for the width!");
            }
        } while (!done);

        done = false; // Reset done to false for the next loop

        // 2. Bulletproof input for Height
        do {
            System.out.print("Enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                in.nextLine(); // clear the buffer
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid numeric amount for the height!");
            }
        } while (!done);

        // Calculations
        double area = width * height;
        double perimeter = 2 * (width + height);

        // Pythagorean theorem for the diagonal: a^2 + b^2 = c^2
        double diagonal = Math.sqrt((width * width) + (height * height));

        // Displaying Results
        System.out.println("\n--- Rectangle Information ---");
        System.out.printf("Area: %.2f\n", area);
        System.out.printf("Perimeter: %.2f\n", perimeter);
        System.out.printf("Diagonal: %.2f\n", diagonal);
    }
}