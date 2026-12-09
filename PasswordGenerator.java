import java.util.Random;

public class PasswordGenerator {

    private int length;
    private boolean useNumbers;
    private boolean useSpecialChars;

    
    public PasswordGenerator(int length, boolean useNumbers,
                             boolean useSpecialChars) {
        this.length = length;
        this.useNumbers = useNumbers;
        this.useSpecialChars = useSpecialChars;
    }

    
    public String generatePassword() {

        String chars =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

        
        if (useNumbers) {
            chars += "0123456789";
        }

        
        if (useSpecialChars) {
            chars += "!@#$%^&*";
        }

        Random random = new Random();
        String password = "";

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            password += chars.charAt(index);
        }

        return password;
    }
}
