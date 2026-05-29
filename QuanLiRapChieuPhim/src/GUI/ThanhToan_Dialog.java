package GUI;

import Entity.Ghe;
import Entity.HoaDon;
import Entity.KhachHang;
import DAO.DonDatVe_DAO;
import DAO.Ghe_DAO;
import DAO.HoaDon_DAO;
import DAO.KhachHang_DAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ThanhToan_Dialog extends JDialog {

	private JTextField txtMaKH, txtSDT, txtTenKH, txtNgaySinh;
	private JComboBox<String> cboPhuongThuc;
	private JButton btnXacNhan, btnHuy;
	private HoaDon_DAO hoaDonDAO;
	private DonDatVe_DAO donDatVeDAO;
	private Ghe_DAO gheDao;
	private KhachHang_DAO khDao;
	private ArrayList<Ghe> dsGheChon;
	private int tongTien;

	public ThanhToan_Dialog(JFrame parent, ArrayList<Ghe> danhSachGheChon, int tongTien) {
		super(parent, "Thông tin khách hàng & Thanh toán", true);
		this.dsGheChon = danhSachGheChon;
		this.tongTien = tongTien;

		gheDao = new Ghe_DAO();
		khDao = new KhachHang_DAO();
		hoaDonDAO = new HoaDon_DAO();
		donDatVeDAO = new DonDatVe_DAO();
		initGUI();
		registerEvents(parent);

		// Mặc định khi mở lên, điền sẵn mã KH mới nhất đề phòng là khách mới
		txtMaKH.setText(khDao.phatSinhMaKHMoi());
	}

	private void initGUI() {
		setSize(500, 480);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		getContentPane().setBackground(Color.WHITE);

		// --- Tiêu đề ---
		JLabel lblTitle = new JLabel("XÁC NHẬN THANH TOÁN", JLabel.CENTER);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitle.setForeground(new Color(25, 25, 112));
		lblTitle.setBorder(new EmptyBorder(15, 0, 15, 0));
		add(lblTitle, BorderLayout.NORTH);

		// --- Form nhập liệu ---
		JPanel pnlForm = new JPanel(new GridLayout(6, 2, 10, 15));
		pnlForm.setBackground(Color.WHITE);
		pnlForm.setBorder(new EmptyBorder(10, 30, 10, 30));

		pnlForm.add(createLabel("Số điện thoại:"));
		txtSDT = createTextField();
		pnlForm.add(txtSDT);

		pnlForm.add(createLabel("Mã khách hàng:"));
		txtMaKH = createTextField();
		pnlForm.add(txtMaKH);

		pnlForm.add(createLabel("Tên khách hàng:"));
		txtTenKH = createTextField();
		pnlForm.add(txtTenKH);

		pnlForm.add(createLabel("Ngày sinh (YYYY-MM-DD):"));
		txtNgaySinh = createTextField();
		pnlForm.add(txtNgaySinh);

		pnlForm.add(createLabel("Phương thức TT:"));
		cboPhuongThuc = new JComboBox<>(new String[] { "Tiền mặt", "Chuyển khoản" });
		cboPhuongThuc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		pnlForm.add(cboPhuongThuc);

		pnlForm.add(new JLabel("Tổng tiền:"));
		JLabel lblPrice = new JLabel(String.format("%,d VNĐ", tongTien));
		lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblPrice.setForeground(Color.RED);
		pnlForm.add(lblPrice);

		add(pnlForm, BorderLayout.CENTER);

		// --- Nút bấm ---
		JPanel pnlAction = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
		pnlAction.setBackground(new Color(240, 245, 250));

		btnHuy = new JButton("Hủy bỏ");
		btnXacNhan = new JButton("Hoàn tất TT");
		btnXacNhan.setBackground(new Color(13, 110, 253));
		btnXacNhan.setForeground(Color.WHITE);

		pnlAction.add(btnHuy);
		pnlAction.add(btnXacNhan);
		add(pnlAction, BorderLayout.SOUTH);
	}

	private void registerEvents(JFrame parent) {
		// 1. Khi nhập xong SĐT và chuyển sang ô khác: Tự động tìm khách quen
		txtSDT.addFocusListener(new java.awt.event.FocusAdapter() {
			@Override
			public void focusLost(java.awt.event.FocusEvent e) {
				String sdt = txtSDT.getText().trim();
				if (!sdt.isEmpty()) {
					KhachHang kh = khDao.timKhachHangTheoSDT(sdt);
					if (kh != null) {
						txtMaKH.setText(kh.getMaKhachHang());
						txtTenKH.setText(kh.getTenKhachHang());
						txtNgaySinh.setText(kh.getNgaySinh() != null ? kh.getNgaySinh().toString() : "");
						txtMaKH.setEditable(false); // Khóa mã nếu là khách cũ
						txtMaKH.setBackground(new Color(245, 245, 245));
					} else {
						// Khách mới: Reset lại để nhập
						txtMaKH.setText(khDao.phatSinhMaKHMoi());
						txtMaKH.setEditable(true);
						txtMaKH.setBackground(Color.WHITE);
					}
				}
			}
		});

		// 2. Nút Hủy
		btnHuy.addActionListener(e -> dispose());

		// 3. Nút Xác nhận
		btnXacNhan.addActionListener(e -> {
			if (xuLyThanhToan(parent)) {
				dispose();
				parent.dispose();
			}
		});
	}

	private boolean xuLyThanhToan(JFrame parent) {
		String maKH = txtMaKH.getText().trim();
		String sdt = txtSDT.getText().trim();
		String tenKH = txtTenKH.getText().trim();
		String ngaySinhStr = txtNgaySinh.getText().trim();

		// Kiểm tra trống
		if (maKH.isEmpty() || sdt.isEmpty() || tenKH.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập đủ Mã KH, Tên và SĐT!");
			return false;
		}

		// Kiểm tra và xử lý Khách hàng
		KhachHang khCheck = khDao.timKhachHangTheoSDT(sdt);
		if (khCheck == null) {
			LocalDate ns = null;
			try {
				if (!ngaySinhStr.isEmpty())
					ns = LocalDate.parse(ngaySinhStr);
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(this, "Ngày sinh không đúng định dạng (YYYY-MM-DD)!");
				return false;
			}

			KhachHang khMoi = new KhachHang(maKH, tenKH, sdt, ns);
			if (!khDao.themKhachHang(khMoi)) {
				JOptionPane.showMessageDialog(this, "Không thể lưu thông tin khách hàng mới!");
				return false;
			}
		}

		// Cập nhật trạng thái Ghế
		boolean successGhe = true;
		for (Ghe g : dsGheChon) {
			if (!gheDao.capNhatTrangThaiGhe(g.getMaGhe(), "Đã đặt")) {
				successGhe = false;
			}
		}

		if (successGhe) {
			JOptionPane.showMessageDialog(this, "Thanh toán thành công cho khách hàng: " + tenKH);

			return true;
		} else {
			JOptionPane.showMessageDialog(this, "Lỗi cập nhật trạng thái ghế!");
			return false;
		}
	}

	// --- Hàm bổ trợ UI ---
	private JLabel createLabel(String text) {
		JLabel label = new JLabel(text);
		label.setFont(new Font("Segoe UI", Font.BOLD, 14));
		return label;
	}

	private JTextField createTextField() {
		JTextField field = new JTextField();
		field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		return field;
	}
}