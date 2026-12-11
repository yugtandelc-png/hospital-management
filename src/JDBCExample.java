import java.sql.*;

public class JDBCExample {
	

    static String url = "jdbc:mysql://localhost:3306/college";
    static String user = "root";
    static String password = "Ybt@180406";

    public static void main(String[] args) {

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
            Statement statement = connection.createStatement();
            ResultSet rs=statement.executeQuery("select * from student");
            //Display Records
            while (rs.next()) {
                int stu_id = rs.getInt("stu_id");
                String name = rs.getString("name");
                String Lastname = rs.getString("Lastname");
                System.out.println(stu_id + " " + name + " " + Lastname);
            }
            connection.close();
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
