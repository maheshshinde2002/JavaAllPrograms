package JDBC;
import java.io.*;
import java.io.BufferedReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class updateTable {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo2", "root", "admin123");

          String q ="update table1  set Name=?, City=? where Id=?";
          BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Enter new name : ");
            String name =br.readLine();

            System.out.println("Enter new city name : ");
            String city=br.readLine();

            System.out.println("Enter the student id : ");
            int id =Integer.parseInt(br.readLine());

            PreparedStatement pstmt = con.prepareStatement(q);

            pstmt.setString(1,name);
            pstmt.setString(2,city);
            pstmt.setInt(3,id);

            pstmt.executeUpdate();

            System.out.println("Doneee...");
            
            con.close();



        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
