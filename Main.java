import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Use numbers? (true/false): ");
        boolean numbers = sc.nextBoolean();

        System.out.print("Use special characters? (true/false): ");
        boolean special = sc.nextBoolean();

        PasswordGenerator pg = new PasswordGenerator(length, numbers, special);

        String password = pg.generatePassword();

        System.out.println("\nGenerated Password: " + password);
        System.out.println("Strength: " +
                PasswordStrengthChecker.checkStrength(password));

        sc.close();
    }
}
