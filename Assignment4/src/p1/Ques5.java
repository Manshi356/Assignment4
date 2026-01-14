package p1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Ques5 {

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

            // Select query
            String selectQuery =
                    "SELECT * FROM Students " +
                    "WHERE semester = 7 AND course = 'EC'";

            ResultSet rs = stmt.executeQuery(selectQuery);

            System.out.println("ID  Name   Age  Course  Semester");
            System.out.println("--------------------------------");

            // Display records
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "   " +
                        rs.getString("name") + "   " +
                        rs.getInt("age") + "   " +
                        rs.getString("course") + "   " +
                        rs.getInt("semester")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

