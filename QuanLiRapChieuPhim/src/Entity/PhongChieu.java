package Entity;

public class PhongChieu {
	private String MaPhong;
	private String TenPhong;
	private int SucChua;
	private int SoHang;
	private int SoCot;

	public PhongChieu(String maPhong, String tenPhong, int sucChua, int soHang, int soCot) {
		super();
		MaPhong = maPhong;
		TenPhong = tenPhong;
		SucChua = sucChua;
		SoHang = soHang;
		SoCot = soCot;
	}

	public PhongChieu(String maphong) {
		this.MaPhong = maphong;
	}

	public String getMaPhong() {
		return MaPhong;
	}

	public void setMaPhong(String maPhong) {
		MaPhong = maPhong;
	}

	public String getTenPhong() {
		return TenPhong;
	}

	public void setTenPhong(String tenPhong) {
		TenPhong = tenPhong;
	}

	public int getSucChua() {
		return SucChua;
	}

	public void setSucChua(int sucChua) {
		SucChua = sucChua;
	}

	public int getSoHang() {
		return SoHang;
	}

	public void setSoHang(int soHang) {
		SoHang = soHang;
	}

	public int getSoCot() {
		return SoCot;
	}

	public void setSoCot(int soCot) {
		SoCot = soCot;
	}

}
