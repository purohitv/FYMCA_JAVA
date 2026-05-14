package normal;

public class CommandLineDemo {

    public static void main(String[] args) {
        // 1. Validate the number of arguments
        if (args.length != 2) {
            System.out.println("Error: Please provide exactly 2 integer arguments.");
            System.out.println("Usage: java CommandLineDemo <number1> <number2>");
            return; // Exit the program early
        }

        try {
            // 2. Parse the string arguments into integers
            int num1 = Integer.parseInt(args[0]);
            int num2 = Integer.parseInt(args[1]);

            System.out.println("--- Processing Results ---");
            System.out.println("Input Numbers: " + num1 + " and " + num2);
            
            // 3. Calculate the Sum
            int sum = num1 + num2;
            System.out.println("Sum: " + sum);

            // 4. Find the Largest Number
            if (num1 > num2) {
                System.out.println("Largest: " + num1);
            } else if (num2 > num1) {
                System.out.println("Largest: " + num2);
            } else {
                System.out.println("Largest: Both numbers are equal.");
            }

            // 5. Determine Odd or Even
            checkOddEven(num1, "First number");
            checkOddEven(num2, "Second number");

        } catch (NumberFormatException e) {
            // Handle cases where the user inputs text instead of numbers
            System.out.println("Error: Both arguments must be valid integers.");
        }
    }

    // Helper method to keep the main code clean
    private static void checkOddEven(int num, String label) {
        if (num % 2 == 0) {
            System.out.println(label + " (" + num + ") is Even.");
        } else {
            System.out.println(label + " (" + num + ") is Odd.");
        }
    }
}