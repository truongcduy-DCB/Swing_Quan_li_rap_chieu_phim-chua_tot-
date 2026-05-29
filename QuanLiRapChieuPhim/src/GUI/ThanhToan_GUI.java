package GUI;

import Entity.DonDatVe;
import Entity.Ghe;
import Entity.HoaDon;
import Entity.KhachHang;
import Entity.KhuyenMai;
import Entity.LichChieu;
import Entity.NhanVien;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import DAO.DonDatVe_DAO;
import DAO.HoaDon_DAO;
import DAO.KhachHang_DAO;
import DAO.NhanVien_DAO;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ThanhToan_GUI extends JFrame implements ActionListener {

	private DonDatVe_DAO DonDatVeDAO = new DonDatVe_DAO();
	private HoaDon_DAO HoaDonDAO = new HoaDon_DAO();

	private LichChieu lichChieu;
	private ArrayList<Ghe> dsGheChon;
	private double tongTienBanDau;
	private double soTienGiam = 0;
	private double thanhTien = 0;
	private KhuyenMai khuyenmai;

	private JTextField txtMaKH;
	private JTextField txtTenKH;
	private JTextField txtSDT;
	private JTextField txtNgaySinh;
	private JTextField txtMaHoaDon;
	private JTextField txtTenNhanVien;

	private JButton btnTimKH;
	private JButton btnChonKM;
	private JButton btnXacNhan;
	private JButton btnHuy;

	private JLabel lblTongTien;
	private JLabel lblSoTienGiam;
	private JLabel lblThanhTien;
	private JLabel lblTenKhuyenMai;

	public ThanhToan_GUI(LichChieu lichChieu, ArrayList<Ghe> dsGheChon, double tongTienBanDau, KhuyenMai km) {
		this.lichChieu = lichChieu;
		this.dsGheChon = dsGheChon;
		this.tongTienBanDau = tongTienBanDau;
		this.thanhTien = tongTienBanDau;
		this.khuyenmai = km;
		setTitle("Thanh Toán & Khách Hàng");
		setSize(560, 760);
		setMinimumSize(new Dimension(560, 760));
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));
		getContentPane().setBackground(Color.WHITE);
		JPanel pnlKhachHang = new JPanel();
		pnlKhachHang.setLayout(new BoxLayout(pnlKhachHang, BoxLayout.Y_AXIS));
		pnlKhachHang.setBackground(Color.WHITE);
		pnlKhachHang.setPreferredSize(new Dimension(540, 360));
		pnlKhachHang.setBorder(
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Thông Tin Khách Hàng",
						TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), Color.BLUE));
		Dimension labelSize = new Dimension(100, 30);
		JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row1.setBackground(Color.WHITE);
		JLabel lblMaHoaDon = new JLabel("Mã đơn đặt:");
		lblMaHoaDon.setPreferredSize(labelSize);
		txtMaHoaDon = new JTextField();
		txtMaHoaDon.setPreferredSize(new Dimension(180, 30));
		btnTimKH = new JButton("Tìm khách hàng");
		btnTimKH.setBackground(new Color(23, 162, 184));
		btnTimKH.setForeground(Color.WHITE);
		row1.add(lblMaHoaDon);
		row1.add(txtMaHoaDon);
		pnlKhachHang.add(row1);
		JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row2.setBackground(Color.WHITE);
		JLabel lblTenNhanVien = new JLabel("Tên NV:");
		lblTenNhanVien.setPreferredSize(labelSize);
		txtTenNhanVien = new JTextField();
		txtTenNhanVien.setPreferredSize(new Dimension(250, 30));
		row2.add(lblTenNhanVien);
		row2.add(txtTenNhanVien);
		pnlKhachHang.add(row2);
		JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row3.setBackground(Color.WHITE);
		JLabel lblSDT = new JLabel("Số điện thoại:");
		lblSDT.setPreferredSize(labelSize);
		txtSDT = new JTextField(15);
		row3.add(lblSDT);
		row3.add(txtSDT);
		row3.add(btnTimKH);
		pnlKhachHang.add(row3);
		JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row4.setBackground(Color.WHITE);
		JLabel lblMaKH = new JLabel("Mã KH:");
		lblMaKH.setPreferredSize(labelSize);
		txtMaKH = new JTextField();
		txtMaKH.setPreferredSize(new Dimension(250, 30));
		txtMaKH.setEditable(false);
		txtMaKH.setText(new KhachHang_DAO().phatSinhMaKHMoi());
		row4.add(lblMaKH);
		row4.add(txtMaKH);
		pnlKhachHang.add(row4);
		JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row5.setBackground(Color.WHITE);
		JLabel lblTenKH = new JLabel("Tên KH:");
		lblTenKH.setPreferredSize(labelSize);
		txtTenKH = new JTextField();
		txtTenKH.setPreferredSize(new Dimension(250, 30));
		row5.add(lblTenKH);
		row5.add(txtTenKH);
		pnlKhachHang.add(row5);
		JPanel row6 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		row6.setBackground(Color.WHITE);
		JLabel lblNgaySinh = new JLabel("Ngày sinh:");
		lblNgaySinh.setPreferredSize(labelSize);
		txtNgaySinh = new JTextField();
		txtNgaySinh.setPreferredSize(new Dimension(250, 30));
		row6.add(lblNgaySinh);
		row6.add(txtNgaySinh);
		pnlKhachHang.add(row6);
		add(pnlKhachHang, BorderLayout.NORTH);
		JPanel pnlThanhToan = new JPanel(new GridLayout(4, 2, 10, 15));
		pnlThanhToan.setBackground(Color.WHITE);
		pnlThanhToan.setBorder(new EmptyBorder(20, 20, 20, 20));
		pnlThanhToan.add(new JLabel("Tổng tiền vé ban đầu:"));
		lblTongTien = new JLabel(String.format("%,.0f VNĐ", tongTienBanDau));
		lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 14));
		pnlThanhToan.add(lblTongTien);
		btnChonKM = new JButton("Chọn Khuyến Mãi");
		btnChonKM.setBackground(new Color(255, 193, 7));
		pnlThanhToan.add(btnChonKM);
		lblTenKhuyenMai = new JLabel("Chưa áp dụng");
		lblTenKhuyenMai.setForeground(Color.GRAY);
		pnlThanhToan.add(lblTenKhuyenMai);
		pnlThanhToan.add(new JLabel("Số tiền giảm:"));
		if (km == null) {
			soTienGiam = 0;
		} else if ("FIXED".equals(km.getLoai())) {
			soTienGiam = km.getGiaTri();
		} else {
			soTienGiam = tongTienBanDau * (km.getGiaTri() / 100.0);
		}
		lblSoTienGiam = new JLabel("- " + String.format("%,.0f VNĐ", soTienGiam));
		lblSoTienGiam.setForeground(new Color(40, 167, 69));
		pnlThanhToan.add(lblSoTienGiam);
		pnlThanhToan.add(new JLabel("THÀNH TIỀN:"));
		lblThanhTien = new JLabel();
		lblThanhTien.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblThanhTien.setForeground(Color.RED);
		pnlThanhToan.add(lblThanhTien);
		add(pnlThanhToan, BorderLayout.CENTER);
		capNhatTien();
		JPanel pnlAction = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
		pnlAction.setBackground(new Color(245, 245, 250));
		btnHuy = new JButton("Hủy Bỏ");
		btnHuy.setPreferredSize(new Dimension(120, 40));
		btnXacNhan = new JButton("Hoàn Tất Đặt Vé");
		btnXacNhan.setBackground(new Color(13, 110, 253));
		btnXacNhan.setForeground(Color.WHITE);
		btnXacNhan.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnXacNhan.setPreferredSize(new Dimension(180, 40));
		pnlAction.add(btnHuy);
		pnlAction.add(btnXacNhan);
		add(pnlAction, BorderLayout.SOUTH);
		btnTimKH.addActionListener(this);
		btnChonKM.addActionListener(this);
		btnXacNhan.addActionListener(this);
		btnHuy.addActionListener(this);
	}

	private void capNhatTien() {
		thanhTien = tongTienBanDau - soTienGiam;
		if (thanhTien < 0)
			thanhTien = 0;
		lblSoTienGiam.setText("- " + String.format("%,.0f VNĐ", soTienGiam));
		lblThanhTien.setText(String.format("%,.0f VNĐ", thanhTien));
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnHuy)) {
			dispose();
		} 
		else if(o.equals(btnTimKH)){
			KhachHang kh = new KhachHang_DAO().timKhachHangTheoSDT(txtSDT.getText());
			if(kh!= null) {
				txtMaKH.setText(kh.getMaKhachHang());
				txtNgaySinh.setText(kh.getNgaySinh().toString());
				txtTenKH.setText(kh.getTenKhachHang());
			}else {
				JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng");
			}
		}else if (o.equals(btnXacNhan)) {
		}
			if (txtTenNhanVien.getText().trim().isEmpty() || txtMaHoaDon.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (!txtMaHoaDon.getText().matches("^D[0-9]{3}$")) {
				JOptionPane.showMessageDialog(this, "Mã đơn phải là D + 3 số");
				return;
			}
			String sdt = txtSDT.getText().trim();
			if (!sdt.isEmpty() && !sdt.matches("^0[0-9]{9}$")) {
				JOptionPane.showMessageDialog(this, "Số điện thoại có thể rỗng hoặc là 10 số bắt đầu bằng 0");
				return;
			}
			if (!DonDatVeDAO.kiemTraTrungMa(new DonDatVe(txtMaHoaDon.getText()))) {
				JOptionPane.showMessageDialog(this, "Trùng mã đơn đặt vé");
				return;
			}
			NhanVien nv = new NhanVien_DAO().layNhanVienTheoTen(txtTenNhanVien.getText().trim());
			if (nv == null || nv.getMaNV() == null) {
				JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên: " + txtTenNhanVien.getText(),
						"Lỗi Nhân Viên", JOptionPane.ERROR_MESSAGE);
				return;
			}
			KhachHang kh = null;
			String maKH = txtMaKH.getText().trim();

			if (!maKH.isEmpty()) {
				kh = new KhachHang(maKH);
				kh.setTenKhachHang(txtTenKH.getText().trim());
				kh.setSoDienThoai(sdt);
			} else {
				if (txtTenKH.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(this, "Vui lòng nhập tên khách hàng hoặc tìm khách theo SDT!");
					return;
				}
				kh = new KhachHang("");
				kh.setTenKhachHang(txtTenKH.getText().trim());
				kh.setSoDienThoai(sdt);
				LocalDate ngaySinh = null;
				String nsText = txtNgaySinh.getText().trim();
				if (!nsText.isEmpty()) {
					try {
						ngaySinh = LocalDate.parse(nsText);
					} catch (Exception ex) {
						JOptionPane.showMessageDialog(this,
								"Ngày sinh sai định dạng! Dùng yyyy-MM-dd (vd: 2000-01-31)");
						return;
					}
				}
				kh.setNgaySinh(ngaySinh);
				new KhachHang_DAO().themKhachHang(kh);
			}

			DonDatVe ddv = new DonDatVe(kh, nv, txtMaHoaDon.getText(), LocalDateTime.now(), thanhTien);
			boolean taoDon = DonDatVeDAO.taoDonDatVe(ddv);
			if (!taoDon) {
				JOptionPane.showMessageDialog(this, "Tạo đơn đặt vé thất bại do lỗi CSDL!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			String maHD = "H" + txtMaHoaDon.getText();
			boolean taoHD = HoaDonDAO.createHoaDon(
					new HoaDon(maHD, thanhTien, 0, "Tiền mặt", "Đã thanh toán", LocalDateTime.now(), ddv, khuyenmai));
			if (!taoHD) {
				JOptionPane.showMessageDialog(this, "Tạo hóa đơn thất bại do lỗi CSDL!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			JOptionPane.showMessageDialog(this,
					"Thanh toán thành công!\nTổng hóa đơn: " + String.format("%,.0f VNĐ", thanhTien));
			dispose();
		}
	}
