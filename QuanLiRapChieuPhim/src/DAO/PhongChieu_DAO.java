package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Entity.PhongChieu;
import connectDB.ConnectDB;

public class PhongChieu_DAO {
	ArrayList<PhongChieu> listPhongChieu;

	public PhongChieu_DAO() {
	}
	
	private PhongChieu map(ResultSet rs) throws SQLException {
        String ma = rs.getString("MaPhong");
        if (ma == null) return null;
        return new PhongChieu(
                ma,
                rs.getString("TenPhong"),
                rs.getInt("SucChua"),
                rs.getInt("SoHang"),
                rs.getInt("SoCot")
        );
    }

	public ArrayList<PhongChieu> getAllListPhongChieu() {
		listPhongChieu = new ArrayList<PhongChieu>();
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call PhongChieu_read_all}");
			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				String maPhong = rs.getString(1);
				String tenPhong = rs.getString(2);
				int sucChua = rs.getInt(3);
				int soHang = rs.getInt(4);
				int soCot = rs.getInt(5);

				PhongChieu pc = new PhongChieu(maPhong, tenPhong, sucChua, soHang, soCot);
				listPhongChieu.add(pc);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listPhongChieu;
	}

	// Tìm kiếm phòng chiếu theo tên
	public ArrayList<PhongChieu> timKiemPhongChieuTheoTen(String tuKhoa) {
		ArrayList<PhongChieu> listTimKiem = new ArrayList<PhongChieu>();

		try {
			Connection con = ConnectDB.getConnection();
			// Gọi Stored Procedure tìm kiếm phòng chiếu theo tên
			CallableStatement pr = con.prepareCall("{call PhongChieu_SearchByName(?)}");

			pr.setString(1, tuKhoa);
			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				String maPhong = rs.getString(1);
				String tenPhong = rs.getString(2);
				int sucChua = rs.getInt(3);
				int soHang = rs.getInt(4);
				int soCot = rs.getInt(5);

				PhongChieu pc = new PhongChieu(maPhong, tenPhong, sucChua, soHang, soCot);
				listTimKiem.add(pc);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listTimKiem;
	}
	
	public PhongChieu getPhongChieuTheoMa(String maPhong) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        CallableStatement cs = con.prepareCall("{call PhongChieu_lay(?, ?)}");

	        cs.setString(1, "SELECT_ONE");
	        cs.setString(2, maPhong);

	        ResultSet rs = cs.executeQuery();
	        if (rs.next()) return map(rs);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	public boolean create(PhongChieu p) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        CallableStatement cs = con.prepareCall("{call PhongChieu_tao(?, ?, ?, ?, ?)}");

	        cs.setString(1, p.getMaPhong());
	        cs.setString(2, p.getTenPhong());
	        cs.setInt(3, p.getSucChua());
	        cs.setInt(4, p.getSoHang());
	        cs.setInt(5, p.getSoCot());

	        cs.executeUpdate();
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	public boolean update(PhongChieu p) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        CallableStatement cs = con.prepareCall("{call PhongChieu_sua(?, ?, ?, ?, ?)}");

	        cs.setString(1, p.getMaPhong());
	        cs.setString(2, p.getTenPhong());
	        cs.setInt(3, p.getSucChua());
	        cs.setInt(4, p.getSoHang());
	        cs.setInt(5, p.getSoCot());

	        int rows = cs.executeUpdate();
	        return rows > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	public boolean delete(String maPhong) {
	    try {
	        Connection con = ConnectDB.getConnection();
	        CallableStatement cs = con.prepareCall("{call PhongChieu_xoa(?)}");
	        cs.setString(1, maPhong);
	        boolean hasResult = cs.execute();
	        if (hasResult) {
	            ResultSet rs = cs.getResultSet();
	            if (rs != null && rs.next()) {
	                int result = rs.getInt("Result");
	                return result != -1;
	            }
	        }
	        return true;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	} 
}