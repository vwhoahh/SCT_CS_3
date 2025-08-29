import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PasswordStrengthGUI extends JFrame {

    private JPasswordField passwordField;
    private JLabel resultLabel;
    private JProgressBar strengthBar;

    public PasswordStrengthGUI() {
        setTitle("Password Strength Checker");
        setSize(420, 180);   // ✅ fixed neat size
        setResizable(false); // ✅ prevent resizing
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Center the window on screen
        setLocationRelativeTo(null);

        // Panel for input
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel label = new JLabel("Enter Password: ");
        passwordField = new JPasswordField(20);
        JButton checkButton = new JButton("Check");

        inputPanel.add(label);
        inputPanel.add(passwordField);
        inputPanel.add(checkButton);

        // Strength result
        resultLabel = new JLabel(" ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 12));

        // Progress bar
        strengthBar = new JProgressBar(0, 5);
        strengthBar.setStringPainted(true);
        strengthBar.setPreferredSize(new Dimension(380, 25)); // ✅ fixed bar width

        // Add components
        add(inputPanel, BorderLayout.NORTH);
        add(strengthBar, BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);

        // Action listener
        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String password = new String(passwordField.getPassword());
                int strength = calculateStrength(password);

                strengthBar.setValue(strength);

                if (strength <= 2) {
                    resultLabel.setText("Weak ❌ - Add more length, mix cases, digits & symbols");
                    resultLabel.setForeground(Color.RED);
                    strengthBar.setForeground(Color.RED);
                } else if (strength <= 4) {
                    resultLabel.setText("Medium ⚠️ - Add variety for stronger password");
                    resultLabel.setForeground(Color.ORANGE);
                    strengthBar.setForeground(Color.ORANGE);
                } else {
                    resultLabel.setText("Strong ✅ - Good job!");
                    resultLabel.setForeground(Color.GREEN);
                    strengthBar.setForeground(Color.GREEN);
                }
            }
        });

        setVisible(true);
    }

    // Method to check password strength
    public int calculateStrength(String password) {
        int score = 0;

        if (password.length() >= 8) score++;  
        if (password.matches(".*[A-Z].*")) score++; 
        if (password.matches(".*[a-z].*")) score++; 
        if (password.matches(".*[0-9].*")) score++; 
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) score++; 

        return score;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PasswordStrengthGUI());
    }
}
