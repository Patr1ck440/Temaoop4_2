package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Dulap;


public class DulapDAO {
	
	
	public static ArrayList<Dulap> getAll() throws ClassNotFoundException, SQLException {
		ArrayList<Dulap> result=new ArrayList<Dulap>();
		Connection con=DBHelper.getConnection();
		
		String query="select * from tb_dulap";
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		while(rs.next()) {
			Dulap m=new Dulap();
			m.setId(rs.getInt("id"));
			m.setSertare(rs.getInt("sertare"));
			m.setCuloare(rs.getString("culoare"));
			result.add(m);
		}
		return result;
	}
	
	public static Dulap getDulapById(int id) throws ClassNotFoundException, SQLException {
		
		Connection con = DBHelper.getConnection();
		
		String q = "select * from `tb_dulap` where id = " + id;
		Statement s = con.createStatement();
		
		ResultSet rs = s.executeQuery(q);
		
		
		boolean exists = rs.next();
		
		if(exists == true) {
			return new Dulap(rs.getInt("id"), rs.getInt("sertare"), rs.getString("culoare"));
		}
		
		return null;
			
	}

		public static void create(Dulap k) throws ClassNotFoundException, SQLException {
	
	Connection c = DBHelper.getConnection();
	String insertQuery = "insert into tb_dulap (culoare, sertare) values (?,?)";
	
	PreparedStatement p = c.prepareStatement(insertQuery);
	p.setString(1, k.getCuloare());
	p.setInt(2, k.getSertare());
	p.executeUpdate();
	
	DBHelper.closeConnection();
	}

	
}