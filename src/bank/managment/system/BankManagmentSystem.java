package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankManagmentSystem extends JFrame implements ActionListener {

    JTextField cardTextField;
    JPasswordField pinTextField;
    JButton login;

    BankManagmentSystem() {
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        JLabel text = new JLabel("WELCOME TO ATM");
        text.setFont(new Font("Osward", Font.BOLD, 28));
        text.setBounds(200, 40, 400, 40);
        add(text);

        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 20));
        cardno.setBounds(120, 150, 150, 30);
        add(cardno);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 230, 30);
        add(cardTextField);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        pin.setBounds(120, 220, 250, 30);
        add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 220, 230, 30);
        add(pinTextField);

        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 150, 30);
        login.addActionListener(this);
        add(login);

        getContentPane().setBackground(Color.WHITE);
        setSize(700, 500);
        setLocation(400, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String cardno = cardTextField.getText();
        String pin = pinTextField.getText();

        if (cardno.equals("12345678") && pin.equals("1234")) {
            JOptionPane.showMessageDialog(null, "Login Successfully!");
            setVisible(false);
            new Transactionpage().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Card Number or PIN");
        }
    }

    public static void main(String[] args) {
        new BankManagmentSystem();
    }
}
