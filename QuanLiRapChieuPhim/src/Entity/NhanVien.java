package Entity;

import java.util.Date;

public class NhanVien {
	private String MaNV;
	private String TenNV;
	private String GioiTinh;
	private Date NgaySinh;
	private String SDT;
	private String DiaChi;
	private String Email;
	private TaiKhoan TenDangNhap;

	public NhanVien(String maNV, String tenNV, String gioiTinh, Date ngaySinh, String sDT, String diaChi, String email,
			TaiKhoan tenDangNhap) {
		super();
		setMaNV(maNV);
		TenNV = tenNV;
		setGioiTinh(gioiTinh);
		NgaySinh = ngaySinh;
		SDT = sDT;
		DiaChi = diaChi;
		Email = email;
		TenDangNhap = tenDangNhap;
	}
	
	public NhanVien() {};

	public NhanVien(String ma) {
		setMaNV(ma);
	}

	public String getMaNV() {
		return MaNV;
	}

	public void setMaNV(String maNV) {
		MaNV = maNV;
	}

	public String getTenNV() {
		return TenNV;
	}

	public void setTenNV(String tenNV) {
		TenNV = tenNV;
	}

	public String getGioiTinh() {
		return GioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		GioiTinh = gioiTinh;
	}

	public Date getNgaySinh() {
		return NgaySinh;
	}

	public void setNgaySinh(Date ngaySinh) {
		NgaySinh = ngaySinh;
	}

	public String getSDT() {
		return SDT;
	}

	public void setSDT(String sDT) {
		SDT = sDT;
	}

	public String getDiaChi() {
		return DiaChi;
	}

	public void setDiaChi(String diaChi) {
		DiaChi = diaChi;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public TaiKhoan getTenDangNhap() {
		return TenDangNhap;
	}

	public void setTenDangNhap(TaiKhoan tenDangNhap) {
		TenDangNhap = tenDangNhap;
	}
}
