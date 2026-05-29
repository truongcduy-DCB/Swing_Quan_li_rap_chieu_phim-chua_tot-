package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import connectDB.ConnectDB;
import Entity.TaiKhoan;

public class TaiKhoan_DAO {

	public TaiKhoan dangNhap(String user, String pass) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call KiemTraDangNhap(?, ?)}";
			CallableStatement cs = con.prepareCall(sql);
			cs.setString(1, user);
			cs.setString(2, pass);
			ResultSet rs = cs.executeQuery();
			if (rs.next()) {
				String tenDangNhap = rs.getString("TenDangNhap");
				String matKhau = rs.getString("MatKhau");
				String tenNV = rs.getString("TenNV");
				String chucVu = rs.getString("ChucVu");
				
				return new TaiKhoan(tenDangNhap, matKhau, tenNV,chucVu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}