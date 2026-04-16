/**
 * HelloApp - UC7 - A simple Java application that greets multiple users by name
 * if provided as command-line arguments using the String.join() method, or defaults
 * to greeting "World" if no names.
 */
public class HelloApp {

    public static void main(String[] args) {
        // Default name if no arguments are provided
        String names = "World";

        // Check if command-line arguments exist
        if (args.length > 0) {
            // Join all arguments with a comma and space
            names = String.join(", ", args);
        }

        // Print the final greeting to the console
        System.out.println("Hello, " + names + "!");
    }
}