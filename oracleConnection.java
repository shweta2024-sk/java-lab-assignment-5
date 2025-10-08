package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;


public class oracleConnection {
	public static void main(String[]arg)throws Exception,ClassNotFoundException{
		
		Class.forName("oracle.jdbc.driver.oracleDriver");
		
		Connection con =DriverManager.getConnection("jdbc: oracle:thin@localhost:1521:orc","BCA-07","-");
Statement st=con.createStatement();

String query ="select * from employee";
		
		 ResultSet rs=st.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getString(1)+" "+rs.getInt(2));
			
			
			
		}
	}



}