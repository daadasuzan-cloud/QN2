package concavemirror;

import java.util.Scanner;

public class ConcaveMirror {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Input distances
        System.out.print("Enter the image distance (v) in cm: ");
        double v = input.nextDouble();

        System.out.print("Enter the object distance (u) in cm (negative for concave mirror): ");
        double u = input.nextDouble();

        // Step 2: Calculate focal length using mirror formula
        double f = 1 / ((1 / v) + (1 / u));

        // Step 3: Display the result
        System.out.printf("Focal Length (f) = %.2f cm%n", f);

        // Step 4: Check if focal length is acceptable (21.0 ≤ f ≤ 25.0)
        if (f >= 21.0 && f <= 25.0) {
            System.out.println("Mirror is acceptable.");
        } else {
            System.out.println("Mirror is not acceptable.");
        }

        input.close();
    }
}