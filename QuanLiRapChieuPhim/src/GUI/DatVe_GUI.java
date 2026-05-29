package GUI;

import javax.swing.*;
import DAO.Phim_DAO;
import Entity.Phim;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.ArrayList;

// 1. Chuyển sang JPanel để dùng CardLayout trong TrangChu_GUI
public class DatVe_GUI extends JPanel implements ActionListener, MouseListener {
	private final Font fontBtn = new Font("Segoe UI", Font.BOLD, 14);
	private final Color colorPrimary = Color.white;
	private final Color colorHeader = new Color(25, 25, 112);
	private JButton btnSearch;
	private JButton btnRefresh;
	private JTextField txtSearch;
	private JPanel panelMain;

	private Phim_DAO phim_dao;

	public DatVe_GUI() {
		phim_dao = new Phim_DAO();
		setBackground(colorPrimary);
		setLayout(new BorderLayout());
		JPanel panelContent = new JPanel(new BorderLayout());
		panelContent.setBackground(colorPrimary);
		JPanel panelTop = new JPanel();
		panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
		panelTop.setBackground(colorPrimary);
		panelTop.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
		JPanel panelSearch = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
		panelSearch.setBackground(colorPrimary);
		panelSearch.setAlignmentX(Component.LEFT_ALIGNMENT);
		txtSearch = new JTextField();
		txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		txtSearch.setPreferredSize(new Dimension(567, 35));
		btnSearch = createButton("Tìm kiếm", fontBtn, new Color(51, 122, 183), Color.white, "glass");
		btnSearch.setPreferredSize(new Dimension(120, 35));
		btnRefresh = createButton("Làm mới", fontBtn, new Color(46, 204, 113), Color.white, "reload");
		btnRefresh.setPreferredSize(new Dimension(120, 35));
		panelSearch.add(txtSearch);
		panelSearch.add(btnSearch);
		panelSearch.add(btnRefresh);
		JLabel lbHeader = new JLabel("Danh sách phim hiện có");
		lbHeader.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lbHeader.setForeground(colorHeader);
		lbHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
		lbHeader.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
		panelTop.add(panelSearch);
		panelTop.add(lbHeader);
		panelContent.add(panelTop, BorderLayout.NORTH);
		panelMain = new JPanel(new GridLayout(0, 5, 20, 20));
		panelMain.setBackground(colorPrimary);
		panelMain.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
		ArrayList<Phim> list = phim_dao.getAllListPhim();
		hienThiDanhSachPhim(list);
		JPanel wrapperPanel = new JPanel(new BorderLayout());
		wrapperPanel.setBackground(colorPrimary);
		wrapperPanel.add(panelMain, BorderLayout.NORTH);
		JScrollPane scrollPane = new JScrollPane(wrapperPanel);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.getVerticalScrollBar().setUnitIncrement(20);
		scrollPane.setBorder(null);
		panelContent.add(scrollPane, BorderLayout.CENTER);
		add(panelContent, BorderLayout.CENTER);
		txtSearch.addActionListener(this);
		btnSearch.addActionListener(this);
		btnRefresh.addActionListener(this);
		btnRefresh.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F5, 0), "refresh");
		btnRefresh.getActionMap().put("refresh", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				btnRefresh.doClick();
			}
		});
	}


	private JButton createButton(String text, Font font, Color bg, Color fg, String icon) {
		JButton btn;
		if (icon == null) {
			btn = new JButton(text);
		} else {
			btn = new JButton(text, loadIcon("/icons/" + icon + ".png", 25, 25));
			btn.setIconTextGap(8);
		}
		btn.setHorizontalAlignment(SwingConstants.LEFT);
		btn.setMargin(new Insets(0, 10, 0, 0));
		btn.setFont(font);
		btn.setForeground(fg);
		btn.setBackground(bg);
		btn.setFocusPainted(false);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		return btn;
	}

	private ImageIcon loadIcon(String path, int w, int h) {
		try {
			ImageIcon icon = new ImageIcon(getClass().getResource(path));
			Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
			return new ImageIcon(img);
		} catch (Exception e) { return null; }
	}

	private JPanel createMovieCard(String title, String genre, int time, String imgPath) {
		JPanel card = new JPanel();
		card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
		card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
		card.setBackground(colorPrimary);

		JLabel lbImage = new JLabel();
		lbImage.setAlignmentX(Component.LEFT_ALIGNMENT);
		lbImage.setPreferredSize(new Dimension(180, 250));
		lbImage.setHorizontalAlignment(SwingConstants.CENTER);
		lbImage.setOpaque(true);
		lbImage.setBackground(new Color(245, 245, 245));
		
		File imgFile = new File(imgPath);
		if (imgFile.exists()) {
			ImageIcon originalIcon = new ImageIcon(imgFile.getAbsolutePath());
			Image scaledImage = originalIcon.getImage().getScaledInstance(200, 250, Image.SCALE_SMOOTH);
			lbImage.setIcon(new ImageIcon(scaledImage));
		} else {
			lbImage.setText("No Image");
		}

		JPanel panelInfo = new JPanel();
		panelInfo.setBackground(colorPrimary);
		panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));

		JLabel lbTitle = new JLabel("<html><body style='width: 140px;'>" + title + "</body></html>");
		lbTitle.setForeground(colorHeader);
		lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

		JLabel lbGenre = new JLabel("Thể loại: " + genre);
		JLabel lbTime = new JLabel("Thời lượng: " + time + " phút");

		panelInfo.add(lbTitle);
		panelInfo.add(lbGenre);
		panelInfo.add(lbTime);

		card.add(lbImage);
		card.add(panelInfo);
		return card;
	}

	private void hienThiDanhSachPhim(ArrayList<Phim> list) {
		panelMain.removeAll();
		for (Phim p : list) {
			JPanel cardPhim = createMovieCard(p.getTenPhim(), p.getTheLoai(), p.getThoiLuong(), p.getHinhAnh());
			cardPhim.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					new ChiTietDatVeGUI(p).setVisible(true);
				}
				@Override
				public void mouseEntered(MouseEvent e) {
					cardPhim.setBackground(new Color(235, 240, 250));
					cardPhim.setCursor(new Cursor(Cursor.HAND_CURSOR));
				}
				@Override
				public void mouseExited(MouseEvent e) {
					cardPhim.setBackground(colorPrimary);
				}
			});
			panelMain.add(cardPhim);
		}
		panelMain.revalidate();
		panelMain.repaint();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object o = e.getSource();
		if (o.equals(txtSearch) || o.equals(btnSearch)) {
			hienThiDanhSachPhim(phim_dao.timKiemPhimTheoTen(txtSearch.getText().trim()));
		} else if (o.equals(btnRefresh)) {
			txtSearch.setText("");
			hienThiDanhSachPhim(phim_dao.getAllListPhim());
		}
	}

	@Override public void mouseClicked(MouseEvent e) {
		
	}
	@Override public void mousePressed(MouseEvent e) {
		
	}
	@Override public void mouseReleased(MouseEvent e) {
		
	}
	@Override public void mouseEntered(MouseEvent e) {
		
	}
	@Override public void mouseExited(MouseEvent e) {
		
	}
}