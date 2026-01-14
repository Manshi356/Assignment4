package p1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Ques3 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Manshirath@17";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database");

            Statement stmt = con.createStatement();

            String updateQuery =
                    "UPDATE Students " +
                    "SET percentage = percentage + (percentage * 0.05) " +
                    "WHERE course = 'CSE'";

            int rows = stmt.executeUpdate(updateQuery);
            System.out.println(rows + " record(s) updated");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

