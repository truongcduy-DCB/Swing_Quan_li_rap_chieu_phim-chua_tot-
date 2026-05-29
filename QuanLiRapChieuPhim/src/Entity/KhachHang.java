package Entity;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class KhachHang {
	private String maKhachHang;
	private String tenKhachHang;
	private String soDienThoai;
	private LocalDate ngaySinh;

	// constructor
	public KhachHang(String maKhachHang, String tenKhachHang, String soDienThoai, LocalDate ngaySinh) {
		super();
		this.maKhachHang = maKhachHang;
		setTenKhachHang(tenKhachHang);
		setSoDienThoai(soDienThoai);
		setNgaySinh(ngaySinh);
	}

	public KhachHang(String maKhachHang) {
		super();
		this.maKhachHang = maKhachHang;
	}

	// getter/setter
	public String getMaKhachHang() {
		return maKhachHang;
	}

	public void setMaKhachHang(String maKhachHang) {
		this.maKhachHang = maKhachHang;
	}

	public String getTenKhachHang() {
		return tenKhachHang;
	}

	public void setTenKhachHang(String tenKhachHang) {
		this.tenKhachHang = tenKhachHang;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public LocalDate getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(LocalDate ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	// hashCode
	@Override
	public int hashCode() {
		return Objects.hash(maKhachHang);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		KhachHang other = (KhachHang) obj;
		return Objects.equals(maKhachHang, other.maKhachHang);
	}

	//
	@Override
	public String toString() {
		return "KhachHang [maKhachHang=" + maKhachHang + ", tenKhachHang=" + tenKhachHang + ", soDienThoai="
				+ soDienThoai + ", ngaySinh=" + ngaySinh + "]";
	}

	// các phương thức khác
	// Tính tuổi
	public int tinhTuoi() {
		if (this.ngaySinh == null)
			return 0;
		return Period.between(this.ngaySinh, LocalDate.now()).getYears();
	}

}
