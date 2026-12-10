import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class PasswordGeneratorGUI extends JFrame {

    private JTextField lengthField;
    private JTextField passwordField;
    private JCheckBox numbersBox;
    private JCheckBox specialBox;
    private JLabel strengthLabel;
    private JLabel resultLabel;

    public PasswordGeneratorGUI() {

        setTitle("Smart Password Generator");
        setSize(500, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel("Smart Password Generator");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(new Color(30, 60, 120));
        title.setBounds(75, 25, 360, 35);
        panel.add(title);

        JLabel lengthLabel = new JLabel("Password Length:");
        lengthLabel.setBounds(50, 100, 150, 30);
        panel.add(lengthLabel);

        lengthField = new JTextField("12");
        lengthField.setBounds(210, 100, 220, 30);
        panel.add(lengthField);

        numbersBox = new JCheckBox("Include Numbers", true);
        numbersBox.setBounds(50, 155, 180, 30);
        numbersBox.setBackground(panel.getBackground());
        panel.add(numbersBox);

        specialBox = new JCheckBox("Include Special Characters", true);
        specialBox.setBounds(50, 195, 250, 30);
        specialBox.setBackground(panel.getBackground());
        panel.add(specialBox);

        JButton generateButton = new JButton("Generate Password");
        generateButton.setBounds(130, 250, 230, 40);
        generateButton.setBackground(new Color(35, 100, 190));
        generateButton.setForeground(Color.WHITE);
        panel.add(generateButton);

        JLabel passwordLabel = new JLabel("Generated Password:");
        passwordLabel.setBounds(50, 315, 180, 30);
        panel.add(passwordLabel);

        passwordField = new JTextField();
        passwordField.setBounds(210, 315, 220, 30);
        passwordField.setEditable(false);
        panel.add(passwordField);

        strengthLabel = new JLabel("Password Strength: ");
        strengthLabel.setBounds(50, 365, 350, 30);
        strengthLabel.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(strengthLabel);

        resultLabel = new JLabel("Test Result: Not Tested");
        resultLabel.setBounds(50, 400, 300, 30);
        panel.add(resultLabel);

        JButton copyButton = new JButton("Copy Password");
        copyButton.setBounds(50, 445, 170, 30);
        panel.add(copyButton);

        JButton resetButton = new JButton("Reset");
        resetButton.setBounds(270, 445, 160, 30);
        panel.add(resetButton);

        generateButton.addActionListener(e -> generatePassword());
        
        copyButton.addActionListener(e -> {
            String password = passwordField.getText();

            if (!password.isEmpty()) {
                StringSelection selection =
                    new StringSelection(password);

                Toolkit.getDefaultToolkit()
                    .getSystemClipboard()
                    .setContents(selection, null);

                JOptionPane.showMessageDialog(
                    this, "Password Copied Successfully!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    this, "First Generate a Password!"
                );
            }
        });

        resetButton.addActionListener(e -> {
            lengthField.setText("12");
            numbersBox.setSelected(true);
            specialBox.setSelected(true);
            passwordField.setText("");
            strengthLabel.setText("Password Strength: ");
            resultLabel.setText("Test Result: Not Tested");
        });

        add(panel);
        setVisible(true);
    }

    private void generatePassword() {

        try {
            int length = Integer.parseInt(lengthField.getText());

            if (length < 8) {
                JOptionPane.showMessageDialog(
                    this, "Minimum Password Length is 8!"
                );
                return;
            }

            boolean useNumbers = numbersBox.isSelected();
            boolean useSpecial = specialBox.isSelected();

            if (!useNumbers || !useSpecial) {
                JOptionPane.showMessageDialog(
                    this,
                    "Numbers and Special Characters are required!"
                );
                return;
            }

            PasswordGenerator generator =
                new PasswordGenerator(
                    length, useNumbers, useSpecial
                );

            String password = generator.generatePassword();

            passwordField.setText(password);

            String strength =
                PasswordStrengthChecker.checkStrength(password);

            strengthLabel.setText(
                "Password Strength: " + strength
            );

            if (password.length() == length) {
                resultLabel.setText("Test Result: PASS");
            } else {
                resultLabel.setText("Test Result: FAIL");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please Enter a Valid Number!"
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new PasswordGeneratorGUI()
        );
    }
}
