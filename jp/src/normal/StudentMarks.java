package normal;

import java.util.Scanner;

// 1. Create a user-defined exception class
class MarksOutOfBoundsException extends Exception {
    private static final long serialVersionUID = 1L;

	public MarksOutOfBoundsException(String message) {
        super(message);
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // 2. Accept Roll Number and Marks from the user
            System.out.print("Enter Student Roll Number: ");
            int rollNo = scanner.nextInt();

            System.out.print("Enter Student Marks: ");
            int marks = scanner.nextInt();

            // 3. Check if marks are out of bounds (greater than 100 or less than 0)
            if (marks > 100 || marks < 0) {
                // Throw the custom exception
                throw new MarksOutOfBoundsException("Marks Out of Bound! Please enter a value between 0 and 100.");
            }

            // If no exception is thrown, display the accepted details
            System.out.println("\n--- Student Record Accepted ---");
            System.out.println("Roll Number: " + rollNo);
            System.out.println("Marks: " + marks);

        } catch (MarksOutOfBoundsException e) {
            // 4. Catch and handle the user-defined exception
            System.out.println("\nError: " + e.getMessage());
            
        } catch (Exception e) {
            // Handle general input errors (e.g., typing letters instead of numbers)
            System.out.println("\nError: Invalid input. Please enter valid integer values.");
        } finally {
            // Close the scanner to prevent memory leaks
            scanner.close();
        }
    }
}