package p1;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Ques2 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Manshirath@17";

        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Create Students table
            String createTable =
                    "CREATE TABLE IF NOT EXISTS Students (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "age INT, " +
                    "course VARCHAR(50))";

            stmt.executeUpdate(createTable);
            System.out.println("Students table created");

            // 5. Insert records
            stmt.executeUpdate(
                    "INSERT INTO Students VALUES (1, 'Rahul', 20, 'Computer Science')");
            stmt.executeUpdate(
                    "INSERT INTO Students VALUES (2, 'Sneha', 21, 'IT')");
            stmt.executeUpdate(
                    "INSERT INTO Students VALUES (3, 'Amit', 19, 'Mechanical')");

            System.out.println("Records inserted successfully");

            // 6. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
