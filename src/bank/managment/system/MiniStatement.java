package bank.managment.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    String pinNumber;

    public MiniStatement(String pinNumber) {
        this.pinNumber = pinNumber;

        setTitle("Mini Statement");
        setLayout(null);

        JLabel title = new JLabel("Your Mini Statement");
        title.setFont(new Font("Osward", Font.BOLD, 22));
        title.setBounds(150, 20, 400, 30);
        add(title);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBounds(50, 70, 400, 300);
        add(area);

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinNumber + "'");

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-20s %-15s %-10s\n", "DATE", "TYPE", "AMOUNT"));
            sb.append("---------------------------------------------------\n");

            while (rs.next()) {
                sb.append(String.format("%-20s %-15s ₹%-10s\n",
                        rs.getString("date"),
                        rs.getString("type"),
                        rs.getString("amount")));
            }

            area.setText(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(500, 450);
        setLocation(450, 200);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("1234"); // sample test
    }
}
