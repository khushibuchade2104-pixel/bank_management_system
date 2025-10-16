package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositBtn, backBtn;
    String pinNumber;

    public Deposit(String pinNumber) {
        this.pinNumber = pinNumber;

        setTitle("Deposit Money");
        setLayout(null);

        JLabel heading = new JLabel("Enter amount you want to deposit:");
        heading.setFont(new Font("Raleway", Font.BOLD, 18));
        heading.setBounds(120, 100, 400, 30);
        add(heading);

        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.PLAIN, 18));
        amountField.setBounds(150, 150, 200, 30);
        add(amountField);

        depositBtn = new JButton("DEPOSIT");
        depositBtn.setBounds(150, 220, 100, 30);
        depositBtn.addActionListener(this);
        add(depositBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(260, 220, 100, 30);
        backBtn.addActionListener(this);
        add(backBtn);

        getContentPane().setBackground(Color.WHITE);
        setSize(600, 400);
        setLocation(400, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == depositBtn) {
            String amount = amountField.getText().trim();

            // 🟡 Check for empty field
            if (amount.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter an amount to deposit");
                return;
            }

            try {
                // 🟢 Connect to database
                Conn c = new Conn();

                // 🟢 Insert deposit record into bank table
                String query = "INSERT INTO bank(pin, date, type, amount) VALUES('" + pinNumber + "', NOW(), 'Deposit', '" + amount + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Deposited Successfully");

                setVisible(false);
                new Transactionpage(pinNumber).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transactionpage(pinNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposit(""); // For testing only
    }
}
