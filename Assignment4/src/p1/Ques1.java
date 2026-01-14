package p1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ques1 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/teachers";
        String user = "root";
        String password = "Manshirath@17";   

        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, "root", "Manshirath@17");

            if (con != null) {
                System.out.println("Connection Successful");
                con.close(); // close connection
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found");
        } catch (SQLException e) { 
            System.out.println("Unable to connect");
        }
    }
}
