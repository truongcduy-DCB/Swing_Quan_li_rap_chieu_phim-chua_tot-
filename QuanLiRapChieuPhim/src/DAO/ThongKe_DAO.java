package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.LichChieu;
import Entity.Phim;
import Entity.ThongKe;

public class ThongKe_DAO {
	ArrayList<ThongKe> list;
	private ThongKe dc;

	public ThongKe_DAO() {
		super();
		list = new ArrayList<ThongKe>();
	}

	public ThongKe getDoanhThuTheoNgay(Phim k, Date x) {
		dc = new ThongKe();
		try {
			dc.setNgay(x);
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String maPhim = "";
			if (k != null && k.getMaPhim() != null) {
				maPhim = k.getMaPhim().trim();
			}
			if (!maPhim.equals("") && x == null) {
				CallableStatement pr = con.prepareCall("{call HoaDon_tinhtientheophim(?)}");
				pr.setString(1, k.getMaPhim());
				ResultSet rs = pr.executeQuery();
				while (rs.next()) {
					dc.setDoanhThu(rs.getDouble("DoanhThu"));
				}
			} else if (maPhim.equals("") && x != null) {
				CallableStatement pr = con.prepareCall("{call HoaDon_tinhtientheongay(?)}");
				pr.setDate(1, x);
				ResultSet rs = pr.executeQuery();
				while (rs.next()) {
					dc.setDoanhThu(rs.getDouble("DoanhThu"));

				}
			} else if (!maPhim.equals("") && x != null) {
				CallableStatement pr = con.prepareCall("{call HoaDon_tinhdoanhthuphimtheongay(?,?)}");
				pr.setString(1, k.getMaPhim());
				pr.setDate(2, x);
				ResultSet rs = pr.executeQuery();
				while (rs.next()) {
					dc.setDoanhThu(rs.getDouble("DoanhThu"));
				}
			} else {
				CallableStatement pr = con.prepareCall("{call HoaDon_tinhdoanhthu}");
				ResultSet rs = pr.executeQuery();
				while (rs.next()) {
					dc.setDoanhThu(rs.getDouble(1));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return dc;
	}

	public ThongKe tinhDoanhThuTheoThang(Date c) {
		ThongKe k = new ThongKe();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call HoaDon_tinhdoanhthutheothang(?)}");
			pr.setDate(1, c);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				k.setDoanhThu(rs.getDouble("DoanhThu"));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return k;
	}

	public int[] tinhSoVeDaBan(LichChieu c) {
		int[] n = new int[2];
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call ThongKe_tinhsovedabantheolichchieu(?)}");
			pr.setString(1, c.getMaLichChieu());
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				n[0] = rs.getInt("SoVeDaBan");
				n[1] = rs.getInt("TongSoVe");
			}
			rs.close();
			pr.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n;
	}

	public int tinhSoVeDaBanTrongThang(Date x) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Ve_tinhtongsovedabanvaothang(?)}");
			pr.setDate(1, x);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				n = rs.getInt(1);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n;
	}

	public int tinhSoPhong() {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Phong_tinhsophong}");
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				n = rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n;
	}

	public String timPhimHotNhatTrongThang(Date x) {
		String r = "";
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Phim_timphimhotnhat(?)}");
			pr.setDate(1, x);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				r = rs.getString(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return r;
	}

	public ArrayList<ThongKe> tinhDoanhThuTheoPhim() {
		ArrayList<ThongKe> dstk = new ArrayList<ThongKe>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call ThongKe_thongkephim}");
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				Phim ph = new Phim("");
				ph.setTenPhim(rs.getString(1));
				ph.setTheLoai(rs.getString(2));
				ThongKe p = new ThongKe();
				p.setPhim(ph);
				p.setSoSuatChieu(rs.getInt(3));
				p.setTongSoVe(rs.getInt(4));
				p.setSoVeDaBan(rs.getInt(5));
				dstk.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return dstk;
	}
}
