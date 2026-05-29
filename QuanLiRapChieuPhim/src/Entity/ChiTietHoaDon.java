package Entity;

import java.util.ArrayList;

public class ChiTietHoaDon {
	private ArrayList<VePhim> dsve;
	private HoaDon hd;
	private LichChieu lc;
	private Phim p;
	private PhongChieu pc;
	private NhanVien nv;
	private KhachHang kh;
	private int SoLuongVe;

	public ChiTietHoaDon(ArrayList<VePhim> dsve, HoaDon hd, LichChieu lc, Phim p, PhongChieu pc, NhanVien nv,
			KhachHang kh, int slve) {
		super();
		this.dsve = dsve;
		this.hd = hd;
		this.lc = lc;
		this.p = p;
		this.pc = pc;
		this.nv = nv;
		this.kh = kh;
		this.SoLuongVe = slve;
	}

	public ArrayList<VePhim> getDsve() {
		return dsve;
	}

	public void setDsve(ArrayList<VePhim> dsve) {
		this.dsve = dsve;
	}

	public HoaDon getHd() {
		return hd;
	}

	public void setHd(HoaDon hd) {
		this.hd = hd;
	}

	public LichChieu getLc() {
		return lc;
	}

	public void setLc(LichChieu lc) {
		this.lc = lc;
	}

	public Phim getP() {
		return p;
	}

	public void setP(Phim p) {
		this.p = p;
	}

	public PhongChieu getPc() {
		return pc;
	}

	public void setPc(PhongChieu pc) {
		this.pc = pc;
	}

	public NhanVien getNv() {
		return nv;
	}

	public void setNv(NhanVien nv) {
		this.nv = nv;
	}

	public KhachHang getKh() {
		return kh;
	}

	public void setKh(KhachHang kh) {
		this.kh = kh;
	}

	public int getSoLuongVe() {
		return SoLuongVe;
	}

	public void setSoLuongVe(int soLuongVe) {
		SoLuongVe = soLuongVe;
	}

}
