package GUI;

import DAO.Phim_DAO;
import Entity.Phim;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class QuanLyPhim_GUI extends JPanel implements ActionListener, MouseListener {

	private JTextField txtTimKiem;
	private JButton btnTim, btnThem, btnSua, btnXoa, btnXoaTrang;

	private JTextField txtMaPhim, txtTenPhim, txtThoiLuong, txtNgayKhoiChieu, txtHinhAnh;
	private JComboBox<String> cboTheLoai;
	private JButton btnChonAnh;

	private JTable tblPhim;
	private DefaultTableModel modelPhim;

	private Font fontChu = new Font("Segoe UI", Font.PLAIN, 14);
	private Font fontDam = new Font("Segoe UI", Font.BOLD, 14);

	private Phim_DAO phimDao;

	public QuanLyPhim_GUI() {
		phimDao = new Phim_DAO();

		setLayout(new BorderLayout(10, 10));
		setBackground(new Color(245, 246, 250));

		JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
		pnlTop.setBackground(new Color(245, 246, 250));

		txtTimKiem = new JTextField(20);
		txtTimKiem.setFont(fontChu);
		txtTimKiem.setPreferredSize(new Dimension(200, 35));

		btnTim = taoNut("Tìm", new Color(66, 133, 244));
		btnThem = taoNut("Thêm", new Color(52, 168, 83));
		btnSua = taoNut("Sửa", new Color(251, 188, 5));
		btnXoa = taoNut("Xóa", new Color(234, 67, 53));
		btnXoaTrang = taoNut("Xóa trắng", Color.GRAY);

		pnlTop.add(txtTimKiem);
		pnlTop.add(btnTim);
		pnlTop.add(Box.createHorizontalStrut(30));
		pnlTop.add(btnThem);
		pnlTop.add(btnSua);
		pnlTop.add(btnXoa);
		pnlTop.add(btnXoaTrang);

		JPanel pnlForm = new JPanel(new GridLayout(3, 4, 20, 15));
		pnlForm.setBackground(Color.WHITE);
		pnlForm.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(10, 15, 15, 15),
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Thông tin phim",
						TitledBorder.LEFT, TitledBorder.TOP, fontDam, Color.BLUE)));

		txtMaPhim = new JTextField();
		txtMaPhim.setFont(fontChu);
		txtTenPhim = new JTextField();
		txtTenPhim.setFont(fontChu);

		String[] theLoaiArr = { "Hành động", "Tình cảm", "Hài", "Khoa học viễn tưởng", "Hoạt hình", "Kinh dị",
				"Hình sự", "Anime" };
		cboTheLoai = new JComboBox<>(theLoaiArr);
		cboTheLoai.setFont(fontChu);

		txtThoiLuong = new JTextField();
		txtThoiLuong.setFont(fontChu);
		txtNgayKhoiChieu = new JTextField();
		txtNgayKhoiChieu.setFont(fontChu);
		txtNgayKhoiChieu.setToolTipText("Định dạng: yyyy-MM-dd");

		txtHinhAnh = new JTextField();
		txtHinhAnh.setFont(fontChu);
		txtHinhAnh.setEditable(false);
		btnChonAnh = new JButton("...");
		btnChonAnh.setPreferredSize(new Dimension(40, 30));

		JPanel pnlHinhAnh = new JPanel(new BorderLayout());
		pnlHinhAnh.add(txtHinhAnh, BorderLayout.CENTER);
		pnlHinhAnh.add(btnChonAnh, BorderLayout.EAST);

		pnlForm.add(taoLabel("Mã phim:"));
		pnlForm.add(txtMaPhim);
		pnlForm.add(taoLabel("Tên phim:"));
		pnlForm.add(txtTenPhim);

		pnlForm.add(taoLabel("Thể loại:"));
		pnlForm.add(cboTheLoai);
		pnlForm.add(taoLabel("Thời lượng (phút):"));
		pnlForm.add(txtThoiLuong);

		pnlForm.add(taoLabel("Ngày khởi chiếu:"));
		pnlForm.add(txtNgayKhoiChieu);
		pnlForm.add(taoLabel("Hình ảnh:"));
		pnlForm.add(pnlHinhAnh);

		JPanel pnlFormContainer = new JPanel(new BorderLayout());
		pnlFormContainer.setBackground(Color.WHITE);
		pnlFormContainer.add(pnlForm, BorderLayout.NORTH);

		JPanel pnlNorth = new JPanel(new BorderLayout());
		pnlNorth.setBackground(new Color(245, 246, 250));
		pnlNorth.add(pnlTop, BorderLayout.NORTH);
		pnlNorth.add(pnlFormContainer, BorderLayout.CENTER);

		add(pnlNorth, BorderLayout.NORTH);

		JPanel pnlTable = new JPanel(new BorderLayout());
		pnlTable.setBorder(BorderFactory.createCompoundBorder(new EmptyBorder(0, 15, 15, 15),
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Danh sách phim",
						TitledBorder.LEFT, TitledBorder.TOP, fontDam, Color.BLUE)));

		String[] cols = { "Mã Phim", "Tên Phim", "Thể Loại", "Thời Lượng", "Ngày Khởi Chiếu", "Hình Ảnh" };
		modelPhim = new DefaultTableModel(cols, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblPhim = new JTable(modelPhim);
		tblPhim.setFont(new Font("Segoe UI", Font.PLAIN, 24));
		tblPhim.setRowHeight(35);
		tblPhim.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tblPhim.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));

		tblPhim.getTableHeader().setFont(fontDam);
		tblPhim.getTableHeader().setBackground(new Color(230, 230, 230));

		JScrollPane scrollPane = new JScrollPane(tblPhim);
		pnlTable.add(scrollPane, BorderLayout.CENTER);
		add(pnlTable, BorderLayout.CENTER);

		btnTim.addActionListener(this);
		btnThem.addActionListener(this);
		btnSua.addActionListener(this);
		btnXoa.addActionListener(this);
		btnXoaTrang.addActionListener(this);
		btnChonAnh.addActionListener(this);
		tblPhim.addMouseListener(this);

		loadDataToTable();
	}

	private JButton taoNut(String text, Color bg) {
		JButton btn = new JButton(text);
		btn.setFont(fontDam);
		btn.setBackground(bg);
		btn.setForeground(Color.WHITE);
		btn.setFocusPainted(false);
		btn.setBorderPainted(false);
		btn.setPreferredSize(new Dimension(100, 35));
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		return btn;
	}

	private JLabel taoLabel(String text) {
		JLabel lbl = new JLabel(text);
		lbl.setFont(fontDam);
		return lbl;
	}

	private void loadDataToTable() {
		modelPhim.setRowCount(0);
		ArrayList<Phim> list = phimDao.getAllListPhim();
		if (list != null) {
			for (Phim p : list) {
				modelPhim.addRow(new Object[] { p.getMaPhim(), p.getTenPhim(), p.getTheLoai(),
						p.getThoiLuong() + " phút", p.getNgayKhoiChieu(), p.getHinhAnh() });
			}
		}
	}

	private Phim docDuLieuTuForm() {
		String maPhim = txtMaPhim.getText().trim();
		String tenPhim = txtTenPhim.getText().trim();
		String theLoai = cboTheLoai.getSelectedItem().toString();
		String thoiLuongStr = txtThoiLuong.getText().trim();
		String ngayStr = txtNgayKhoiChieu.getText().trim();
		String hinhAnh = txtHinhAnh.getText().trim();

		if (maPhim.isEmpty() || tenPhim.isEmpty() || thoiLuongStr.isEmpty() || ngayStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin bắt buộc!");
			return null;
		}

		int thoiLuong = 0;
		try {
			thoiLuong = Integer.parseInt(thoiLuongStr);
			if (thoiLuong <= 0)
				throw new Exception();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Thời lượng phải là một số nguyên lớn hơn 0!");
			return null;
		}

		LocalDate ngayKhoiChieu = null;
		try {
			ngayKhoiChieu = LocalDate.parse(ngayStr);
		} catch (DateTimeParseException e) {
			JOptionPane.showMessageDialog(this,
					"Ngày khởi chiếu không hợp lệ! Định dạng chuẩn: yyyy-MM-dd (VD: 2026-05-01)");
			return null;
		}

		return new Phim(maPhim, tenPhim, theLoai, thoiLuong, ngayKhoiChieu, hinhAnh);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();

		if (o.equals(btnChonAnh)) {
			JFileChooser fileChooser = new JFileChooser();
			fileChooser.setDialogTitle("Chọn hình ảnh phim");
			fileChooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

			int result = fileChooser.showOpenDialog(this);
			if (result == JFileChooser.APPROVE_OPTION) {
				File selectedFile = fileChooser.getSelectedFile();

				String path = selectedFile.getAbsolutePath();
				String projectPath = System.getProperty("user.dir");
				if (path.startsWith(projectPath)) {
					path = path.substring(projectPath.length() + 1).replace("\\", "/");
				}

				txtHinhAnh.setText(path);
			}
		} else if (o.equals(btnXoaTrang)) {
			txtMaPhim.setText("");
			txtMaPhim.setEditable(true);
			txtTenPhim.setText("");
			txtThoiLuong.setText("");
			txtNgayKhoiChieu.setText("");
			txtHinhAnh.setText("");
			cboTheLoai.setSelectedIndex(0);
			txtTimKiem.setText("");
			tblPhim.clearSelection();
			loadDataToTable();
		} else if (o.equals(btnThem)) {
			Phim p = docDuLieuTuForm();
			if (p != null) {
				if (phimDao.themPhim(p)) {
					JOptionPane.showMessageDialog(this, "Thêm phim thành công!");
					btnXoaTrang.doClick();
				} else {
					JOptionPane.showMessageDialog(this, "Lỗi: Trùng mã phim hoặc dữ liệu không hợp lệ!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		} else if (o.equals(btnSua)) {
			if (tblPhim.getSelectedRow() == -1) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phim cần sửa trên bảng!");
				return;
			}
			Phim p = docDuLieuTuForm();
			if (p != null) {
				if (phimDao.suaPhim(p)) {
					JOptionPane.showMessageDialog(this, "Cập nhật phim thành công!");
					loadDataToTable();
				} else {
					JOptionPane.showMessageDialog(this, "Lỗi hệ thống khi cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				}
			}
		} else if (o.equals(btnXoa)) {
			int row = tblPhim.getSelectedRow();
			if (row >= 0) {
				String maPhim = modelPhim.getValueAt(row, 0).toString();
				int ans = JOptionPane.showConfirmDialog(this,
						"Xóa phim này sẽ xóa luôn các Lịch chiếu và Vé liên quan.\nTiếp tục xóa?", "Cảnh báo nguy hiểm",
						JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
				if (ans == JOptionPane.YES_OPTION) {
					if (phimDao.xoaPhim(maPhim)) {
						JOptionPane.showMessageDialog(this, "Đã xóa thành công!");
						btnXoaTrang.doClick();
					} else {
						JOptionPane.showMessageDialog(this, "Không thể xóa phim này!", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			} else {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phim cần xóa!");
			}
		} else if (o.equals(btnTim)) {
			String tuKhoa = txtTimKiem.getText().trim();
			if (tuKhoa.isEmpty()) {
				loadDataToTable();
			} else {
				ArrayList<Phim> listTimKiem = phimDao.timKiemPhimTheoTen(tuKhoa);
				modelPhim.setRowCount(0);
				for (Phim p : listTimKiem) {
					modelPhim.addRow(new Object[] { p.getMaPhim(), p.getTenPhim(), p.getTheLoai(),
							p.getThoiLuong() + " phút", p.getNgayKhoiChieu(), p.getHinhAnh() });
				}
				if (listTimKiem.isEmpty()) {
					JOptionPane.showMessageDialog(this, "Không tìm thấy phim nào phù hợp!");
				}
			}
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		int row = tblPhim.getSelectedRow();
		if (row >= 0) {
			txtMaPhim.setText(modelPhim.getValueAt(row, 0).toString());
			txtMaPhim.setEditable(false);

			txtTenPhim.setText(modelPhim.getValueAt(row, 1).toString());
			cboTheLoai.setSelectedItem(modelPhim.getValueAt(row, 2).toString());

			String thoiLuongStr = modelPhim.getValueAt(row, 3).toString().replace(" phút", "");
			txtThoiLuong.setText(thoiLuongStr);

			txtNgayKhoiChieu.setText(modelPhim.getValueAt(row, 4).toString());

			Object hinhAnh = modelPhim.getValueAt(row, 5);
			txtHinhAnh.setText(hinhAnh != null ? hinhAnh.toString() : "");
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}
}