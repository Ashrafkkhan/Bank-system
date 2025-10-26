import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankSystem extends JFrame implements ActionListener {
    private JLabel balanceLabel, amountLabel, messageLabel;
    private JTextField amountField;
    private JButton depositButton, withdrawButton, exitButton;
    private double balance = 0.0;

    public BankSystem() {
        setTitle("Bank Deposit & Withdraw System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Layout setup
        setLayout(new GridLayout(6, 1, 10, 10));
        Font font = new Font("Arial", Font.BOLD, 16);

        balanceLabel = new JLabel("Current Balance: ₹" + balance, JLabel.CENTER);
        balanceLabel.setFont(font);

        amountLabel = new JLabel("Enter Amount:", JLabel.CENTER);
        amountLabel.setFont(font);

        amountField = new JTextField();
        amountField.setHorizontalAlignment(JTextField.CENTER);
        amountField.setFont(font);

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        exitButton = new JButton("Exit");

        depositButton.setFont(font);
        withdrawButton.setFont(font);
        exitButton.setFont(font);

        messageLabel = new JLabel("", JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        // Button actions
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        exitButton.addActionListener(e -> System.exit(0));

        // Add components to window
        add(balanceLabel);
        add(amountLabel);
        add(amountField);
        add(depositButton);
        add(withdrawButton);
        add(exitButton);
        add(messageLabel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String text = amountField.getText().trim();
        if (text.isEmpty()) {
            showMessage("⚠ Please enter an amount!", Color.RED);
            return;
        }

        try {
            double amount = Double.parseDouble(text);
            if (amount <= 0) {
                showMessage("⚠ Amount must be greater than 0!", Color.RED);
                return;
            }

            if (e.getSource() == depositButton) {
                balance += amount;
                showMessage("✅ Deposited ₹" + amount, new Color(0, 128, 0));
            } else if (e.getSource() == withdrawButton) {
                if (amount > balance) {
                    showMessage("❌ Insufficient balance!", Color.RED);
                    return;
                }
                balance -= amount;
                showMessage("💸 Withdrawn ₹" + amount, new Color(0, 0, 128));
            }

            balanceLabel.setText("Current Balance: ₹" + balance);
            amountField.setText("");

        } catch (NumberFormatException ex) {
            showMessage("⚠ Invalid number!", Color.RED);
        }
    }

    private void showMessage(String msg, Color color) {
        messageLabel.setText(msg);
        messageLabel.setForeground(color);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BankSystem().setVisible(true);
        });
    }
}
