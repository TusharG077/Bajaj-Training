package DAO;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;
import java.sql.Connection;

public class CustDAO {
    public void addCustomer() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Mobile: ");
            String mobile = sc.nextLine();

            String query = "INSERT INTO customer(custname, custAddress, custMobile) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, mobile);

            ps.executeUpdate();
            System.out.println("Customer Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayCustomers() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM customer");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("custid") + " " +
                                rs.getString("custname") + " " +
                                rs.getString("custAddress") + " " +
                                rs.getString("custMobile")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void findCustomer(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM customer WHERE custid=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Found: " + rs.getString("custname"));
            } else {
                System.out.println("Customer not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
