import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class PasswordStrengthChecker extends JFrame {

    private JPasswordField passwordField;
    private JLabel resultLabel;
    private JProgressBar strengthBar;
    private JCheckBox showPassword;

    public PasswordStrengthChecker() {
        setTitle("Advanced Password Strength Checker");
        setSize(450, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        passwordField = new JPasswordField(20);
        resultLabel = new JLabel("Strength: ");
        strengthBar = new JProgressBar(0, 100);
        strengthBar.setPreferredSize(new Dimension(300, 20));

        JButton generateBtn = new JButton("Generate Strong Password");
        showPassword = new JCheckBox("Show Password");

        add(new JLabel("Enter Password:"));
        add(passwordField);
        add(showPassword);
        add(strengthBar);
        add(resultLabel);
        add(generateBtn);

        // 🔹 Real-time strength check
        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { checkPassword(); }
            public void removeUpdate(DocumentEvent e) { checkPassword(); }
            public void changedUpdate(DocumentEvent e) { checkPassword(); }
        });

        // 🔹 Show / Hide Password
        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        });

        // 🔹 Generate Password
        generateBtn.addActionListener(e -> {
            String generated = generatePassword();
            passwordField.setText(generated);
            checkPassword();
        });
    }

    // 🔐 Strength logic
    private void checkPassword() {
        String password = new String(passwordField.getPassword());

        boolean hasUpper = false, hasLower = false;
        boolean hasDigit = false, hasSpecial = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else hasSpecial = true;
        }

        int score = 0;
        if (password.length() >= 8) score += 20;
        if (hasUpper) score += 20;
        if (hasLower) score += 20;
        if (hasDigit) score += 20;
        if (hasSpecial) score += 20;

        strengthBar.setValue(score);

        if (score <= 40) {
            resultLabel.setText("Strength: Weak ❌");
            strengthBar.setForeground(Color.RED);
        } else if (score <= 80) {
            resultLabel.setText("Strength: Medium ⚠️");
            strengthBar.setForeground(Color.ORANGE);
        } else {
            resultLabel.setText("Strength: Strong ✅");
            strengthBar.setForeground(Color.GREEN);
        }
    }

    // 🎲 Generate strong password
    private String generatePassword() {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "@#$%&*!";

        String all = upper + lower + digits + special;
        Random rand = new Random();

        StringBuilder password = new StringBuilder();

        // Ensure at least one of each
        password.append(upper.charAt(rand.nextInt(upper.length())));
        password.append(lower.charAt(rand.nextInt(lower.length())));
        password.append(digits.charAt(rand.nextInt(digits.length())));
        password.append(special.charAt(rand.nextInt(special.length())));

        for (int i = 4; i < 10; i++) {
            password.append(all.charAt(rand.nextInt(all.length())));
        }

        return password.toString();
    }

    public static void main(String[] args) {
        new PasswordStrengthChecker().setVisible(true);
    }
}