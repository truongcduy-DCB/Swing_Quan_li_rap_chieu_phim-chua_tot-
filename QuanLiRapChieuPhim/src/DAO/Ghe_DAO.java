package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Entity.Ghe;
import Entity.PhongChieu;
import connectDB.ConnectDB;

public class Ghe_DAO {

	public Ghe_DAO() {
		// Constructor rỗng
	}

	public ArrayList<Ghe> getDSGheTheoPhong(String maPhong) {
		ArrayList<Ghe> listGhe = new ArrayList<Ghe>();
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Ghe_read_Phong(?)}");
			pr.setString(1, maPhong);

			ResultSet rs = pr.executeQuery();

			if (rs.getMetaData().getColumnCount() == 1) {
				return listGhe;
			}

			while (rs.next()) {
				String maGhe = rs.getString(1);
				String hang = rs.getString(2);
				int soGhe = rs.getInt(3);
				String trangThai = rs.getString(4);
				String maPC = rs.getString(5);

				PhongChieu pc = new PhongChieu(maPC);

				Ghe ghe = new Ghe(maGhe, hang, soGhe, trangThai, pc);
				listGhe.add(ghe);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listGhe;
	}

	// 2. Cập nhật trạng thái ghế
	public boolean capNhatTrangThaiGhe(String maGhe, String trangThaiMoi) {
		Connection con = null;
		PreparedStatement pr = null;
		int n = 0;
		try {
			con = ConnectDB.getConnection();

			String sql = "UPDATE Ghe SET TrangThai = ? WHERE MaGhe = ?";
			pr = con.prepareStatement(sql);

			pr.setString(1, trangThaiMoi);
			pr.setString(2, maGhe);

			n = pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (pr != null)
					pr.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return n > 0;
	}
}