package jdbc;
import java.sql.*;

//import day2.Connection;
//import day2.Statement;
public class DemoJdbc {
 public static void main(String[] args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connect=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","1234");
		 Statement st=connect.createStatement();
		 ResultSet rs=st.executeQuery("select*from employee");
		 
		 while(rs.next()) {
			 System.out.println(rs.getString(1)+" "+rs.getString(2));
		 }
	}
	catch(Exception e){
		System.out.println(e.toString());
	}
}
}
