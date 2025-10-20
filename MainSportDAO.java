package ro.tema.sport;

import java.sql.SQLException;
import java.util.ArrayList;

import ro.tema.sport.dao.SportDAO;
import ro.tema.sport.pojo.Sport;

public class MainSportDAO{
	public static void main (String[] args) throws SQLException {
		ArrayList<Sport>sporturi= SportDAO.getAll();
		
		for (Sport b: sporturi) {
			System.out.println("Id: " +b.getId() + " Model: " + b.getModel() +  " Marime: " + b.getMarime()  + " Culoare: "+ b.getCuloare());
		}
	
//	Sport x = new Sport("Sneaker", "42", "visiniu");
//	SportDAO.createSport(x);
	
//	boolean deleted = SportDAO.deleteSport(14);
//	if (deleted ==true) {
//		System.out.println("Sa sters");
//	}else {
//		System.out.println("Nu e boss");
//	}
//	
		
		Sport y = new Sport(15, "Adidas", "38", "alb");
		SportDAO.updateSport(y);
		
	}
	
}