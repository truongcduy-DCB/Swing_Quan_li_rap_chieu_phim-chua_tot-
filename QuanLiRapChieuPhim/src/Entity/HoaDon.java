package Entity;

import java.time.LocalDateTime;

public class HoaDon {
	private String MaHoaDon;
	private double TongTien;
	private double ThueVAT;
	private String PhuongThuc;
	private String TrangThai;
	private LocalDateTime NgayThanhToan;
	private DonDatVe MaDon;
	private KhuyenMai MaKM;

	public HoaDon(String maHoaDon, double tongTien, double thueVAT, String phuongThuc, String trangThai,
			LocalDateTime ngayThanhToan, DonDatVe maDon, KhuyenMai maKM) {
		super();
		MaHoaDon = maHoaDon;
		TongTien = tongTien;
		ThueVAT = thueVAT;
		PhuongThuc = phuongThuc;
		TrangThai = trangThai;
		NgayThanhToan = ngayThanhToan;
		MaDon = maDon;
		MaKM = maKM;
	}

	public HoaDon(String madon) {
		this.MaHoaDon = madon;
	}

	public String getMaHoaDon() {
		return MaHoaDon;
	}

	public void setMaHoaDon(String maHoaDon) {
		MaHoaDon = maHoaDon;
	}

	public double getTongTien() {
		return TongTien;
	}

	public void setTongTien(double tongTien) {
		TongTien = tongTien;
	}

	public double getThueVAT() {
		return ThueVAT;
	}

	public void setThueVAT(double thueVAT) {
		ThueVAT = thueVAT;
	}

	public String getPhuongThuc() {
		return PhuongThuc;
	}

	public void setPhuongThuc(String phuongThuc) {
		PhuongThuc = phuongThuc;
	}

	public String getTrangThai() {
		return TrangThai;
	}

	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}

	public LocalDateTime getNgayThanhToan() {
		return NgayThanhToan;
	}

	public void setNgayThanhToan(LocalDateTime ngayThanhToan) {
		NgayThanhToan = ngayThanhToan;
	}

	public DonDatVe getMaDon() {
		return MaDon;
	}

	public void setMaDon(DonDatVe maDon) {
		MaDon = maDon;
	}

	public KhuyenMai getMaKM() {
		return MaKM;
	}

	public void setMaKM(KhuyenMai maKM) {
		MaKM = maKM;
	}
}
