import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchSalaryFromDb {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String password = "tushar30602";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            String query = "SELECT name,salary FROM employee";
            ResultSet rs = stmt.executeQuery(query);


            while (rs.next()) {
                String name = rs.getString("name");
                double salary = rs.getDouble("salary");

                System.out.println("Name: " + name + ", Salary: " + salary);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
