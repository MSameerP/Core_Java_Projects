package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * create connection
 * create statement/query
 * execute statement
 * close connection
 */

public class MySQL_Select_command {
	public static void main(String[] args) {
		
		try {
			//1) create connection to database
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/example","root","Vincent@140");
			
			//2) create statement
			Statement st = con.createStatement();
			String s = "SELECT id,name,age,address FROM STUDENT WHERE address='Banglore'";
			
			//3,4) execute statement and store the result in the resultset
			 ResultSet rs = st.executeQuery(s);
			 
			 while(rs.next()) {
				int student_id = rs.getInt("id");
				String Name = rs.getString("name");
				int Age = rs.getInt("age");
				String Address = rs.getString("address");
				
				System.out.println(student_id+" "+Name+" "+Age+" "+Address);
			 }
			
			//4) close connection
			con.close();
			
			System.out.println("Query executed...");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
