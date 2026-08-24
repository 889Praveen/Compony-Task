package Jdbc_Task;
import java.sql.*;

class task
{
    public static void main(String[] args) {
        
     
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully.");
          
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/yourDatabase","yourUsername","yourPassword");
            System.out.println("Connection established successfully.");

            if(con.isClosed())
            {
                System.out.println("Connection is closed.");
            }
            else
            {
                System.out.println("Connection is open.");
            }

        } catch (Exception e) {
            System.out.println("Error :" + e.getMessage());
        }

    }
}