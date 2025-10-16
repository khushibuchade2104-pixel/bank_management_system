package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JButton back;
    String pinNumber;

    public BalanceEnquiry(String pinNumber) {
        this.pinNumber = pinNumber;

        setLayout(null);
        setTitle("Balance Enquiry");

        JLabel text = new JLabel("Your Current Balance:");
        text.setFont(new Font("Osward", Font.BOLD, 22));
        text.setBounds(120, 100, 300, 40);
        add(text);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        balanceLabel.setBounds(180, 160, 300, 40);
        add(balanceLabel);

        int balance = 0;

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinNumber + "'");
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        balanceLabel.setText("₹ " + balance);

        back = new JButton("BACK");
        back.setBounds(200, 250, 150, 30);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        setSize(550, 400);
        setLocation(450, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactionpage(pinNumber).setVisible(true);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
