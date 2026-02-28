package JDBC;
import java.sql.*;
import java.io.*;
public class ImageSave {
    public static void main(String[] args) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo2", "root", "admin123");

            String q="insert into images(pic) values(?)";
            PreparedStatement pstmt =con.prepareStatement(q);

            //pstmt .setString(1,"value");
            FileInputStream fs=new FileInputStream("C:\\Users\\mahes\\OneDrive\\Desktop\\mahesh.jpg");
            pstmt.setBinaryStream(1,fs,fs.available());
            pstmt.executeUpdate();
            System.out.println("Done...");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
