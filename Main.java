
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== Smart Password Generator =====");

        System.out.print("Enter password length: ");
        int length = input.nextInt();

        System.out.print("Include numbers? (true/false): ");
        boolean useNumbers = input.nextBoolean();

        System.out.print("Include special characters? (true/false): ");
        boolean useSpecialChars = input.nextBoolean();

        // Create Password Generator
        PasswordGenerator generator =
                new PasswordGenerator(length, useNumbers, useSpecialChars);

        // Generate Password
        String password = generator.generatePassword();

        System.out.println("\nGenerated Password: " + password);
        System.out.println("Password Length: " + password.length());

        // Check Password Strength
        String strength = PasswordStrengthChecker.checkStrength(password);

        System.out.println("Password Strength: " + strength);

        // Testing
        if (password.length() == length) {
            System.out.println("Test Result: PASS");
        } else {
            System.out.println("Test Result: FAIL");
        }

        input.close();
    }
}
