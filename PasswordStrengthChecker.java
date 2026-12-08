public class PasswordStrengthChecker {

    public static String checkStrength(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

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

        int score = 0;

        if (password.length() >= 8) {
            score++;
        }

        if (password.length() >= 12) {
            score++;
        }

        if (hasUpper && hasLower) {
            score++;
        }

        if (hasNumber) {
            score++;
        }

        if (hasSpecial) {
            score++;
        }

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
