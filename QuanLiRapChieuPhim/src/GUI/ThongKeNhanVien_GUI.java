package GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import DAO.ThongKe_DAO;
import Entity.ThongKe;

public class ThongKeNhanVien_GUI extends JPanel implements ActionListener {

	private static final Color C_BG = new Color(241, 245, 249);
	private static final Color C_TEXT = new Color(15, 23, 42);
	private static final Color C_WHITE = Color.WHITE;
	private static final Color C_BLUE_LIGHT = new Color(219, 234, 254);
	private static final Color C_GREEN_LIGHT = new Color(220, 252, 231);
	private static final Color C_ORANGE_LIGHT = new Color(255, 237, 213);
	private static final Color C_PURPLE_LIGHT = new Color(243, 232, 255);

	JButton btnTimKiem, btnReload, btnXuatExcel;
	JTextField txtTim;
	JComboBox<String> cmbPhong;

	JLabel lblDoanhThu, lblVeBan, lblTopPhim, lblSoPhong;

	String[] colsDoanhThu = { "Tháng", "DoanhThu" };
	DefaultTableModel dfDoanhThu = new DefaultTableModel(colsDoanhThu, 0);
	JTable tblDoanhThu = new JTable(dfDoanhThu);

	String[] colsPhim = { "Tên phim", "Thể loại", "Số suất chiếu", "Tổng số vé", "Vé đã bán" };
	DefaultTableModel dfPhim = new DefaultTableModel(colsPhim, 0);
	JTable tblPhim = new JTable(dfPhim);

	public ThongKeNhanVien_GUI() {
		setLayout(new BorderLayout());
		setBackground(C_BG);
		setBorder(new EmptyBorder(20, 20, 20, 20));

		JPanel north = new JPanel(new BorderLayout());
		north.setBackground(C_BG);

		JLabel title = new JLabel("Thống kê");
		title.setFont(new Font("Segoe UI", Font.BOLD, 32));
		north.add(title, BorderLayout.WEST);

		JPanel filter = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		filter.setBackground(C_BG);

		JLabel lblHint = new JLabel("Nhập tên phim cần xem thống kê:");
		lblHint.setFont(new Font("Segoe UI", Font.PLAIN, 20));

		txtTim = new JTextField(15);
		txtTim.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		txtTim.setPreferredSize(new Dimension(250, 45));

		btnTimKiem = new JButton("Tìm");
		btnTimKiem.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnTimKiem.setBackground(C_WHITE);
		btnTimKiem.setForeground(C_TEXT);
		btnTimKiem.setPreferredSize(new Dimension(160, 45));
		btnTimKiem.setFocusPainted(false);
		btnTimKiem.setCursor(new Cursor(Cursor.HAND_CURSOR));

		btnReload = new JButton("Tải lại");
		btnReload.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnReload.setBackground(C_WHITE);
		btnReload.setForeground(C_TEXT);
		btnReload.setPreferredSize(new Dimension(180, 45));
		btnReload.setFocusPainted(false);
		btnReload.setCursor(new Cursor(Cursor.HAND_CURSOR));

		filter.add(lblHint);
		filter.add(txtTim);
		filter.add(btnTimKiem);
		filter.add(btnReload);
		ImageIcon iconSearch = new ImageIcon(getClass().getResource("/icons/glass.png"));
		Image imgSearch = iconSearch.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);

		btnTimKiem.setIcon(new ImageIcon(imgSearch));
		btnTimKiem.setIconTextGap(8);
		ImageIcon iconReload = new ImageIcon(getClass().getResource("/icons/reload.png"));
		Image imgReload = iconReload.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

		btnReload.setIcon(new ImageIcon(imgReload));
		btnReload.setIconTextGap(8);
		north.add(filter, BorderLayout.EAST);

		JPanel center = new JPanel();
		center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
		center.setBackground(C_BG);

		JPanel kpi = new JPanel(new GridLayout(1, 4, 10, 0));
		kpi.setBackground(C_BG);

		lblDoanhThu = new JLabel("...");
		lblVeBan = new JLabel("...");
		lblTopPhim = new JLabel("...");
		lblSoPhong = new JLabel("...");

		kpi.add(card("Doanh thu tháng này", lblDoanhThu, C_BLUE_LIGHT));
		kpi.add(card("Số vé", lblVeBan, C_GREEN_LIGHT));
		kpi.add(card("Phim hot", lblTopPhim, C_ORANGE_LIGHT));
		kpi.add(card("Số phòng", lblSoPhong, C_PURPLE_LIGHT));

		center.add(kpi);
		center.add(Box.createVerticalStrut(15));
		tblDoanhThu.setDefaultEditor(Object.class, null);
		tblDoanhThu.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		tblDoanhThu.setRowHeight(35);
		tblDoanhThu.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));
		center.add(tableCard("Doanh thu từng tháng", new JScrollPane(tblDoanhThu)));
		center.add(Box.createVerticalStrut(15));
		tblPhim.setDefaultEditor(Object.class, null);
		tblPhim.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		tblPhim.setRowHeight(35);
		tblPhim.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));
		center.add(tableCard("Doanh thu từng phim", new JScrollPane(tblPhim)));

		add(north, BorderLayout.NORTH);
		add(center, BorderLayout.CENTER);

		btnTimKiem.addActionListener(this);
		btnReload.addActionListener(this);
		loadData();
	}

	public void loadData() {
		dfDoanhThu.setRowCount(0);
		dfPhim.setRowCount(0);
		lblDoanhThu.setText(String.format("%,2.0f",
				new ThongKe_DAO().tinhDoanhThuTheoThang(Date.valueOf(LocalDate.now())).getDoanhThu()) + " VND");
		lblVeBan.setText(new ThongKe_DAO().tinhSoVeDaBanTrongThang(Date.valueOf(LocalDate.now())) + " Vé");
		lblTopPhim.setText(new ThongKe_DAO().timPhimHotNhatTrongThang(Date.valueOf(LocalDate.now())));
		lblSoPhong.setText(new ThongKe_DAO().tinhSoPhong() + " Phòng");
		for (int i = 1; i <= 12; i++) {
			dfDoanhThu.addRow(new String[] { i + "",
					String.format("%,2.0f",
							new ThongKe_DAO()
									.tinhDoanhThuTheoThang(Date.valueOf(LocalDate.of(Year.now().getValue(), i, i)))
									.getDoanhThu())
							+ " VND" });
		}
		ArrayList<ThongKe> dstk = new ThongKe_DAO().tinhDoanhThuTheoPhim();
		for (ThongKe i : dstk) {
			dfPhim.addRow(new String[] { i.getPhim().getTenPhim(), i.getPhim().getTheLoai(), i.getSoSuatChieu() + "",
					i.getTongSoVe() + "", i.getSoVeDaBan() + "" });
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o == btnReload) {
			loadData();
		}
		if (o == btnTimKiem) {
			String s = txtTim.getText();
			tblPhim.clearSelection();
			for (int i = 0; i < dfPhim.getRowCount(); i++) {
				if (tblPhim.getValueAt(i, 0).equals(s)) {
					tblPhim.addRowSelectionInterval(i, i);
				}
			}
			if (tblPhim.getSelectedRow() != -1) {
				for (int i1 = dfPhim.getRowCount() - 1; i1 >= 0; i1--) {
					if (tblPhim.getSelectedRow() != i1) {
						dfPhim.removeRow(i1);
					}
				}
			}
			if (tblPhim.getSelectedRow() == -1) {
				JOptionPane.showMessageDialog(this, "Không tìm thấy hóa đơn nào");
			}
		}
	}

	public JPanel card(String title, JLabel value, Color bg) {
		JPanel p = new JPanel();
		p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
		p.setBackground(bg);
		p.setBorder(new EmptyBorder(12, 16, 12, 16));
		JLabel t = new JLabel(title);
		t.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		t.setForeground(new Color(100, 116, 139));
		value.setFont(new Font("Segoe UI", Font.BOLD, 26));
		value.setForeground(new Color(15, 23, 42));
		p.add(t);
		p.add(Box.createVerticalStrut(5));
		p.add(value);
		p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
				new EmptyBorder(12, 16, 12, 16)));
		return p;
	}

	public JPanel tableCard(String title, JScrollPane table) {
		JPanel p = new JPanel(new BorderLayout());
		p.setBackground(C_WHITE);
		p.setBorder(new EmptyBorder(10, 10, 10, 10));
		JLabel t = new JLabel(title);
		t.setFont(new Font("Segoe UI", Font.BOLD, 22));
		p.add(t, BorderLayout.NORTH);
		p.add(table, BorderLayout.CENTER);
		return p;
	}
}