package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.NhanVien;
import Entity.TaiKhoan;

public class NhanVien_DAO {

	public ArrayList<NhanVien> layTatCaNhanVien() {
		ArrayList<NhanVien> dsNhanVien = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_doctatca}";
			CallableStatement cs = con.prepareCall(sql);
			ResultSet rs = cs.executeQuery();

			while (rs.next()) {
				String tenNV = rs.getString("TenNV");

				TaiKhoan tk = new TaiKhoan(rs.getString("TenDangNhap"), rs.getString("MatKhau"), tenNV,
						rs.getString("ChucVu"), rs.getBoolean("TrangThai"));

				java.sql.Date ngaySinh = rs.getDate("NgaySinh");
				NhanVien nv = new NhanVien(rs.getString("MaNV"), tenNV, rs.getString("GioiTinh"), ngaySinh,
						rs.getString("SoDienThoai"), rs.getString("DiaChi"), rs.getString("Email"), tk);

				dsNhanVien.add(nv);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsNhanVien;
	}

	public NhanVien layNhanVienTheoTen(String tenNV) {
		NhanVien nv = null;
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			CallableStatement pr = con.prepareCall("{call NhanVien_timtheoten(?)}");
			pr.setNString(1, tenNV);
			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				nv = new NhanVien();
				nv.setMaNV(rs.getString("MaNV"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return nv;
	}
	
	public NhanVien timKiemTheoMa(String maNVCanTim) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_timkiemtheoma(?)}";
			CallableStatement cs = con.prepareCall(sql);
			cs.setString(1, maNVCanTim);
			ResultSet rs = cs.executeQuery();

			if (rs.next()) {
				String tenNV = rs.getString("TenNV");

				TaiKhoan tk = new TaiKhoan(rs.getString("TenDangNhap"), rs.getString("MatKhau"), tenNV,
						rs.getString("ChucVu"), rs.getBoolean("TrangThai"));

				return new NhanVien(rs.getString("MaNV"), tenNV, rs.getString("GioiTinh"), rs.getDate("NgaySinh"),
						rs.getString("SoDienThoai"), rs.getString("DiaChi"), rs.getString("Email"), tk);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public ArrayList<NhanVien> timKiemTheoTenHoacSDT(String tuKhoa) {
		ArrayList<NhanVien> dsNhanVien = new ArrayList<>();
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_timkiemtheotenhoacsdt(?)}";
			CallableStatement cs = con.prepareCall(sql);
			cs.setString(1, tuKhoa);
			ResultSet rs = cs.executeQuery();

			while (rs.next()) {
				String tenNV = rs.getString("TenNV");

				TaiKhoan tk = new TaiKhoan(rs.getString("TenDangNhap"), rs.getString("MatKhau"), tenNV,
						rs.getString("ChucVu"), rs.getBoolean("TrangThai"));

				NhanVien nv = new NhanVien(rs.getString("MaNV"), tenNV, rs.getString("GioiTinh"),
						rs.getDate("NgaySinh"), rs.getString("SoDienThoai"), rs.getString("DiaChi"),
						rs.getString("Email"), tk);
				dsNhanVien.add(nv);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dsNhanVien;
	}

	public int themNhanVien(NhanVien nv) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_them(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
			CallableStatement cs = con.prepareCall(sql);

			cs.setString(1, nv.getMaNV());
			cs.setString(2, nv.getTenNV());
			cs.setString(3, nv.getGioiTinh());
			java.sql.Date sqlDate = new java.sql.Date(nv.getNgaySinh().getTime());
			cs.setDate(4, sqlDate);
			cs.setString(5, nv.getSDT());
			cs.setString(6, nv.getDiaChi());
			cs.setString(7, nv.getEmail());
			TaiKhoan tk = nv.getTenDangNhap();
			cs.setString(8, tk.getTenDangNhap());
			cs.setString(9, tk.getMatKhau());
			cs.setString(10, tk.getChucVu());

			boolean hasResultSet = cs.execute();

			while (!hasResultSet && cs.getUpdateCount() != -1) {
				hasResultSet = cs.getMoreResults();
			}

			if (hasResultSet) {
				ResultSet rs = cs.getResultSet();
				if (rs.next()) {
					return rs.getInt("Result");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	public int suaNhanVien(NhanVien nv) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_sua(?, ?, ?, ?, ?, ?, ?, ?, ?)}";
			CallableStatement cs = con.prepareCall(sql);

			cs.setString(1, nv.getMaNV());
			cs.setString(2, nv.getTenNV());
			cs.setString(3, nv.getGioiTinh());
			java.sql.Date sqlDate = new java.sql.Date(nv.getNgaySinh().getTime());
			cs.setDate(4, sqlDate);
			cs.setString(5, nv.getSDT());
			cs.setString(6, nv.getDiaChi());
			cs.setString(7, nv.getEmail());
			TaiKhoan tk = nv.getTenDangNhap();
			cs.setString(8, tk.getMatKhau());
			cs.setString(9, tk.getChucVu());

			boolean hasResultSet = cs.execute();
			while (!hasResultSet && cs.getUpdateCount() != -1) {
				hasResultSet = cs.getMoreResults();
			}

			if (hasResultSet) {
				ResultSet rs = cs.getResultSet();
				if (rs.next()) {
					return rs.getInt("Result");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	public int xoaNhanVien(String maNV) {
		ConnectDB.getInstance();
		Connection con = ConnectDB.getConnection();
		try {
			String sql = "{call NhanVien_xoa(?)}";
			CallableStatement cs = con.prepareCall(sql);
			cs.setString(1, maNV);

			boolean hasResultSet = cs.execute();
			while (!hasResultSet && cs.getUpdateCount() != -1) {
				hasResultSet = cs.getMoreResults();
			}

			if (hasResultSet) {
				ResultSet rs = cs.getResultSet();
				if (rs.next()) {
					return rs.getInt("Result");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}
}