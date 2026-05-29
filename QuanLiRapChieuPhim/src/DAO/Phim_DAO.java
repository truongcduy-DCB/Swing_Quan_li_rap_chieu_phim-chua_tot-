package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.concurrent.Callable;

import Entity.Phim;
import connectDB.ConnectDB;

public class Phim_DAO {
	ArrayList<Phim> listPhim;
	Phim phim;

	public Phim_DAO() {
		phim = new Phim();
	}

	// list danh sách phim
	public ArrayList<Phim> getAllListPhim() {
		listPhim = new ArrayList<Phim>();
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call Phim_read_all}");
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				String maPhim = rs.getString(1);
				String tenPhim = rs.getString(2);
				String theLoai = rs.getString(3);
				int thoiLuong = rs.getInt(4);
				java.sql.Date sqlDate = rs.getDate(5);
				LocalDate ngayKhoiChieu = (sqlDate != null) ? sqlDate.toLocalDate() : null;
				String hinhAnh = rs.getString(6);

				Phim p = new Phim(maPhim, tenPhim, theLoai, thoiLuong, ngayKhoiChieu, hinhAnh);
				listPhim.add(p);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listPhim;
	}

	public ArrayList<Phim> timKiemPhimTheoTen(String tuKhoa) {
		ArrayList<Phim> listTimKiem = new ArrayList<Phim>();

		try {
			Connection con = ConnectDB.getConnection();

			CallableStatement pr = con.prepareCall("{call Phim_SearchByName(?)}");

			pr.setString(1, tuKhoa);
			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				String maPhim = rs.getString(1);
				String tenPhim = rs.getString(2);
				String theLoai = rs.getString(3);
				int thoiLuong = rs.getInt(4);
				java.sql.Date sqlDate = rs.getDate(5);
				LocalDate ngayKhoiChieu = (sqlDate != null) ? sqlDate.toLocalDate() : null;
				String hinhAnh = rs.getString(6);

				Phim p = new Phim(maPhim, tenPhim, theLoai, thoiLuong, ngayKhoiChieu, hinhAnh);
				listTimKiem.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listTimKiem;
	}
	
	public boolean themPhim(Phim p) {
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement cs = con.prepareCall("{call Phim_them(?, ?, ?, ?, ?, ?)}");

			cs.setString(1, p.getMaPhim());
			cs.setString(2, p.getTenPhim());
			cs.setString(3, p.getTheLoai());
			cs.setInt(4, p.getThoiLuong());

			java.sql.Date sqlDate = (p.getNgayKhoiChieu() != null) ? java.sql.Date.valueOf(p.getNgayKhoiChieu()) : null;
			cs.setDate(5, sqlDate);
			cs.setString(6, p.getHinhAnh());

			boolean hasResultSet = cs.execute();

			if (hasResultSet) {
				ResultSet rs = cs.getResultSet();
				if (rs.next()) {
					if (rs.getInt("Result") == -1) {
						return false;
					}
				}
			}

			return cs.getUpdateCount() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean suaPhim(Phim p) {
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement cs = con.prepareCall("{call Phim_sua(?, ?, ?, ?, ?, ?)}");

			cs.setString(1, p.getMaPhim());
			cs.setString(2, p.getTenPhim());
			cs.setString(3, p.getTheLoai());
			cs.setInt(4, p.getThoiLuong());

			java.sql.Date sqlDate = (p.getNgayKhoiChieu() != null) ? java.sql.Date.valueOf(p.getNgayKhoiChieu()) : null;
			cs.setDate(5, sqlDate);
			cs.setString(6, p.getHinhAnh());

			cs.execute();

			return cs.getUpdateCount() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean xoaPhim(String maPhim) {
		try {
			Connection con = ConnectDB.getConnection();
			CallableStatement cs = con.prepareCall("{call Phim_xoa(?)}");
			cs.setString(1, maPhim);

			boolean hasResultSet = cs.execute();
			boolean isSuccess = false;

			while (true) {
				if (hasResultSet) {
					ResultSet rs = cs.getResultSet();
				} else {
					int count = cs.getUpdateCount();
					if (count == -1) {
						break;
					}
					if (count > 0) {
						isSuccess = true;
					}
				}
				hasResultSet = cs.getMoreResults();
			}
			return isSuccess;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}