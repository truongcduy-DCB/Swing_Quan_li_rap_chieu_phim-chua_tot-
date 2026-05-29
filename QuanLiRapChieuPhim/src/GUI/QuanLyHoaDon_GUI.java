package GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import DAO.ChiTietHoaDon_DAO;
import DAO.HoaDon_DAO;
import Entity.HoaDon;
import Entity.TaiKhoan;

public class QuanLyHoaDon_GUI extends JPanel implements ActionListener {
	private static final Color C_BG = new Color(241, 245, 249);
	private static final Color C_TEXT = new Color(15, 23, 42);
	private static final Color C_GREEN = new Color(29, 158, 117);
	private static final Color C_AMBER = new Color(186, 117, 23);

	JButton btnTaoHoaDon, btnTim, btnReload, btnHuy, btnChiTietHoaDon;
	ArrayList<HoaDon> dshd;

	String[] collums = { "Mã hóa đơn", "Tổng tiền", "Thuế VAT", "Phương thức", "Trạng thái", "Ngày thanh toán",
			"Mã đơn đặt vé", "Mã Khuyến Mãi" };
	DefaultTableModel df = new DefaultTableModel(collums, 0);
	JTable table = new JTable(df);
	JScrollPane sc = new JScrollPane(table);
	JTextField txtTim;
private TaiKhoan taikhoan;
	public QuanLyHoaDon_GUI(TaiKhoan k) {
		this.taikhoan=k;
		setLayout(new BorderLayout());
		setBackground(C_BG);
		setBorder(new EmptyBorder(24, 24, 24, 24));

		JPanel north = new JPanel(new BorderLayout());
		north.setBackground(C_BG);
		north.setPreferredSize(new Dimension(Integer.MAX_VALUE, 55));

		JLabel title = new JLabel("Quản lý hóa đơn");
		title.setFont(new Font("Segoe UI", Font.BOLD, 32));
		title.setForeground(C_TEXT);
		north.add(title, BorderLayout.WEST);

		JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5));
		right.setBackground(C_BG);

		ImageIcon i = new ImageIcon("img/plus.png");
		Image ic = i.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon icon = new ImageIcon(ic);

		btnTaoHoaDon = new JButton("Tạo hóa đơn", icon);
		btnTaoHoaDon.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnTaoHoaDon.setBackground(C_GREEN);
		btnTaoHoaDon.setForeground(Color.WHITE);
		btnTaoHoaDon.setPreferredSize(new Dimension(200, 45));
		btnTaoHoaDon.setFocusPainted(false);
		btnTaoHoaDon.setCursor(new Cursor(Cursor.HAND_CURSOR));

		right.add(btnTaoHoaDon);
		north.add(right, BorderLayout.EAST);

		JPanel center = new JPanel();
		center.setLayout(new BorderLayout());
		center.setBackground(C_BG);

		JPanel centernorth = new JPanel(new BorderLayout());
		centernorth.setBackground(C_BG);
		centernorth.setPreferredSize(new Dimension(Integer.MAX_VALUE, 100));

		JPanel n = new JPanel();
		n.setLayout(new BoxLayout(n, BoxLayout.X_AXIS));
		n.setBackground(C_BG);

		JLabel lblTim = new JLabel("Nhập mã hóa đơn cần tìm: ");
		lblTim.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		n.add(lblTim);

		txtTim = new JTextField(10);
		txtTim.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		txtTim.setPreferredSize(new Dimension(250, 45));
		txtTim.setMaximumSize(new Dimension(250, 45));
		n.add(txtTim);

		ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/glass.png"));
		Image ic1 = i1.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
		ImageIcon icon1 = new ImageIcon(ic1);

		btnTim = new JButton("Tìm", icon1);
		btnTim.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnTim.setForeground(C_TEXT);
		btnTim.setBackground(Color.WHITE);
		btnTim.setPreferredSize(new Dimension(180, 45));
		btnTim.setMaximumSize(new Dimension(180, 45));
		btnTim.setFocusPainted(false);
		btnTim.setCursor(new Cursor(Cursor.HAND_CURSOR));
		n.add(Box.createHorizontalStrut(20));
		n.add(btnTim);
		n.add(Box.createHorizontalStrut(300));

		JPanel c = new JPanel();
		c.setLayout(new BorderLayout());
		c.setBackground(C_BG);
		c.add(Box.createVerticalStrut(10), BorderLayout.NORTH);

		JPanel ps = new JPanel();
		ps.setLayout(new BoxLayout(ps, BoxLayout.X_AXIS));
		ps.setBackground(C_BG);

		ImageIcon i2 = new ImageIcon(getClass().getResource("/icons/reload.png"));
		Image ic2 = i2.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
		ImageIcon icon2 = new ImageIcon(ic2);

		btnReload = new JButton("Tải lại", icon2);
		btnReload.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnReload.setBackground(Color.WHITE);
		btnReload.setForeground(C_TEXT);
		btnReload.setPreferredSize(new Dimension(220, 45));
		btnReload.setFocusPainted(false);
		btnReload.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnChiTietHoaDon = new JButton("Xuất Chi Tiết Hóa Đơn");
		btnChiTietHoaDon.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnChiTietHoaDon.setBackground(new Color(219, 234, 254));
		btnChiTietHoaDon.setForeground(C_TEXT);
		btnChiTietHoaDon.setPreferredSize(new Dimension(260, 45));
		btnChiTietHoaDon.setFocusPainted(false);
		btnChiTietHoaDon.setCursor(new Cursor(Cursor.HAND_CURSOR));

		ps.add(btnReload);
		ps.add(Box.createHorizontalStrut(30));
		ps.add(btnChiTietHoaDon);
		c.add(ps, BorderLayout.WEST);

		ImageIcon i3 = new ImageIcon("img/delete.png");
		Image ic3 = i3.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		ImageIcon icon3 = new ImageIcon(ic3);

		btnHuy = new JButton("Hủy đơn", icon3);
		btnHuy.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnHuy.setBackground(C_AMBER);
		btnHuy.setForeground(Color.WHITE);
		btnHuy.setPreferredSize(new Dimension(180, 45));
		btnHuy.setFocusPainted(false);
		btnHuy.setCursor(new Cursor(Cursor.HAND_CURSOR));
		c.add(btnHuy, BorderLayout.EAST);

		loadHoaDon(df);

		table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
		table.setBackground(Color.WHITE);
		table.setAutoCreateRowSorter(true);
		table.setDefaultEditor(Object.class, null);
		table.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		table.setRowHeight(35);
		table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));

		sc.setBackground(C_BG);
		sc.getViewport().setBackground(C_BG);

		centernorth.add(n, BorderLayout.NORTH);
		centernorth.add(c, BorderLayout.CENTER);
		centernorth.add(Box.createVerticalStrut(10), BorderLayout.SOUTH);

		center.add(centernorth, BorderLayout.NORTH);
		center.add(sc, BorderLayout.CENTER);

		add(north, BorderLayout.NORTH);
		add(center, BorderLayout.CENTER);

		btnTaoHoaDon.addActionListener(this);
		btnTim.addActionListener(this);
		btnReload.addActionListener(this);
		btnHuy.addActionListener(this);
		btnChiTietHoaDon.addActionListener(this);
		txtTim.addActionListener(e -> btnTim.doClick());
	}

	public void loadHoaDon(DefaultTableModel t) {
		ArrayList<HoaDon> ex = new HoaDon_DAO().getDanhSachHoaDon();
		if (ex == null) {
			return;
		}
		for (HoaDon i : ex) {
			String maKM = "";
			if (i.getMaKM() != null) {
				maKM = i.getMaKM().getMaKM();
			}
			String[] collums = { i.getMaHoaDon(), String.format("%,2.0f", i.getTongTien()) + " VND",
					String.format("%,2.0f", i.getThueVAT()) + "%", i.getPhuongThuc(), i.getTrangThai(),
					i.getNgayThanhToan().toString(), i.getMaDon().getMaDon(), maKM };
			t.addRow(collums);
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(btnTaoHoaDon)) {
			new TaoHoaDon_GUI();
		}
		if (o.equals(btnTim)) {
			String s = txtTim.getText();
			table.clearSelection();
			if (checkMa(s)) {
				for (int i = 0; i < df.getRowCount(); i++) {
					if (table.getValueAt(i, 0).equals(s)) {
						table.addRowSelectionInterval(i, i);
					}
				}
				if (table.getSelectedRow() != -1) {
					for (int i = df.getRowCount() - 1; i >= 0; i--) {
						if (table.getSelectedRow() != i) {
							df.removeRow(i);
						}
					}
				}
				if (table.getSelectedRow() == -1) {
					JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn nào");
				}
			}
		}
		if (o.equals(btnReload)) {
			df.setRowCount(0);
			loadHoaDon(df);
		}
		if (o.equals(btnHuy)) {
			int n = table.getSelectedRow();
			if (n == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn muốn xóa");
				return;
			}
			if(df.getValueAt(n, 4).toString().equals("Đã hủy")) {
				JOptionPane.showMessageDialog(this, "Đơn này đã bị hủy!");
				return;
			}
			if (ChronoUnit.MINUTES.between(LocalDateTime.parse(table.getValueAt(n, 5).toString()),
					LocalDateTime.now()) <= 30 || taikhoan.getChucVu().equals("ADMIN")) {
				int k = JOptionPane.showConfirmDialog(this, "Hủy đơn", "Xác nhận hủy hóa đơn",
						JOptionPane.YES_NO_OPTION);
				if (k == JOptionPane.YES_OPTION && taikhoan.getChucVu().equals("Nhân viên")) {
					table.setValueAt("Đã hủy", n, 4);
					new HoaDon_DAO().huyHoaDon(new HoaDon(table.getValueAt(n, 0).toString()));
				}
				else if(k == JOptionPane.YES_OPTION && taikhoan.getChucVu().equals("ADMIN")){
					table.setValueAt("Đã hủy", n, 4);
					new HoaDon_DAO().huyHoaDonADMIN(new HoaDon(table.getValueAt(n, 0).toString()));
				}
			} else {
				JOptionPane.showMessageDialog(this, "Đơn đã quá 30 phút");
			}
		}
		if (o.equals(btnChiTietHoaDon)) {
			int n = table.getSelectedRow();
			if (n == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn muốn xem chi tiết");
			return;
			}
			if(df.getValueAt(n, 4).toString().equals("Đã hủy")) {
				JOptionPane.showMessageDialog(this, "Không thể xem hóa đơn đã huỷ");
				return;
			}
			new ChiTietHoaDon_GUI(new ChiTietHoaDon_DAO().xuatChiTietHoaDon(table.getValueAt(n, 0).toString()));
		}
	}

	public boolean checkMa(String s) {
		if (!(s.length() > 0 && s.matches("^(HD[0-9]{3})$"))) {
			JOptionPane.showMessageDialog(this, "Mã hóa đơn phải theo form: HD + 3 số");
			txtTim.requestFocus();
			return false;
		}
		return true;
	}
}