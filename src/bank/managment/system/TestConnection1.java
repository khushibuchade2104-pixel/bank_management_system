package bank.managment.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestConnection1 {

    public static void main(String[] args) {
        Connection c = null;
        Statement s = null;

        try {
            // 1️⃣ Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Connect to your database
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bankmanagementsystem",
                "root",
                "swapnali0611"
            );

            // 3️⃣ Create a statement (optional)
            s = c.createStatement();

            // 4️⃣ Print success message
            System.out.println("✅ MySQL Connection Successful!");

        } catch (Exception e) {
            // If any error happens, print it here
            e.printStackTrace();
        } finally {
            try {
                if (s != null) s.close();
                if (c != null) c.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
