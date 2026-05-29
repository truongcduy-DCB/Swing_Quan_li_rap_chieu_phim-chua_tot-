package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import connectDB.ConnectDB;
import Entity.DonDatVe;

public class DonDatVe_DAO {
	public boolean taoDonDatVe(DonDatVe d) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call DonDatVe_tao(?,?,?,?,?)}");
			pr.setString(1, d.getMaDon());
			pr.setTimestamp(2, Timestamp.valueOf(d.getNgayDat()));
			pr.setDouble(3, d.getTongTien());
			pr.setString(4, d.getMaNV().getMaNV());
			pr.setString(5, d.getMaKH().getMaKhachHang());
			n = pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n > 0;
	}
	public boolean kiemTraTrungMa(DonDatVe d) {
	    try {
	        ConnectDB.getInstance();
	        Connection con = ConnectDB.getConnection();
	        CallableStatement pr = con.prepareCall("{call DonDatVe_kiemtratrung(?)}");
	        pr.setString(1, d.getMaDon());
	        ResultSet rs = pr.executeQuery();
	        if (rs.next()) {
	            int result = rs.getInt("Result");
	            return result == 1; 
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
}
