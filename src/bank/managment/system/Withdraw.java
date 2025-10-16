package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Withdraw extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdraw, back;
    String pinNumber;

    public Withdraw(String pinNumber) {
        this.pinNumber = pinNumber;

        setTitle("Withdraw Money");
        setLayout(null);

        JLabel text = new JLabel("Enter amount to withdraw:");
        text.setFont(new Font("System", Font.BOLD, 20));
        text.setBounds(120, 100, 400, 30);
        add(text);

        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.BOLD, 22));
        amountField.setBounds(120, 150, 320, 30);
        add(amountField);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(120, 220, 150, 30);
        withdraw.addActionListener(this);
        add(withdraw);

        back = new JButton("Back");
        back.setBounds(290, 220, 150, 30);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        setSize(600, 400);
        setLocation(400, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            if (ae.getSource() == withdraw) {
                String amount = amountField.getText().trim();

                if (amount.equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter an amount");
                    return;
                }

                double withdrawAmount = Double.parseDouble(amount);

                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinNumber + "'");
                double balance = 0;

                while (rs.next()) {
                    String type = rs.getString("type");
                    double amt = rs.getDouble("amount");

                    if (type.equals("Deposit")) {
                        balance += amt;
                    } else if (type.equals("Withdraw")) {
                        balance -= amt;
                    }
                }

                if (balance < withdrawAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance!");
                    return;
                }

                // ✅ Correct insert query (fixes your SQL error)
                String query = "INSERT INTO bank(pin, date, type, amount) VALUES('" + pinNumber + "', NOW(), 'Withdraw', '" + withdrawAmount + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs " + withdrawAmount + " Withdrawn Successfully");
                setVisible(false);
                new Transactionpage(pinNumber).setVisible(true);

            } else if (ae.getSource() == back) {
                setVisible(false);
                new Transactionpage(pinNumber).setVisible(true);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Withdraw("").setVisible(true);
    }
}
