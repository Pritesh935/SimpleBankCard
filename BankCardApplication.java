import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class BankCardApplication extends JFrame implements ActionListener {

    JLabel title, nameLabel, accLabel, cardTypeLabel,
            mobileLabel, pinLabel, amountLabel;

    JTextField nameField, accField, mobileField, amountField;

    JComboBox<String> cardTypeBox;

    JPasswordField pinField;

    JButton submitButton, resetButton,
            withdrawButton, balanceButton,
            displayButton, deleteButton;

    JTable table;
    DefaultTableModel model;

    double balance = 50000;

    // Save PIN
    String savedPin = "1234";

    BankCardApplication() {

        // Frame
        setTitle("Bank Card Application Form");
        setSize(1050, 700);
        setLocation(200, 50);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Title
        title = new JLabel("BANK CARD APPLICATION");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(320, 20, 400, 30);
        add(title);

        // Name
        nameLabel = new JLabel("Customer Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setBounds(50, 90, 150, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(220, 90, 220, 25);
        add(nameField);

        // Account Number
        accLabel = new JLabel("Account Number:");
        accLabel.setFont(new Font("Arial", Font.BOLD, 16));
        accLabel.setBounds(50, 140, 150, 25);
        add(accLabel);

        accField = new JTextField();
        accField.setBounds(220, 140, 220, 25);
        add(accField);

        // Card Type
        cardTypeLabel = new JLabel("Card Type:");
        cardTypeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        cardTypeLabel.setBounds(50, 190, 150, 25);
        add(cardTypeLabel);

        String cards[] = {
                "Debit Card",
                "Credit Card",
                "ATM Card"
        };

        cardTypeBox = new JComboBox<>(cards);
        cardTypeBox.setBounds(220, 190, 220, 25);
        add(cardTypeBox);

        // Mobile Number
        mobileLabel = new JLabel("Mobile Number:");
        mobileLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mobileLabel.setBounds(50, 240, 150, 25);
        add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setBounds(220, 240, 220, 25);
        add(mobileField);

        // PIN
        pinLabel = new JLabel("Set PIN:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pinLabel.setBounds(50, 290, 150, 25);
        add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(220, 290, 220, 25);
        add(pinField);

        // Withdraw Amount
        amountLabel = new JLabel("Withdraw Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 16));
        amountLabel.setBounds(50, 340, 170, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(220, 340, 220, 25);
        add(amountField);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setBounds(20, 420, 120, 35);
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        submitButton.addActionListener(this);
        add(submitButton);

        // Withdraw Button
        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(160, 420, 120, 35);
        withdrawButton.setBackground(Color.BLUE);
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.addActionListener(this);
        add(withdrawButton);

        // Balance Button
        balanceButton = new JButton("Check Balance");
        balanceButton.setBounds(300, 420, 150, 35);
        balanceButton.setBackground(Color.GREEN);
        balanceButton.setForeground(Color.BLACK);
        balanceButton.addActionListener(this);
        add(balanceButton);

        // Display Table Button
        displayButton = new JButton("Display Table");
        displayButton.setBounds(480, 420, 150, 35);
        displayButton.setBackground(Color.ORANGE);
        displayButton.setForeground(Color.BLACK);
        displayButton.addActionListener(this);
        add(displayButton);

        // Delete Button
        deleteButton = new JButton("Delete");
        deleteButton.setBounds(660, 420, 120, 35);
        deleteButton.setBackground(Color.RED);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.addActionListener(this);
        add(deleteButton);

        // Reset Button
        resetButton = new JButton("Reset");
        resetButton.setBounds(810, 420, 120, 35);
        resetButton.setBackground(Color.GRAY);
        resetButton.setForeground(Color.WHITE);
        resetButton.addActionListener(this);
        add(resetButton);

        // Table Columns
        String columns[] = {
                "Customer Name",
                "Account No",
                "Card Type",
                "Mobile",
                "Withdraw Amount",
                "Balance"
        };

        // Table Model
        model = new DefaultTableModel(columns, 0);

        // Table
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 500, 920, 120);
        add(sp);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {

        // Submit Button
        if (ae.getSource() == submitButton) {

            String name = nameField.getText();
            String accNo = accField.getText();
            String cardType = (String) cardTypeBox.getSelectedItem();
            String mobile = mobileField.getText();

            // Save PIN
            savedPin = new String(pinField.getPassword());

            JOptionPane.showMessageDialog(null,
                    "Application Submitted Successfully!\n\n"
                            + "Customer Name: " + name + "\n"
                            + "Account No: " + accNo + "\n"
                            + "Card Type: " + cardType + "\n"
                            + "Mobile: " + mobile + "\n"
                            + "Current Balance: ₹" + balance);
        }

        // Withdraw Button
        else if (ae.getSource() == withdrawButton) {

            // Ask PIN
            String enteredPin = JOptionPane.showInputDialog(
                    null,
                    "Enter PIN:"
            );

            // Check PIN
            if (enteredPin != null &&
                    enteredPin.equals(savedPin)) {

                try {

                    double withdrawAmount =
                            Double.parseDouble(
                                    amountField.getText());

                    if (withdrawAmount <= balance) {

                        balance = balance - withdrawAmount;

                        JOptionPane.showMessageDialog(null,
                                "Withdraw Successful!\n\n"
                                        + "Withdraw Amount: ₹"
                                        + withdrawAmount + "\n"
                                        + "Remaining Balance: ₹"
                                        + balance);

                        // Display Withdraw Data In Table
                        String name = nameField.getText();
                        String accNo = accField.getText();
                        String cardType =
                                (String) cardTypeBox.getSelectedItem();
                        String mobile = mobileField.getText();

                        model.addRow(new Object[]{
                                name,
                                accNo,
                                cardType,
                                mobile,
                                withdrawAmount,
                                balance
                        });

                    } else {

                        JOptionPane.showMessageDialog(null,
                                "Insufficient Balance!");
                    }

                } catch (Exception e) {

                    JOptionPane.showMessageDialog(null,
                            "Enter Valid Amount!");
                }

            } else {

                JOptionPane.showMessageDialog(null,
                        "Incorrect PIN!");
            }
        }

        // Check Balance Button
        else if (ae.getSource() == balanceButton) {

            String enteredPin = JOptionPane.showInputDialog(
                    null,
                    "Enter PIN to Check Balance:"
            );

            if (enteredPin != null &&
                    enteredPin.equals(savedPin)) {

                JOptionPane.showMessageDialog(null,
                        "Current Balance: ₹" + balance);

            } else {

                JOptionPane.showMessageDialog(null,
                        "Incorrect PIN!");
            }
        }

        // Display Table Button
        else if (ae.getSource() == displayButton) {

            String name = nameField.getText();
            String accNo = accField.getText();
            String cardType = (String) cardTypeBox.getSelectedItem();
            String mobile = mobileField.getText();

            model.addRow(new Object[]{
                    name,
                    accNo,
                    cardType,
                    mobile,
                    "0",
                    balance
            });

            JOptionPane.showMessageDialog(null,
                    "Data Added To Table!");
        }

        // Delete Button
        else if (ae.getSource() == deleteButton) {

            int selectedRow = table.getSelectedRow();

            if (selectedRow != -1) {

                model.removeRow(selectedRow);

                JOptionPane.showMessageDialog(null,
                        "Selected Row Deleted!");

            } else {

                JOptionPane.showMessageDialog(null,
                        "Please Select Row To Delete!");
            }
        }

        // Reset Button
        else if (ae.getSource() == resetButton) {

            nameField.setText("");
            accField.setText("");
            mobileField.setText("");
            pinField.setText("");
            amountField.setText("");

            cardTypeBox.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {

        new BankCardApplication();
    }
}