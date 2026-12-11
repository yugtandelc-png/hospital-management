package practice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class insertstudent {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_demo";
        String user = "root";
        String password = "Ybt@180406";
        
        try {
        	Connection con = DriverManager.getConnection(url,user,password);
        	
        	String query = "insert into student values (1,'Rahul',85)";
        	Statement stmt = con.createStatement();
        	int rows = stmt.executeUpdate(query);
        	System.out.println(rows + "record inserted successfully");
        	
        	stmt.close();
        	con.close();
        	
        	
        }catch(SQLException e) {
        	e.printStackTrace();
        }
	}

}