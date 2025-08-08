package in.pentagon.studentApp.connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;
import java.sql.SQLException;
public class Connector {
   public static Connection requestConnection()
   {
	   Connection con=null;
	   try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3307/students", "root", "tiger");
	   
	   } catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
	   return con;
	   
   }
}
