import java.util.Scanner; // Import the Scanner class

public class UserInput {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your favorite programming language: ");
        // Read user input as a String
        String language = scanner.nextLine();
        
        System.out.println("Awesome! You love " + language + ".");
        
        // Always close your scanner to prevent resource leaks
        scanner.close();
    }
}
