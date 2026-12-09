
public class PasswordStrengthChecker {

    // Check Password Strength
    public static String checkStrength(String password) {

        // Initialize Character Variables
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        // Check Password Characters
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
            else if (Character.isLowerCase(ch)) {
                hasLower = true;
            }
            else if (Character.isDigit(ch)) {
                hasNumber = true;
            }
            else {
                hasSpecial = true;
            }
        }

        // Initialize Password Score
        int score = 0;

        // Check Password Length
        if (password.length() >= 8) {
            score++;
        }

        if (password.length() >= 12) {
            score++;
        }

        // Check Uppercase and Lowercase
        if (hasUpper && hasLower) {
            score++;
        }

        // Check Numbers
        if (hasNumber) {
            score++;
        }

        // Check Special Characters
        if (hasSpecial) {
            score++;
        }

        // Return Password Strength
        if (score >= 4) {
            return "Strong";
        }
        else if (score >= 2) {
            return "Medium";
        }
        else {
            return "Weak";
        }
    }
}
