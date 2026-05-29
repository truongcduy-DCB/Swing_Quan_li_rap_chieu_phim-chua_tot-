package Entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class LichChieu {
	private String maLichChieu;
	private LocalDate ngayChieu;
	private LocalTime gioBatDau;
	private Phim maPhim;
	private PhongChieu maPhong;

	//

	public LichChieu(String maLichChieu) {
		this.maLichChieu = maLichChieu;
	}

	public LichChieu(String maLichChieu, LocalDate ngayChieu, LocalTime gioBatDau, Phim maPhim, PhongChieu maPhong) {
		this.maLichChieu = maLichChieu;
		this.ngayChieu = ngayChieu;
		this.gioBatDau = gioBatDau;
		this.maPhim = maPhim;
		this.maPhong = maPhong;
	}

	// getset
	public String getMaLichChieu() {
		return maLichChieu;
	}

	public void setMaLichChieu(String maLichChieu) {
		this.maLichChieu = maLichChieu;
	}

	public LocalDate getNgayChieu() {
		return ngayChieu;
	}

	public void setNgayChieu(LocalDate ngayChieu) {
		this.ngayChieu = ngayChieu;
	}

	public LocalTime getGioBatDau() {
		return gioBatDau;
	}

	public void setGioBatDau(LocalTime gioBatDau) {
		this.gioBatDau = gioBatDau;
	}

	public Phim getMaPhim() {
		return maPhim;
	}

	public void setMaPhim(Phim maPhim) {
		this.maPhim = maPhim;
	}

	public PhongChieu getMaPhong() {
		return maPhong;
	}

	public void setMaPhong(PhongChieu maPhong) {
		this.maPhong = maPhong;
	}

	@Override
	public String toString() {
		return "LichChieu [maLichChieu=" + maLichChieu + ", ngayChieu=" + ngayChieu + ", gioBatDau=" + gioBatDau
				+ ", maPhim=" + maPhim + ", maPhong=" + maPhong + "]";
	}

	//
	@Override
	public int hashCode() {
		return Objects.hash(maLichChieu);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LichChieu other = (LichChieu) obj;
		return Objects.equals(maLichChieu, other.maLichChieu);
	}

}
