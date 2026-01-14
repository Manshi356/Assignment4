package p1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Ques4 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Manshirath@17";

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database");

            // Create Statement
            Statement stmt = con.createStatement();

            // Delete query
            String deleteQuery =
                    "DELETE FROM Students " +
                    "WHERE yop = 2022 " +
                    "AND course = 'Computer Science'";

            int rows = stmt.executeUpdate(deleteQuery);

            System.out.println(rows + " record(s) deleted successfully");

            // Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
