package GUI;

import Entity.Phim;
import Entity.Ghe;
import Entity.LichChieu;
import Entity.PhongChieu;
import Entity.VePhim;

import DAO.Ghe_DAO;
import DAO.PhongChieu_DAO;
import DAO.LichChieu_DAO;
import DAO.VePhim_DAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
public class ChiTietDatVeGUI extends JFrame implements ActionListener {
	private static final Color C_TRONG = new Color(46, 204, 113);
	private static final Color C_DA_DAT = new Color(231, 76, 60);
	private static final Color C_DANG_CHON = Color.CYAN;

	private Phim phimHienTai;
	private ArrayList<Ghe> danhSachGheChon = new ArrayList<>();

	private double tongTien = 0;
	private double giaVeHienTai;

	// ==========================================
	// KHAI BÁO BIẾN TOÀN CỤC CHO GIAO DIỆN
	// ==========================================
	private JPanel pnlLeft, pnlCenter, pnlBottom, pnlGhe, wrapperGhe, pnlInfo, pnlAction;
	private JLabel lblTenPhim, lblTheLoai, lblThoiLuong;
	private JLabel lblNgayChieu, lblPhongChieu, lblGioChieu;
	private JLabel lblManHinh, lblDanhSachGhe, lblTongTien;

	private JComboBox<String> cboNgayChieu;
	private JComboBox<String> cboPhongChieu;
	private JComboBox<String> cboGioChieu;

	private JButton btnHuy, btnXacNhan;

	// ==========================================
	// KHAI BÁO BIẾN LƯU TRỮ & DAO
	// ==========================================
	private ArrayList<LocalDate> dsNgayChieu;
	private ArrayList<PhongChieu> dsPhongChieu;

	private ArrayList<LichChieu> dsTatCaLichChieuCuaPhim;
	private ArrayList<LichChieu> dsLichChieuDaLoc;

	private Ghe_DAO gheDao;
	private LichChieu_DAO lichChieuDao;
	private VePhim_DAO vePhimDao;
	private PhongChieu_DAO phongChieuDao;

	public ChiTietDatVeGUI(Phim phimDuocChon) {
		this.phimHienTai = phimDuocChon;

		// 1. KHỞI TẠO CÁC DAO
		gheDao = new Ghe_DAO();
		lichChieuDao = new LichChieu_DAO();
		vePhimDao = new VePhim_DAO();
		phongChieuDao = new PhongChieu_DAO();

		// Lấy giá vé tự động từ Database cho phim này
		this.giaVeHienTai = vePhimDao.layGiaVeCuaPhim(phimHienTai.getMaPhim());

		dsTatCaLichChieuCuaPhim = lichChieuDao.layDanhSachLichChieuTheoMaPhim(phimHienTai.getMaPhim());
		if (dsTatCaLichChieuCuaPhim == null) {
			dsTatCaLichChieuCuaPhim = new ArrayList<>();
		}

		setTitle("Chi Tiết Đặt Vé - " + phimDuocChon.getTenPhim());
		setSize(1000, 650);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(15, 15));
		getContentPane().setBackground(Color.WHITE);

		// ==========================================
		// 2. PANEL BÊN TRÁI (Thông tin & Lọc)
		// ==========================================
		pnlLeft = new JPanel();
		pnlLeft.setLayout(new BoxLayout(pnlLeft, BoxLayout.Y_AXIS));
		pnlLeft.setPreferredSize(new Dimension(300, 0));
		pnlLeft.setBackground(new Color(245, 245, 250));
		pnlLeft.setBorder(new EmptyBorder(20, 20, 20, 20));

		lblTenPhim = new JLabel("Phim: " + phimDuocChon.getTenPhim());
		lblTenPhim.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTenPhim.setForeground(new Color(25, 25, 112));

		lblTheLoai = new JLabel("Thể loại: " + phimDuocChon.getTheLoai());
		lblTheLoai.setFont(new Font("Segoe UI", Font.PLAIN, 14));

		// Gắn luôn giá vé lên Giao diện để User nhìn thấy
		lblThoiLuong = new JLabel("Giá vé: " + String.format("%,.0f VNĐ", giaVeHienTai));
		lblThoiLuong.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblThoiLuong.setForeground(new Color(220, 53, 69));

		// --- COMBOBOX CHỌN NGÀY ---
		lblNgayChieu = new JLabel("1. Chọn ngày chiếu:");
		lblNgayChieu.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblNgayChieu.setBorder(new EmptyBorder(20, 0, 5, 0));

		cboNgayChieu = new JComboBox<>();
		cboNgayChieu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		cboNgayChieu.setMaximumSize(new Dimension(250, 35));

		dsNgayChieu = new ArrayList<>();
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		for (int i = 0; i < 7; i++) {
			LocalDate date = LocalDate.now().plusDays(i);
			dsNgayChieu.add(date);
			if (i == 0) {
				cboNgayChieu.addItem("Hôm nay - " + date.format(dateFormatter));
			} else {
				cboNgayChieu.addItem(date.format(dateFormatter));
			}
		}

		// --- COMBOBOX CHỌN PHÒNG ---
		lblPhongChieu = new JLabel("2. Chọn phòng chiếu:");
		lblPhongChieu.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblPhongChieu.setBorder(new EmptyBorder(15, 0, 5, 0));

		cboPhongChieu = new JComboBox<>();
		cboPhongChieu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		cboPhongChieu.setMaximumSize(new Dimension(250, 35));

		dsPhongChieu = phongChieuDao.getAllListPhongChieu();
		if (dsPhongChieu != null) {
			for (PhongChieu pc : dsPhongChieu) {
				cboPhongChieu.addItem(pc.getTenPhong().trim() + " (" + pc.getMaPhong().trim() + ")");
			}
		}

		// --- COMBOBOX CHỌN GIỜ ---
		lblGioChieu = new JLabel("3. Chọn giờ chiếu:");
		lblGioChieu.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblGioChieu.setBorder(new EmptyBorder(15, 0, 5, 0));

		cboGioChieu = new JComboBox<>();
		cboGioChieu.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		cboGioChieu.setMaximumSize(new Dimension(250, 35));
		dsLichChieuDaLoc = new ArrayList<>();

		// --- SỰ KIỆN LỌC GIAO DIỆN ---
		cboNgayChieu.addActionListener(e -> loadDanhSachGioChieu());
		cboPhongChieu.addActionListener(e -> loadDanhSachGioChieu());

		cboGioChieu.addActionListener(e -> {
			int index = cboGioChieu.getSelectedIndex();
			if (index >= 0 && !dsLichChieuDaLoc.isEmpty()) {
				LichChieu lichChieuDuocChon = dsLichChieuDaLoc.get(index);
				loadSoDoGhe(lichChieuDuocChon);
			}
		});

		pnlLeft.add(lblTenPhim);
		pnlLeft.add(Box.createRigidArea(new Dimension(0, 15)));
		pnlLeft.add(lblTheLoai);
		pnlLeft.add(Box.createRigidArea(new Dimension(0, 10)));
		pnlLeft.add(lblThoiLuong);

		pnlLeft.add(lblNgayChieu);
		pnlLeft.add(cboNgayChieu);
		pnlLeft.add(lblPhongChieu);
		pnlLeft.add(cboPhongChieu);
		pnlLeft.add(lblGioChieu);
		pnlLeft.add(cboGioChieu);

		add(pnlLeft, BorderLayout.WEST);

		// ==========================================
		// 3. PANEL Ở GIỮA (Sơ đồ ghế ngồi)
		// ==========================================
		pnlCenter = new JPanel(new BorderLayout());
		pnlCenter.setBackground(Color.WHITE);
		pnlCenter.setBorder(new EmptyBorder(20, 20, 20, 20));

		lblManHinh = new JLabel("MÀN HÌNH CHÍNH", SwingConstants.CENTER);
		lblManHinh.setOpaque(true);
		lblManHinh.setBackground(new Color(220, 224, 230));
		lblManHinh.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblManHinh.setPreferredSize(new Dimension(0, 40));
		pnlCenter.add(lblManHinh, BorderLayout.NORTH);

		pnlGhe = new JPanel();
		pnlGhe.setBackground(Color.WHITE);
		pnlGhe.setBorder(new EmptyBorder(20, 10, 20, 10));

		wrapperGhe = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
		wrapperGhe.setBackground(Color.WHITE);
		wrapperGhe.add(pnlGhe);

		pnlCenter.add(new JScrollPane(wrapperGhe, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), BorderLayout.CENTER);
		add(pnlCenter, BorderLayout.CENTER);

		// ==========================================
		// 4. PANEL BÊN DƯỚI (Thanh toán & Nút bấm)
		// ==========================================
		pnlBottom = new JPanel(new BorderLayout());
		pnlBottom.setBorder(new EmptyBorder(15, 20, 15, 20));
		pnlBottom.setBackground(new Color(240, 245, 250));

		pnlInfo = new JPanel();
		pnlInfo.setLayout(new BoxLayout(pnlInfo, BoxLayout.Y_AXIS));
		pnlInfo.setOpaque(false);

		lblDanhSachGhe = new JLabel("Ghế đã chọn: Trống");
		lblDanhSachGhe.setFont(new Font("Segoe UI", Font.PLAIN, 15));
		lblTongTien = new JLabel("Tổng tiền: 0 VNĐ");
		lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblTongTien.setForeground(new Color(220, 53, 69));

		pnlInfo.add(lblDanhSachGhe);
		pnlInfo.add(Box.createRigidArea(new Dimension(0, 5)));
		pnlInfo.add(lblTongTien);

		pnlBottom.add(pnlInfo, BorderLayout.WEST);

		pnlAction = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
		pnlAction.setOpaque(false);

		btnHuy = new JButton("Hủy / Đóng (ESC)");
		btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnHuy.setPreferredSize(new Dimension(160, 40));
		btnHuy.addActionListener(e -> dispose());

		btnXacNhan = new JButton("Xác nhận & Thanh toán");
		btnXacNhan.setBackground(new Color(13, 110, 253));
		btnXacNhan.setForeground(Color.WHITE);
		btnXacNhan.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnXacNhan.setPreferredSize(new Dimension(200, 40));
		btnXacNhan.setFocusPainted(false);

		pnlAction.add(btnHuy);
		pnlAction.add(btnXacNhan);
		pnlBottom.add(pnlAction, BorderLayout.EAST);

		add(pnlBottom, BorderLayout.SOUTH);

		// Gắn phím ESC
		JRootPane rootPane = this.getRootPane();
		rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
				"closeWindow");
		rootPane.getActionMap().put("closeWindow", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		loadDanhSachGioChieu();

		// sukien
		btnHuy.addActionListener(this);
		btnXacNhan.addActionListener(this);
	}

	private void loadDanhSachGioChieu() {
		if (cboGioChieu == null)
			return;

		cboGioChieu.removeAllItems();
		dsLichChieuDaLoc.clear();
		pnlGhe.removeAll();
		danhSachGheChon.clear();
		tongTien = 0;
		capNhatThongTinThanhToan();

		int indexNgay = cboNgayChieu.getSelectedIndex();
		int indexPhong = cboPhongChieu.getSelectedIndex();
		if (indexNgay < 0 || indexPhong < 0)
			return;

		LocalDate ngayDuocChon = dsNgayChieu.get(indexNgay);
		PhongChieu phongDuocChon = dsPhongChieu.get(indexPhong);

		for (LichChieu lc : dsTatCaLichChieuCuaPhim) {
			boolean khopNgay = lc.getNgayChieu().equals(ngayDuocChon);
			boolean khopPhong = lc.getMaPhong().getMaPhong().trim().equalsIgnoreCase(phongDuocChon.getMaPhong().trim());

			if (khopNgay && khopPhong) {
				dsLichChieuDaLoc.add(lc);
			}
		}

		if (dsLichChieuDaLoc.isEmpty()) {
			cboGioChieu.addItem("Không có suất chiếu");
			cboGioChieu.setEnabled(false);

			JLabel lblEmpty = new JLabel("Phim này chưa có suất chiếu tại phòng này vào ngày đã chọn.");
			lblEmpty.setFont(new Font("Segoe UI", Font.BOLD, 15));
			lblEmpty.setForeground(Color.RED);
			pnlGhe.add(lblEmpty);
		} else {
			cboGioChieu.setEnabled(true);
			DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
			for (LichChieu lc : dsLichChieuDaLoc) {
				cboGioChieu.addItem(lc.getGioBatDau().format(timeFormatter));
			}
			cboGioChieu.setSelectedIndex(0);
		}

		pnlGhe.revalidate();
		pnlGhe.repaint();
		this.revalidate();
		this.repaint();
	}

	private void loadSoDoGhe(LichChieu lc) {
		pnlGhe.removeAll();
		danhSachGheChon.clear();
		tongTien = 0;
		capNhatThongTinThanhToan();

		String maPhongVatLy = lc.getMaPhong().getMaPhong().trim();

		int soCotCuaPhong = 8;
		for (PhongChieu pc : dsPhongChieu) {
			if (pc.getMaPhong().trim().equalsIgnoreCase(maPhongVatLy)) {
				soCotCuaPhong = pc.getSoCot();
				break;
			}
		}

		pnlGhe.setLayout(new GridLayout(0, soCotCuaPhong, 10, 10));

		ArrayList<VePhim> dsVeTheoLich = vePhimDao.layDanhSachVeTheoLichChieu(lc);
		if (dsVeTheoLich == null || dsVeTheoLich.isEmpty()) {
			JLabel lblEmpty = new JLabel("Lỗi: Không tìm thấy dữ liệu vé cho lịch chiếu " + lc.getMaLichChieu());
			lblEmpty.setFont(new Font("Segoe UI", Font.BOLD, 15));
			lblEmpty.setForeground(Color.RED);
			pnlGhe.add(lblEmpty);
		} else {
			ArrayList<Ghe> dsGhe = gheDao.getDSGheTheoPhong(maPhongVatLy);
			ArrayList<String> maGheDaRender = new ArrayList<>();
			for (VePhim ve : dsVeTheoLich) {
				if (ve == null || ve.getMaGhe() == null || ve.getMaGhe().getMaGhe() == null) {
					continue;
				}

				String maGhe = ve.getMaGhe().getMaGhe().trim();
				if (maGheDaRender.contains(maGhe)) {
					continue;
				}
				maGheDaRender.add(maGhe);

				Ghe ghe = null;
				if (dsGhe != null) {
					for (Ghe g : dsGhe) {
						if (g != null && g.getMaGhe() != null && g.getMaGhe().trim().equals(maGhe)) {
							ghe = g;
							break;
						}
					}
				}
				if (ghe == null) {
					ghe = new Ghe(maGhe);
				}
				final Ghe gheDuocGan = ghe;
				String tenGhe = taoTenHienThiGhe(gheDuocGan);
				JToggleButton btnGhe = new JToggleButton(tenGhe);
				btnGhe.setFont(new Font("Segoe UI", Font.BOLD, 13));
				btnGhe.setCursor(new Cursor(Cursor.HAND_CURSOR));
				btnGhe.setFocusPainted(false);
				btnGhe.setPreferredSize(new Dimension(65, 55));

				if (laVeDaDat(ve)) {
					btnGhe.setBackground(C_DA_DAT);
					btnGhe.setForeground(Color.WHITE);
					btnGhe.setEnabled(false);
				} else {
					btnGhe.setBackground(C_TRONG);
					btnGhe.setForeground(Color.WHITE);
				}

				btnGhe.addActionListener(e -> {
					if (btnGhe.isSelected()) {
						btnGhe.setBackground(C_DANG_CHON);
						btnGhe.setForeground(Color.BLACK);
						danhSachGheChon.add(gheDuocGan);

						tongTien += giaVeHienTai;
					} else {
						btnGhe.setBackground(C_TRONG);
						btnGhe.setForeground(Color.WHITE);
						danhSachGheChon.remove(gheDuocGan);

						tongTien -= giaVeHienTai;
					}
					capNhatThongTinThanhToan();
				});

				pnlGhe.add(btnGhe);
			}
		}

		pnlGhe.revalidate();
		pnlGhe.repaint();
		this.revalidate();
		this.repaint();
	}

	private boolean laVeDaDat(VePhim ve) {
		if (ve == null || ve.getMaDon() == null) {
			return false;
		}
		String maDon = ve.getMaDon().getMaDon();
		return maDon != null && !maDon.trim().isEmpty();
	}

	private String taoTenHienThiGhe(Ghe ghe) {
		if (ghe == null) {
			return "";
		}
		if (ghe.getHang() != null && !ghe.getHang().trim().isEmpty() && ghe.getSoGhe() > 0) {
			return ghe.getHang().trim() + ghe.getSoGhe();
		}
		return ghe.getMaGhe() != null ? ghe.getMaGhe().trim() : "";
	}

	private void capNhatThongTinThanhToan() {
		if (danhSachGheChon.isEmpty()) {
			lblDanhSachGhe.setText("Ghế đã chọn: Trống");
		} else {
			ArrayList<String> tenCacGhe = new ArrayList<>();
			for (Ghe g : danhSachGheChon) {
				tenCacGhe.add(taoTenHienThiGhe(g));
			}
			lblDanhSachGhe.setText("Ghế đã chọn: " + String.join(", ", tenCacGhe));
		}
		lblTongTien.setText("Tổng tiền: " + String.format("%,.0f", tongTien) + " VNĐ");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();

		if (o == btnHuy) {
			dispose(); 
		} else if (o == btnXacNhan) {
			if (danhSachGheChon.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn ít nhất 1 ghế!", "Cảnh báo",
						JOptionPane.WARNING_MESSAGE);
			} else {
				int index = cboGioChieu.getSelectedIndex();
				if (index >= 0 && !dsLichChieuDaLoc.isEmpty()) {
					LichChieu lichChieuHienTai = dsLichChieuDaLoc.get(index);
					ThanhToan_GUI frmThanhToan = new ThanhToan_GUI(lichChieuHienTai, danhSachGheChon, tongTien,null);
					frmThanhToan.setVisible(true);
					dispose();
				}
			}
		}
	}
}