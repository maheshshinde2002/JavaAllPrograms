package JDBC;
import java.sql.*;
import java.io.*;
public class jdbcDemo {
    public static void main(String[] args) {
        try {
            //load the driver :
            Class.forName("com.mysql.cj.jdbc.Driver");

            //creating the connection
            String url="jdbc:mysql://localhost:3306/demo2";
           // Connection con=DriverManager.getConnection();
            String username="root";
            String password ="admin123";
            Connection con=DriverManager.getConnection(url,username,password);

            if(con.isClosed()){

                System.out.println("Connection is closed: ");
            }
            else {
                System.out.println("connection is created..");
            }

            // Create table (safe)
            String q = "create table if not exists table1(" +
                    "Id int(20) primary key auto_increment, " +
                    "Name varchar(200) not null, " +
                    "City varchar(400))";


            //create statement
            Statement stmt =con.createStatement();
            stmt.executeUpdate(q);
            System.out.println("table created in database ..");
           // con.close();

            //Create a query
            String q1="insert into table1(Name,City)values(?,?)";

            //get the PreparedStatement object
            PreparedStatement pstmt = con.prepareStatement(q1);


            BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Enter name : ");
            String name=br.readLine();
            System.out.println("Enter city : ");
            String city= br.readLine();

            //set the value to the query
            pstmt.setString(1,name);
            pstmt.setString(2,city);

            pstmt.executeUpdate();

            System.out.println("inserted ...");
            con.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}
