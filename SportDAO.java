package ro.tema.sport.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


import ro.tema.sport.helper.SportHelp;
import ro.tema.sport.pojo.Sport;

public class SportDAO{
	public static ArrayList<Sport> getAll() throws SQLException{
		Connection conn = SportHelp.getConnection();
		Statement stmt = conn.createStatement();
		ArrayList<Sport> result = new ArrayList<Sport>();
		String query = "select * from sport";
		ResultSet rs = stmt.executeQuery(query); 
		while (rs.next()) {
			int id = rs.getInt("id");
			String model = rs.getString("model");
			String marime = rs.getString("marime");
			String culoare = rs.getString("culoare");
			Sport z = new Sport(id, model, marime, culoare);
			result.add(z);
		}
		SportHelp.closeConnection();
		return result;
	}
	public static void createSport(Sport Sport) throws SQLException {
		Connection conn = SportHelp.getConnection();
		String query = "insert into sport (model, marime, culoare) values (?,?,?)";
		PreparedStatement s = conn.prepareStatement(query);
		s.setString(1, Sport.getModel());
		s.setString(2, Sport.getMarime());
		s.setString(3, Sport.getCuloare());
		
		s.executeUpdate();
		SportHelp.closeConnection();
	}
	public static boolean deleteSport(int id) throws SQLException {
	    Connection conn = SportHelp.getConnection();
	    Statement s = conn.createStatement();
	    
	    String query = "DELETE FROM sport WHERE id=" + id;
	    int affectedRows = s.executeUpdate(query);  
	    
	    s.close();
	    SportHelp.closeConnection();
	    
	    return affectedRows > 0;
	}

	public static void updateSport(Sport y) throws SQLException {
		Connection conn =SportHelp.getConnection();
		String query="UPDATE sport SET model= ? , marime= ?, culoare= ? WHERE id=?";
	    PreparedStatement y2 = conn.prepareStatement(query);

		y2.setString(1, y.getModel());
		y2.setString(2, y.getMarime());
		y2.setString(3, y.getCuloare());
		y2.setInt(4, y.getId());
		
		y2.executeUpdate();
		
		SportHelp.closeConnection();
	}
	
	
	
}