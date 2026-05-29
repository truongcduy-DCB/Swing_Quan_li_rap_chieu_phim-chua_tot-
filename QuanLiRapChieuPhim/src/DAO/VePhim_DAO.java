package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.DonDatVe;
import Entity.Ghe;
import Entity.LichChieu;
import Entity.VePhim;

public class VePhim_DAO {
	ArrayList<VePhim> dsve;
	VePhim ve;

	public VePhim_DAO() {
		super();
		dsve = new ArrayList<VePhim>();
	}

	public ArrayList<VePhim> layDanhSachVeTheoLichChieu(LichChieu lc) {
		dsve = new ArrayList<VePhim>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Ve_laytheolichchieu(?)}");
			pr.setString(1, lc.getMaLichChieu().trim());

			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				String s = rs.getMetaData().getColumnName(1);
				if (s.equalsIgnoreCase("Result")) {

					break;
				}

				String maVe = rs.getString("MaVe");
				double gia = rs.getDouble("Gia");
				String maLich = rs.getString("MaLichChieu");
				String maGhe = rs.getString("MaGhe");
				String maDon = rs.getString("MaDon");

				LichChieu lichChieu = new LichChieu(maLich);
				Ghe ghe = new Ghe(maGhe);
				DonDatVe donDatVe = null;

				// Tránh lỗi null nếu vé chưa thanh toán (chưa gắn vào đơn đặt vé nào)
				if (maDon != null && !maDon.trim().isEmpty()) {
					donDatVe = new DonDatVe(maDon);
				}

				ve = new VePhim(maVe, gia, lichChieu, ghe, donDatVe);
				dsve.add(ve);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsve;
	}

	public boolean capNhatMaDonDat(VePhim v, DonDatVe e) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Ve_capnhatmadondat(?,?)}");
			pr.setString(1, v.getMaVe());
			pr.setString(2, e.getMaDon());
			n = pr.executeUpdate();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		return n > 0;
	}

	public int demSoVeDaBanVaoNgay(LocalDate x) {
		int n = 0;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Ve_demsovedabanvaongay(?)}");
			pr.setDate(1, Date.valueOf(x));
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				n = rs.getInt("SoVeDaBan");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n;
	}

	public double layGiaVeCuaPhim(String maPhim) {
		double gia = 100000;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();

			String sql = "SELECT TOP 1 v.Gia FROM Ve v JOIN LichChieu lc ON v.MaLichChieu = lc.MaLichChieu WHERE lc.MaPhim = ?";
			java.sql.PreparedStatement pr = con.prepareStatement(sql);
			pr.setString(1, maPhim);

			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				gia = rs.getDouble("Gia");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return gia;
	}
}