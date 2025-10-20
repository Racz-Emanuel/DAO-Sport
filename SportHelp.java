package ro.tema.sport.helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class SportHelp{
	
	private static Connection conn;
	
	public static Connection getConnection() throws SQLException {
		
		if(conn==null||conn.isClosed()) {
			Properties connectionProps = new Properties();
			connectionProps.put("user", "root");
			connectionProps.put("password","");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/tema2", connectionProps);
		}
		return conn;	
	}
	public static void closeConnection(){
		try {
			conn.close();
		}catch(SQLException e){
		e.printStackTrace();
		}	
	}
}
