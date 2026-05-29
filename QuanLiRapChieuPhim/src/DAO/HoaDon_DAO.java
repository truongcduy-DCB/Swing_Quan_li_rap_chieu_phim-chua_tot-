package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.DonDatVe;
import Entity.HoaDon;
import Entity.KhuyenMai;

public class HoaDon_DAO {
	ArrayList<HoaDon> dshd;
	HoaDon d;

	public HoaDon_DAO() {
		super();
		dshd = new ArrayList<HoaDon>();
	}

	public HoaDon timHoaDon(HoaDon x) {
		d = null;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String s = (x != null && x.getMaHoaDon() != null) ? x.getMaHoaDon().trim() : "";
			if (!s.equals("")) {
				CallableStatement pr = con.prepareCall("{call HoaDon_timhoadon(?)}");
				pr.setString(1, s);
				ResultSet rs = pr.executeQuery();
				if (rs.next()) {
					String col = rs.getMetaData().getColumnName(1);
					if (col.equals("Result")) {
						int code = rs.getInt("Result");
						System.out.println("Lỗi: " + code);
						return null;
					}
					d = new HoaDon(rs.getString(1));
					d.setTongTien(rs.getDouble(2));
					d.setThueVAT(rs.getDouble(3));
					d.setPhuongThuc(rs.getString(4));
					d.setTrangThai(rs.getString(5));
					d.setNgayThanhToan(rs.getTimestamp(6).toLocalDateTime());
					d.setMaDon(new DonDatVe(rs.getString(7)));
					String maKM = rs.getString(8);
					if (maKM != null) {
						d.setMaKM(new KhuyenMai(maKM));
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return d;
	}

	public ArrayList<HoaDon> getDanhSachHoaDon() {
		dshd = new ArrayList<HoaDon>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call HoaDon_laytatca}");
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				String s = rs.getMetaData().getColumnName(1);
				if (s.equals("Result")) {
					System.out.print("Không có dữ liệu");
					return null;
				}
				d = new HoaDon(rs.getString(1));
				d.setTongTien(rs.getDouble(2));
				d.setThueVAT(rs.getDouble(3));
				d.setPhuongThuc(rs.getString(4));
				d.setTrangThai(rs.getString(5));
				d.setNgayThanhToan(rs.getTimestamp(6).toLocalDateTime());
				d.setMaDon(new DonDatVe(rs.getString(7)));
				String maKM = rs.getString(8);
				if (maKM != null) {
					d.setMaKM(new KhuyenMai(maKM));
				} else {
					d.setMaKM(null);
				}
				dshd.add(d);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return dshd;
	}

	public boolean createHoaDon(HoaDon d) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call HoaDon_tao(?,?,?,?,?,?,?,?)}");
			pr.setString(1, d.getMaHoaDon());
			pr.setDouble(2, d.getTongTien());
			pr.setDouble(3, d.getThueVAT());
			pr.setString(4, d.getPhuongThuc());
			pr.setString(5, d.getTrangThai());
			pr.setTimestamp(6, Timestamp.valueOf(d.getNgayThanhToan()));
			pr.setString(7, d.getMaDon().getMaDon());
			KhuyenMai km = d.getMaKM();
			if (km == null) {
				pr.setString(8, null);
			} else {
				pr.setString(8, d.getMaKM().getMaKM());
			}
			n = pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n > 0;
	}

	public boolean huyHoaDon(HoaDon d) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call HoaDon_huyhoadon(?)}");
			pr.setString(1, d.getMaHoaDon());
			n = pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n > 0;
	}
	public boolean huyHoaDonADMIN(HoaDon d) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call HoaDon_huyhoadonadmin(?)}");
			pr.setString(1, d.getMaHoaDon());
			n = pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return n > 0;
	}
}
