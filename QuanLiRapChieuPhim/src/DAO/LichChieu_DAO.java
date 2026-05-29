package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.LichChieu;
import Entity.Phim;
import Entity.PhongChieu;

public class LichChieu_DAO {
	ArrayList<LichChieu> dslc;

	public ArrayList<LichChieu> layDanhSachLichChieuTheoNgay(LocalDate date) {
		dslc = new ArrayList<LichChieu>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call LichChieu_laytheongay(?)}");
			pr.setDate(1, Date.valueOf(date));
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				String s = rs.getMetaData().getColumnName(1);
				if (s.equals("Result")) {
					System.out.print("Error");
					return null;
				} else {
					Phim p = new Phim(rs.getString(4));
					p.setTenPhim(rs.getString(6));

					dslc.add(new LichChieu(rs.getString(1), rs.getDate(2).toLocalDate(), rs.getTime(3).toLocalTime(), p,
							new PhongChieu(rs.getString(5))));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return dslc;
	}

	public ArrayList<LichChieu> layDanhSachLichChieuTheoMaPhim(String maPhim) {
		ArrayList<LichChieu> ds = new ArrayList<LichChieu>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();

			CallableStatement pr = con.prepareCall("{call LichChieu_laytheomaphim(?)}");
			pr.setString(1, maPhim);

			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				String s = rs.getMetaData().getColumnName(1);
				if (s.equals("Result")) {
					System.out.print("Error");
					return null;
				} else {
					Phim p = new Phim(rs.getString(4));

					p.setTenPhim(rs.getString(6));

					// Khởi tạo Lịch Chiếu
					LichChieu lc = new LichChieu(rs.getString(1), // Mã Lịch Chiếu
							rs.getDate(2).toLocalDate(), // Ngày Chiếu
							rs.getTime(3).toLocalTime(), // Giờ Bắt Đầu
							p, // Đối tượng Phim
							new PhongChieu(rs.getString(5)) // Đối tượng Phòng Chiếu
					);
					ds.add(lc);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ds;
	}
	
	private LichChieu map(ResultSet rs) throws SQLException {
        String ma = rs.getString("MaLichChieu");
        if (ma == null) return null;

        // Lấy ngày và giờ từ SQL chuyển sang LocalDate, LocalTime
        LocalDate ngay = rs.getDate("NgayChieu").toLocalDate();
        LocalTime gio = rs.getTime("GioBatDau").toLocalTime();

        // Tạo đối tượng Phim và PhongChieu cơ bản (chỉ chứa mã và tên để hiển thị)
        Phim p = new Phim(rs.getString("MaPhim"));
        try { p.setTenPhim(rs.getString("TenPhim")); } catch (Exception e) {}
        
        PhongChieu pc = new PhongChieu(rs.getString("MaPhong"));

        return new LichChieu(ma, ngay, gio, p, pc);
    }

    public ArrayList<LichChieu> getAllListLichChieu() {
    	dslc = new ArrayList<LichChieu>();
        try {
            Connection con = ConnectDB.getConnection();
            CallableStatement pr = con.prepareCall("{call LichChieu_laytatca}");
            ResultSet rs = pr.executeQuery();

            while (rs.next()) {
            	dslc.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dslc;
    }

    public boolean create(LichChieu lc) {
        try {
            Connection con = ConnectDB.getConnection();
            CallableStatement cs = con.prepareCall("{call LichChieu_them(?, ?, ?, ?, ?)}");

            cs.setString(1, lc.getMaLichChieu());
            cs.setDate(2, Date.valueOf(lc.getNgayChieu()));
            cs.setTime(3, Time.valueOf(lc.getGioBatDau()));
            cs.setString(4, lc.getMaPhim().getMaPhim());
            cs.setString(5, lc.getMaPhong().getMaPhong());

            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(LichChieu lc) {
        try {
            Connection con = ConnectDB.getConnection();
            CallableStatement cs = con.prepareCall("{call LichChieu_sua(?, ?, ?, ?, ?)}");

            cs.setString(1, lc.getMaLichChieu());
            cs.setDate(2, Date.valueOf(lc.getNgayChieu()));
            cs.setTime(3, Time.valueOf(lc.getGioBatDau()));
            cs.setString(4, lc.getMaPhim().getMaPhim());
            cs.setString(5, lc.getMaPhong().getMaPhong());

            int rows = cs.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maLichChieu) {
        try {
            Connection con = ConnectDB.getConnection();
            CallableStatement cs = con.prepareCall("{call LichChieu_xoa(?)}");
            cs.setString(1, maLichChieu);
            int rows = cs.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
