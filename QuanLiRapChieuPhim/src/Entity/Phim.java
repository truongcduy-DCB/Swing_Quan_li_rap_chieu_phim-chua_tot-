package Entity;

import java.time.LocalDate;
import java.util.Objects;

public class Phim {
	private String maPhim;
	private String tenPhim;
	private String theLoai;
	private int thoiLuong;
	private LocalDate ngayKhoiChieu;
	private String hinhAnh;

	// constructor
	public Phim(String maPhim, String tenPhim, String theLoai, int thoiLuong, LocalDate ngayKhoiChieu, String hinhAnh) {
		super();
		this.maPhim = maPhim;
		setTenPhim(tenPhim);
		setTheLoai(theLoai);
		setThoiLuong(thoiLuong);
		setNgayKhoiChieu(ngayKhoiChieu);
		this.hinhAnh = hinhAnh;
	}

	public Phim(String maPhim) {
		super();
		this.maPhim = maPhim;
	}

	public Phim() {
		super();
	}

	// getter/setter
	public String getMaPhim() {
		return maPhim;
	}

	public void setMaPhim(String maPhim) {
		this.maPhim = maPhim;
	}

	public String getTenPhim() {
		return tenPhim;
	}

	public void setTenPhim(String tenPhim) {
		this.tenPhim = tenPhim;
	}

	public String getTheLoai() {
		return theLoai;
	}

	public void setTheLoai(String theLoai) {
		this.theLoai = theLoai;
	}

	public int getThoiLuong() {
		return thoiLuong;
	}

	public void setThoiLuong(int thoiLuong) {
		this.thoiLuong = thoiLuong;
	}

	public LocalDate getNgayKhoiChieu() {
		return ngayKhoiChieu;
	}

	public void setNgayKhoiChieu(LocalDate ngayKhoiChieu) {
		this.ngayKhoiChieu = ngayKhoiChieu;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

	//
	@Override
	public int hashCode() {
		return Objects.hash(maPhim);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Phim other = (Phim) obj;
		return Objects.equals(maPhim, other.maPhim);
	}

	//
	@Override
	public String toString() {
		return "Phim [maPhim=" + maPhim + ", tenPhim=" + tenPhim + ", theLoai=" + theLoai + ", thoiLuong=" + thoiLuong
				+ ", ngayKhoiChieu=" + ngayKhoiChieu + "]";
	}

}
