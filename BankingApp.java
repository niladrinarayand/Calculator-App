import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            JOptionPane.showMessageDialog(null, "Deposited ₹" + amount + " successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            JOptionPane.showMessageDialog(null, "Withdrawn ₹" + amount + " successfully!");
        } else if (amount > balance) {
            JOptionPane.showMessageDialog(null, "Insufficient balance!");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid withdrawal amount!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

public class BankingApp extends JFrame implements ActionListener {
    private BankAccount account;
    private JTextField amountField;
    private JLabel balanceLabel;
    private JButton depositButton, withdrawButton, checkButton;

    public BankingApp() {
        // Initial setup
        setTitle("Simple Banking System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        // Input account details
        String name = JOptionPane.showInputDialog(this, "Enter Account Holder Name:");
        double initialBalance = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Initial Deposit Amount:"));

        account = new BankAccount(name, initialBalance);

        JLabel nameLabel = new JLabel("Account Holder: " + account.getAccountHolder());
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        amountField = new JTextField();
        amountField.setHorizontalAlignment(SwingConstants.CENTER);
        balanceLabel = new JLabel("Current Balance: ₹" + account.getBalance(), SwingConstants.CENTER);

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        checkButton = new JButton("Check Balance");

        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        checkButton.addActionListener(this);

        add(nameLabel);
        add(new JLabel("Enter Amount:", SwingConstants.CENTER));
        add(amountField);
        add(depositButton);
        add(withdrawButton);
        add(checkButton);
        add(balanceLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double amount = 0;
            if (!amountField.getText().isEmpty()) {
                amount = Double.parseDouble(amountField.getText());
            }

            if (e.getSource() == depositButton) {
                account.deposit(amount);
            } else if (e.getSource() == withdrawButton) {
                account.withdraw(amount);
            } else if (e.getSource() == checkButton) {
                JOptionPane.showMessageDialog(this, "Your balance is ₹" + account.getBalance());
            }

            balanceLabel.setText("Current Balance: ₹" + account.getBalance());
            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankingApp::new);
    }
}
