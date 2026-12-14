package bank;

import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {

    private JTextField txtNumber = new JTextField();
    private JTextField txtName = new JTextField();
    private JTextField txtAmount = new JTextField();
    private JComboBox<String> comboType = new JComboBox<>(new String[]{"Savings", "Current"});
    private JTextArea output = new JTextArea();

    private Bank bank = new Bank();

    public BankGUI() {
        setTitle("Simple Accountent System");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Input fields
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Account Number:"));
        form.add(txtNumber);
        form.add(new JLabel("Holder Name:"));
        form.add(txtName);
        form.add(new JLabel("Amount:"));
        form.add(txtAmount);
        form.add(new JLabel("Account Type:"));
        form.add(comboType);

        // Buttons
        JButton btnCreate = new JButton("Create");
        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnShow = new JButton("Show All");

        JPanel buttons = new JPanel(new GridLayout(1, 4, 5, 5));
        buttons.add(btnCreate);
        buttons.add(btnDeposit);
        buttons.add(btnWithdraw);
        buttons.add(btnShow);

        // Output area
        output.setEditable(false);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        btnCreate.addActionListener(e -> createAccount());
        btnDeposit.addActionListener(e -> deposit());
        btnWithdraw.addActionListener(e -> withdraw());
        btnShow.addActionListener(e -> showAll());

        setVisible(true);
    }

    private void createAccount() {
        String number = txtNumber.getText().trim();
        String name = txtName.getText().trim();

        if (number.isEmpty() || name.isEmpty()) {
            output.setText("Please enter account number and name.");
            return;
        }

        double amount = getAmount();
        if (amount < 0) {
            return;   // getAmount() already showed the error
        }

        Account acc;
        if (comboType.getSelectedItem().equals("Savings")) {
            acc = new SavingsAccount(number, name, amount);
        } else {
            acc = new CurrentAccount(number, name, amount);
        }

        if (bank.addAccount(acc)) {
            output.setText("Account created:\n" + acc.getDetails());
        } else {
            output.setText("Account number already exists!");
        }
    }

    private void deposit() {
        Account acc = bank.findAccount(txtNumber.getText().trim());
        if (acc == null) {
            output.setText("Account not found!");
            return;
        }
        double amount = getAmount();
        if (amount <= 0) {
            output.setText("Enter an amount greater than 0.");
            return;
        }
        acc.deposit(amount);
        output.setText("Deposit successful.\n" + acc.getDetails());
    }

    private void withdraw() {
        Account acc = bank.findAccount(txtNumber.getText().trim());
        if (acc == null) {
            output.setText("Account not found!");
            return;
        }
        double amount = getAmount();
        if (amount <= 0) {
            output.setText("Enter an amount greater than 0.");
            return;
        }
        // POLYMORPHISM: Java runs the Savings or Current version automatically
        if (acc.withdraw(amount)) {
            output.setText("Withdraw successful.\n" + acc.getDetails());
        } else {
            output.setText("Withdraw failed! " + acc.getType()
                    + " account rule not satisfied.\n" + acc.getDetails());
        }
    }

    private void showAll() {
        if (bank.getAllAccounts().isEmpty()) {
            output.setText("No accounts yet.");
            return;
        }
        String text = "";
        for (Account a : bank.getAllAccounts()) {
            text = text + a.getDetails() + "\n";
        }
        output.setText(text);
    }

    // Reads the amount field. Returns -1 if it is not a valid number.
    private double getAmount() {
        String text = txtAmount.getText().trim();
        if (text.isEmpty()) {
            return 0;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            output.setText("Please enter a valid number for amount.");
            return -1;
        }
    }
}
