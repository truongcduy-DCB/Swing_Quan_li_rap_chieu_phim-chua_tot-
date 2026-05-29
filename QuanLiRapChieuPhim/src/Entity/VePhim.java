package Entity;

import java.util.Objects;

public class VePhim {
	private String MaVe;
	private Double GiaVe;
	private LichChieu MaLichChieu;
	private Ghe MaGhe;
	private DonDatVe MaDon;

	//
	public VePhim(String maVe) {
		super();
		this.MaVe = maVe;
	}

	public VePhim(String maVe, Double giaVe, LichChieu maLichChieu, Ghe maGhe, DonDatVe maDon) {
		super();
		MaVe = maVe;
		GiaVe = giaVe;
		MaLichChieu = maLichChieu;
		MaGhe = maGhe;
		MaDon = maDon;
	}

	//
	public String getMaVe() {
		return MaVe;
	}

	public void setMaVe(String maVe) {
		this.MaVe = maVe;
	}

	public Double getGiaVe() {
		return GiaVe;
	}

	public void setGiaVe(Double giaVe) {
		this.GiaVe = giaVe;
	}

	public Ghe getMaGhe() {
		return MaGhe;
	}

	public void setMaGhe(Ghe maGhe) {
		this.MaGhe = maGhe;
	}

	//

	public LichChieu getMaLichChieu() {
		return MaLichChieu;
	}

	public void setMaLichChieu(LichChieu maLichChieu) {
		MaLichChieu = maLichChieu;
	}

	@Override
	public int hashCode() {
		return Objects.hash(MaVe);
	}

	public DonDatVe getMaDon() {
		return MaDon;
	}

	public void setMaDon(DonDatVe maDon) {
		MaDon = maDon;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VePhim other = (VePhim) obj;
		return Objects.equals(MaVe, other.MaVe);
	}
	//

	@Override
	public String toString() {
		return "VePhim [maVe=" + MaVe + ", giaVe=" + GiaVe + ", maGhe=" + MaGhe + "]";
	}
}
