package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactionpage extends JFrame implements ActionListener {

    JButton deposit, withdraw, balance, ministatement, exit;
    String pinNumber;

    // Constructor used when pinNumber is passed (from login)
    public Transactionpage(String pinNumber) {
        this.pinNumber = pinNumber;
        setupUI();
    }

    // Default constructor (used when no pinNumber is passed)
    public Transactionpage() {
        this.pinNumber = "";
        setupUI();
    }

    // Common UI design setup
    private void setupUI() {
        setTitle("ATM Transactions");
        setLayout(null);

        JLabel text = new JLabel("Select Your Transaction");
        text.setFont(new Font("Osward", Font.BOLD, 28));
        text.setBounds(150, 80, 400, 40);
        add(text);

        deposit = new JButton("DEPOSIT");
        deposit.setBounds(250, 150, 150, 30);
        deposit.addActionListener(this);
        add(deposit);

        withdraw = new JButton("WITHDRAW");
        withdraw.setBounds(250, 200, 150, 30);
        withdraw.addActionListener(this);
        add(withdraw);

        balance = new JButton("BALANCE");
        balance.setBounds(250, 250, 150, 30);
        balance.addActionListener(this);
        add(balance);

        ministatement = new JButton("MINI STATEMENT");
        ministatement.setBounds(250, 300, 150, 30);
        ministatement.addActionListener(this);
        add(ministatement);

        exit = new JButton("EXIT");
        exit.setBounds(250, 350, 150, 30);
        exit.addActionListener(this);
        add(exit);

        getContentPane().setBackground(Color.WHITE);
        setSize(700, 500);
        setLocation(400, 200);
        setVisible(true);
    }

    // Actions for each button
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            System.exit(0);
        } else if (ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(pinNumber).setVisible(true);
        } else if (ae.getSource() == withdraw) {
            setVisible(false);
            new Withdraw(pinNumber).setVisible(true);
        } else if (ae.getSource() == balance) {
            setVisible(false);
            new BalanceEnquiry(pinNumber).setVisible(true);
        } else if (ae.getSource() == ministatement) {
            setVisible(false);
            new MiniStatement(pinNumber).setVisible(true);
        }
    }

    // Main method to test this page alone
    public static void main(String[] args) {
        new Transactionpage("1234"); // test with pin number
    }
}
