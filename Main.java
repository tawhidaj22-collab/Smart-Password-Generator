
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Smart Password Generator");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Smart Password Generator");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(JLabel.CENTER);

        JLabel lengthLabel = new JLabel("Enter Password Length:");
        JTextField lengthField = new JTextField();

        JCheckBox numbers = new JCheckBox("Include Numbers");
        JCheckBox special = new JCheckBox("Include Special Characters");

        JButton generateButton = new JButton("Generate Password");

        JLabel resultLabel = new JLabel("Generated Password:");
        JTextField resultField = new JTextField();
        resultField.setEditable(false);

        JLabel strengthLabel = new JLabel("Password Strength: ");
        JLabel statusLabel = new JLabel("Status: Waiting");

        generateButton.addActionListener(e -> {

            try {
                int length = Integer.parseInt(lengthField.getText());

                if (length < 1) {
                    JOptionPane.showMessageDialog(frame,
                            "Length must be greater than 0!");
                    return;
                }

                boolean useNumbers = numbers.isSelected();
                boolean useSpecialChars = special.isSelected();

                PasswordGenerator pg = new PasswordGenerator(
                        length, useNumbers, useSpecialChars);

                String password = pg.generatePassword();

                resultField.setText(password);

                int score = 0;

                if (password.length() >= 8)
                    score++;

                if (password.matches(".*[A-Z].*"))
                    score++;

                if (password.matches(".*[a-z].*"))
                    score++;

                if (password.matches(".*[0-9].*"))
                    score++;

                if (password.matches(".*[^a-zA-Z0-9].*"))
                    score++;

                if (score >= 4) {
                    strengthLabel.setText("Password Strength: Strong");
                    statusLabel.setText("Status: PASS");
                } else {
                    strengthLabel.setText("Password Strength: Weak");
                    statusLabel.setText("Status: FAIL");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid password length!");
            }
        });

        panel.add(title);
        panel.add(lengthLabel);
        panel.add(lengthField);
        panel.add(numbers);
        panel.add(special);
        panel.add(generateButton);
        panel.add(resultLabel);
        panel.add(resultField);
        panel.add(strengthLabel);
        panel.add(statusLabel);

        frame.add(panel);
        frame.setVisible(true);
    }
}
