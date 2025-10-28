package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * create connection
 * create statement/query
 * execute statement
 * close connection
 */
public class MySQL_DML_commands {
	public static void main(String[] args) {
		
		
		try {
			//1) create connection to database
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/example","root","Vincent@140");
			
			//2) create statement
			Statement st = con.createStatement();
			//String s = "INSERT INTO STUDENT VALUES(106,'Raj',27,'Chennai',58958,'raj12@gmail.com',1004)";
			//String s= "UPDATE STUDENT SET email='sam@gmail.com' WHERE name='sam'";
			String s = "DELETE FROM STUDENT WHERE NAME='RAJ'";
			//3) execute statement
			st.execute(s);
			
			//4) close connection
			con.close();
			
			System.out.println("Query executed...");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
