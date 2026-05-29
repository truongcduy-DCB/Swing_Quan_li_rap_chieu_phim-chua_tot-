package GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import DAO.LichChieu_DAO;
import DAO.ThongKe_DAO;
import DAO.VePhim_DAO;
import Entity.LichChieu;
import Entity.TaiKhoan;

import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

public class TrangChu_GUI extends JFrame {

	private static final Color C_SIDEBAR = new Color(15, 23, 42);
	private static final Color C_ACTIVE = new Color(37, 99, 235);
	private static final Color C_HOVER = new Color(30, 41, 59);
	private static final Color C_TEXT = new Color(148, 163, 184);
	private static final Color C_BG = new Color(241, 245, 249);
	private static final Color C_CARD = new Color(219, 234, 254);
	private static final Color C_DARK_TEXT = new Color(15, 23, 42);

	private JPanel contentArea;
	private CardLayout cardLayout;
	private JPanel activeMenu = null;

	String[] collums = { "Tên phim", "Phòng chiếu", "Giờ chiếu", "Tổng số vé", "Số vé còn lại" };
	private DefaultTableModel df = new DefaultTableModel(collums, 0);
	private JTable tablephim = new JTable(df);
	private JScrollPane sc = new JScrollPane(tablephim);

	private TaiKhoan taikhoan;

	public TrangChu_GUI(TaiKhoan tk) {
		this.taikhoan = tk;
		ConnectDB.getInstance().connect();

		setTitle("Cinema Manager");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		add(Sidebar(), BorderLayout.WEST);
		add(Content(), BorderLayout.CENTER);

		addCard("TrangChu", TrangChu());
		addCard("QuanLyHoaDon", new QuanLyHoaDon_GUI(taikhoan));

		if (tk.getChucVu().equals("Nhân viên")) {
			addCard("ThongKe", new ThongKeNhanVien_GUI());
		} else {
			addCard("ThongKe", new ThongKeNhanVien_GUI());
			addCard("KhuyenMai", new QuanLyKhuyenMai_GUI());
			addCard("QuanLyPhongChieu", new QuanLyPhongChieu_GUI());
			addCard("QuanLyLichChieu", new QuanLyLichChieu_GUI());
			addCard("QuanLyNhanVien", new QuanLyNhanVien_GUI());
			addCard("QuanLyPhim", new QuanLyPhim_GUI());
		}

		cardLayout.show(contentArea, "TrangChu");
	}

	private JPanel Sidebar() {
		JPanel sidebar = new JPanel();
		sidebar.setPreferredSize(new Dimension(420, 0));
		sidebar.setBackground(C_SIDEBAR);
		sidebar.setBorder(new EmptyBorder(24, 0, 24, 0));
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

		JPanel titleJPanel = new JPanel();
		titleJPanel.setBackground(C_SIDEBAR);
		titleJPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

		ImageIcon icon = new ImageIcon(getClass().getResource("/icons/logo.png"));
		Image img = icon.getImage().getScaledInstance(120, 100, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(img));
		titleJPanel.add(lblLogo);

		sidebar.add(titleJPanel);

		sidebar.add(menuItem("Trang chủ", "TrangChu"));
		sidebar.add(menuItem("Thống kê", "ThongKe"));
		sidebar.add(menuItem("Quản lý hóa đơn", "QuanLyHoaDon"));

		if (!taikhoan.getChucVu().equals("Nhân viên")) {
			sidebar.add(menuItem("Khuyến mãi", "KhuyenMai"));
			sidebar.add(menuItem("Quản lý phòng chiếu", "QuanLyPhongChieu"));
			sidebar.add(menuItem("Quản lý lịch chiếu", "QuanLyLichChieu"));
			sidebar.add(menuItem("Quản lý nhân viên", "QuanLyNhanVien"));
			sidebar.add(menuItem("Quản lý phim", "QuanLyPhim"));
		}

		sidebar.add(Box.createVerticalGlue());

		JSeparator sep = new JSeparator();
		sep.setForeground(new Color(44, 55, 74));
		sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
		sidebar.add(sep);

		JPanel profileBox = new JPanel(new BorderLayout(10, 0));
		profileBox.setBackground(new Color(30, 41, 59));
		profileBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
		profileBox.setBorder(new EmptyBorder(12, 16, 12, 16));

		JPanel info = new JPanel();
		info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
		info.setBackground(new Color(30, 41, 59));

		JLabel name = new JLabel(taikhoan.getTenNV());
		name.setForeground(Color.WHITE);
		name.setFont(new Font("Segoe UI", Font.BOLD, 20));

		JLabel role = new JLabel(taikhoan.getChucVu());
		role.setForeground(new Color(100, 116, 139));
		role.setFont(new Font("Segoe UI", Font.PLAIN, 18));

		ImageIcon logoutIcon = new ImageIcon(getClass().getResource("/icons/logout.png"));
		Image logoutImg = logoutIcon.getImage().getScaledInstance(18, 18, Image.SCALE_SMOOTH);

		JLabel logoutLabel = new JLabel("Đăng xuất", new ImageIcon(logoutImg), JLabel.LEFT);
		logoutLabel.setForeground(new Color(239, 68, 68));
		logoutLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		logoutLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

		logoutLabel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				int confirm = JOptionPane.showConfirmDialog(null, "Bạn có muốn đăng xuất không?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirm == JOptionPane.YES_OPTION) {
					new Login_GUI().setVisible(true);
					dispose();
				}
			}

			public void mouseEntered(MouseEvent e) {
				logoutLabel.setForeground(new Color(255, 100, 100));
			}

			public void mouseExited(MouseEvent e) {
				logoutLabel.setForeground(new Color(239, 68, 68));
			}
		});

		info.add(name);
		info.add(role);
		info.add(logoutLabel);

		profileBox.add(info, BorderLayout.CENTER);
		sidebar.add(profileBox);

		return sidebar;
	}

	private JPanel TrangChu() {
		JPanel l = new JPanel();
		l.setBackground(C_BG);
		l.setLayout(new BorderLayout());
		l.setBorder(new EmptyBorder(24, 24, 24, 24));

		JPanel north = new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.setBackground(C_BG);

		JLabel title = new JLabel("Trang chủ");
		title.setFont(new Font("Segoe UI", Font.BOLD, 32));
		title.setForeground(C_DARK_TEXT);

		north.add(title);
		north.add(Box.createVerticalStrut(20));
		l.add(north, BorderLayout.NORTH);

		JPanel center = new JPanel(new GridLayout(1, 2, 20, 10));
		center.setBackground(C_BG);

		center.add(createBox("Doanh thu hôm nay",
				String.format("%,2.0f",
						new ThongKe_DAO().getDoanhThuTheoNgay(null, Date.valueOf(LocalDate.now())).getDoanhThu())
						+ " VND"));

		center.add(createBox("Số vé đã bán hôm nay",
				new VePhim_DAO().demSoVeDaBanVaoNgay(LocalDate.now()) + " vé"));

		JPanel south = new JPanel();
		south.setLayout(new BoxLayout(south, BoxLayout.Y_AXIS));
		south.setBackground(C_BG);

		tablephim.setAutoCreateRowSorter(true);
		tablephim.setBackground(C_CARD);
		tablephim.setEnabled(false);
		tablephim.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		tablephim.setRowHeight(40);
		tablephim.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 26));

		sc.setBackground(C_BG);

		south.add(Box.createVerticalStrut(20));
		south.add(sc);

		l.add(center, BorderLayout.CENTER);
		l.add(south, BorderLayout.SOUTH);

		loadDuLieuVaoBang(df);

		return l;
	}

	private JPanel menuItem(String title, String card) {
		JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
		item.setBackground(C_SIDEBAR);
		item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
		item.setCursor(new Cursor(Cursor.HAND_CURSOR));

		JLabel text = new JLabel(title);
		text.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		text.setForeground(C_TEXT);

		item.add(text);

		item.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				setActive(item);
				cardLayout.show(contentArea, card);
			}

			public void mouseEntered(MouseEvent e) {
				if (item != activeMenu)
					item.setBackground(C_HOVER);
			}

			public void mouseExited(MouseEvent e) {
				if (item != activeMenu)
					item.setBackground(C_SIDEBAR);
			}
		});

		if (activeMenu == null)
			setActive(item);

		return item;
	}

	private void setActive(JPanel item) {
		if (activeMenu != null) {
			activeMenu.setBackground(C_SIDEBAR);
			((JLabel) activeMenu.getComponent(0)).setForeground(C_TEXT);
		}
		activeMenu = item;
		item.setBackground(C_ACTIVE);
		((JLabel) item.getComponent(0)).setForeground(C_CARD);
	}

	private JPanel Content() {
		cardLayout = new CardLayout();
		contentArea = new JPanel(cardLayout);
		contentArea.setBackground(C_BG);
		return contentArea;
	}

	public void addCard(String name, JPanel panel) {
		contentArea.add(panel, name);
	}

	private JPanel createBox(String name, String content) {
		JPanel p = new JPanel(new BorderLayout());
		p.setBackground(C_BG);

		JPanel k = new JPanel();
		k.setBackground(C_CARD);
		k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));
		k.setBorder(new EmptyBorder(20, 24, 20, 24));

		JLabel title = new JLabel(name);
		title.setFont(new Font("Segoe UI", Font.BOLD, 20));
		title.setForeground(Color.gray);

		JLabel con = new JLabel(content);
		con.setFont(new Font("Segoe UI", Font.BOLD, 32));
		con.setForeground(C_DARK_TEXT);

		k.add(title);
		k.add(con);

		p.add(k, BorderLayout.CENTER);

		return p;
	}

	public void loadDuLieuVaoBang(DefaultTableModel d) {
		d.setRowCount(0);
		ArrayList<LichChieu> dslc = new LichChieu_DAO().layDanhSachLichChieuTheoNgay(LocalDate.now());

		if (dslc == null)
			return;

		for (LichChieu i : dslc) {
			int daBan = new ThongKe_DAO().tinhSoVeDaBan(i)[0];
			int tong = new ThongKe_DAO().tinhSoVeDaBan(i)[1];

			d.addRow(new Object[] {
					i.getMaPhim().getTenPhim(),
					i.getMaPhong().getMaPhong(),
					i.getGioBatDau().toString(),
					daBan,
					tong - daBan
			});
		}
	}
}