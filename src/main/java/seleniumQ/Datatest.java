package seleniumQ;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.sql.*;
import org.openqa.selenium.WebDriver;

public class Datatest {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
//		WebDriver driver = Functions.InitDriver();
//		String DBurl;
//		String DBUname;
//		String DBPwd;
//		Connection con = DriverManager.getConnection(DBurl, DBUname, DBPwd);
//		Statement stmt = con.createStatement();
//		String Query = "Select * from EmpTable";
//		ResultSet res = stmt.executeQuery(Query);	
		/* create connection[con] using DriverManager.getconnection 
		 * then create statement[stmt] using con 
		 * stmt.executequery
		 */
		
		Map <String, Map<String,String>> ParentMap = new HashMap<String, Map<String,String>>();
		Map<String,String> ChildMap = new HashMap<String, String>();
		
		ChildMap.put("Name", "Ravi");
		ChildMap.put("Roll", "1234");
		ParentMap.put("101", ChildMap);
		ChildMap.put("Name", "Ram");
		ChildMap.put("Roll", "5678");
		ParentMap.put("102", ChildMap);
		
		System.out.println(ParentMap);
		
		
		
		
		
		
		
	}

}
