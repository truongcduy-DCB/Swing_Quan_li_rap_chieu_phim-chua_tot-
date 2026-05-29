package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.ChiTietHoaDon;
import Entity.Ghe;
import Entity.HoaDon;
import Entity.KhachHang;
import Entity.LichChieu;
import Entity.NhanVien;
import Entity.Phim;
import Entity.PhongChieu;
import Entity.VePhim;

public class ChiTietHoaDon_DAO {
	public ChiTietHoaDon xuatChiTietHoaDon(String maHD) {
		ChiTietHoaDon cthd = null;
		ArrayList<VePhim> dsve = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			CallableStatement pr = con.prepareCall("{call HoaDon_chitiet2(?)}");
			pr.setString(1, maHD);
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				String s = rs.getMetaData().getColumnName(1);
				if (s.equals("Result")) {
					throw new RuntimeException("Lỗi");
				}
				if ("Result".equals(rs.getMetaData().getColumnName(1))) {
					System.out.println("Lỗi: " + rs.getInt(1));
					return null;
				}
				VePhim ve = new VePhim(rs.getString("MaVe"));
				ve.setGiaVe(rs.getDouble("Gia"));
				ve.setMaGhe(new Ghe(rs.getString("MaGhe")));
				dsve.add(ve);
			}

			CallableStatement pr1 = con.prepareCall("{call HoaDon_chitiet1(?)}");
			pr1.setString(1, maHD);
			ResultSet rs1 = pr1.executeQuery();
			if (rs1.next()) {
				String s = rs1.getMetaData().getColumnName(1);
				if (s.equals("Result")) {
					throw new RuntimeException("Lỗi");
				}
				HoaDon hd = new HoaDon(rs1.getString(1));
				hd.setNgayThanhToan(rs1.getTimestamp(2).toLocalDateTime());
				hd.setPhuongThuc(rs1.getString(5));
				hd.setTongTien(rs1.getDouble(11));
				hd.setThueVAT(rs1.getDouble(12));
				NhanVien nv = new NhanVien(null);
				nv.setTenNV(rs1.getString(3));
				KhachHang kh = new KhachHang(null);
				kh.setTenKhachHang(rs1.getString(4));
				Phim p = new Phim(null);
				p.setTenPhim(rs1.getString(6));
				PhongChieu pc = new PhongChieu(null);
				pc.setTenPhong(rs1.getString(7));
				LichChieu lc = new LichChieu(null);
				lc.setGioBatDau(rs1.getTime(8).toLocalTime());
				lc.setNgayChieu(rs1.getDate(9).toLocalDate());
				cthd = new ChiTietHoaDon(dsve, hd, lc, p, pc, nv, kh, rs1.getInt(10));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return cthd;
	}
}
