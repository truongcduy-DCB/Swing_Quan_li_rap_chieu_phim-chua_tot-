package Entity;

public class Ghe {
	private String MaGhe;
	private String Hang;
	private int SoGhe;
	private String TrangThai;
	private PhongChieu MaPhong;

	public Ghe(String maGhe, String hang, int soGhe, String trangThai, PhongChieu maPhong) {
		super();
		MaGhe = maGhe;
		Hang = hang;
		SoGhe = soGhe;
		TrangThai = trangThai;
		MaPhong = maPhong;
	}

	public Ghe(String maghe) {
		this.MaGhe = maghe;
	}

	public String getMaGhe() {
		return MaGhe;
	}

	public void setMaGhe(String maGhe) {
		MaGhe = maGhe;
	}

	public String getHang() {
		return Hang;
	}

	public void setHang(String hang) {
		Hang = hang;
	}

	public int getSoGhe() {
		return SoGhe;
	}

	public void setSoGhe(int soGhe) {
		SoGhe = soGhe;
	}

	public String getTrangThai() {
		return TrangThai;
	}

	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}

	public PhongChieu getMaPhong() {
		return MaPhong;
	}

	public void setMaPhong(PhongChieu maPhong) {
		MaPhong = maPhong;
	}

}
