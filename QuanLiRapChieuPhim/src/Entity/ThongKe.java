package Entity;

import java.sql.Date;

public class ThongKe {
	private Date Ngay;
	private double DoanhThu;
	private PhongChieu Phong;
	private Phim Phim;
	private int soSuatChieu;
	private int soVeDaBan;
	private int tongSoVe;

	public PhongChieu getPhong() {
		return Phong;
	}

	public void setPhong(PhongChieu phong) {
		Phong = phong;
	}

	public Phim getPhim() {
		return Phim;
	}

	public void setPhim(Phim phim) {
		Phim = phim;
	}

	public ThongKe(Date ngay, double doanhThu, PhongChieu phong, Entity.Phim phim) {
		super();
		Ngay = ngay;
		DoanhThu = doanhThu;
		Phong = phong;
		Phim = phim;
	}

	public ThongKe() {
		super();
	}

	public Date getNgay() {
		return Ngay;
	}

	public void setNgay(Date ngay) {
		Ngay = ngay;
	}

	public double getDoanhThu() {
		return DoanhThu;
	}

	public void setDoanhThu(double doanhThu) {
		DoanhThu = doanhThu;
	}

	public int getSoSuatChieu() {
		return soSuatChieu;
	}

	public void setSoSuatChieu(int soSuatChieu) {
		this.soSuatChieu = soSuatChieu;
	}

	public int getSoVeDaBan() {
		return soVeDaBan;
	}

	public void setSoVeDaBan(int soVeDaBan) {
		this.soVeDaBan = soVeDaBan;
	}

	public int getTongSoVe() {
		return tongSoVe;
	}

	public void setTongSoVe(int tongSoVe) {
		this.tongSoVe = tongSoVe;
	}

}
