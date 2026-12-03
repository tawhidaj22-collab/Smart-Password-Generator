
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
}
