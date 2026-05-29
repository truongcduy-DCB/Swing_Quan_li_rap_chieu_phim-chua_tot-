package Entity;

import java.time.LocalDateTime;

public class DonDatVe {
	private KhachHang MaKH;
	private NhanVien MaNV;
	private String MaDon;
	private LocalDateTime NgayDat;
	private double TongTien;

	public DonDatVe(KhachHang kh, NhanVien nv, String maDon, LocalDateTime ngayDat, double tongTien) {
		super();
		this.MaKH = kh;
		this.MaNV = nv;
		MaDon = maDon;
		NgayDat = ngayDat;
		TongTien = tongTien;

	}

	public DonDatVe(String madon) {
		this.MaDon = madon;
	}

	public KhachHang getMaKH() {
		return MaKH;
	}

	public void setMaKH(KhachHang kh) {
		this.MaKH = kh;
	}

	public NhanVien getMaNV() {
		return MaNV;
	}

	public void setMaNV(NhanVien nv) {
		this.MaNV = nv;
	}

	public String getMaDon() {
		return MaDon;
	}

	public void setMaDon(String maDon) {
		MaDon = maDon;
	}

	public LocalDateTime getNgayDat() {
		return NgayDat;
	}

	public void setNgayDat(LocalDateTime ngayDat) {
		NgayDat = ngayDat;
	}

	public double getTongTien() {
		return TongTien;
	}

	public void setTongTien(double tongTien) {
		TongTien = tongTien;
	}

}
