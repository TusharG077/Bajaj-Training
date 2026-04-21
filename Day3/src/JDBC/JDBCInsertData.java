package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBCInsertData {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee",
                    "root","tushar30602");

            String query = "INSERT INTO employee(id,name, salary) VALUES (?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,1);
            ps.setString(2,"Tushar");
            ps.setDouble(3,80000);


            int rows = ps.executeUpdate();
            System.out.println(rows +" records Inserted...");

            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
