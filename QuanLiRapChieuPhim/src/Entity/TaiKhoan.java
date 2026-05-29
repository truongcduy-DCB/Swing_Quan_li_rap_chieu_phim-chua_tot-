package Entity;

public class TaiKhoan {
	private String tenDangNhap;
	private String matKhau;
	private String chucVu;
	private String tenNV;
	private boolean trangThai; 

	public TaiKhoan() {
		super();
	}


	public TaiKhoan(String tenDangNhap, String matKhau, String tenNV, String chucvu) {
		super();
		this.tenDangNhap = tenDangNhap;
		this.matKhau = matKhau;
		this.tenNV = tenNV;
		this.chucVu = chucvu;
	}


	public TaiKhoan(String tenDangNhap, String matKhau, String tenNV, String chucvu, boolean trangThai) {
		super();
		this.tenDangNhap = tenDangNhap;
		this.matKhau = matKhau;
		this.tenNV = tenNV;
		this.chucVu = chucvu;
		this.trangThai = trangThai;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getTenNV() {
		return tenNV;
	}

	public void setTenNV(String tenNV) {
		this.tenNV = tenNV;
	}

	public String getChucVu() {
		return chucVu;
	}

	public void setChucVu(String chucVu) { 
		this.chucVu = chucVu;
	}

	public boolean isTrangThai() {
		return trangThai;
	}

	public void setTrangThai(boolean trangThai) {
		this.trangThai = trangThai;
	}
}