package com.wipro.book.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	public static Connection getDBConnection() {
    	Connection connection = null;
    	try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
		    String user="system";
		    String pass="admin";
		    connection=DriverManager.getConnection(url,user,pass);
		    connection.setAutoCommit(false); 
      } catch (ClassNotFoundException e) {
		e.printStackTrace();
		return null;
	   }catch(SQLException e) {
			System.out.println(e);
			return null;
		}
    	return connection;
    }

}
