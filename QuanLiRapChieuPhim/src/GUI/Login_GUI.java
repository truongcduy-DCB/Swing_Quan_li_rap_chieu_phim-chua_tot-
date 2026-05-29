package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.Timer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import connectDB.ConnectDB;
import DAO.TaiKhoan_DAO;
import Entity.TaiKhoan;

public class Login_GUI extends JFrame implements ActionListener, MouseListener {
	private JPanel pNo;
	private JLabel logo;
	private JPanel pCen;
	private JPanel p;
	private Box box;
	private Box b1;
	private Box b2;
	private Box b3;
	private Box b4;
	private Box b5;
	private Box b6;
	private JTextField tenTxt;
	private JPasswordField mkTxt;
	private JButton dnBtn;
	private JLabel userIcon;
	private JLabel lockIcon;
	private JPanel userPanel;
	private JPanel passPanel;
	private JLabel tenLb;
	private JLabel mkLb;
	private JLabel title;
	private TaiKhoan_DAO taiKhoang_dao;
	private JLabel loiLb;
	private Box b;
	private JPanel loiPanel;
	private Timer t;
	private TaiKhoan tk;
	public Login_GUI() {
		ConnectDB.getInstance().connect();
		taiKhoang_dao = new TaiKhoan_DAO();
		setTitle("Login");

		pNo = new JPanel(new BorderLayout());
		pNo.setBackground(new Color(52, 73, 94));
		logo = new JLabel(loadIcon("/icons/logo.png", 220, 160));
		logo.setHorizontalAlignment(JLabel.CENTER);
		pNo.add(logo, BorderLayout.CENTER);
		pNo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(128, 140, 151)));
		add(pNo, BorderLayout.NORTH);

		pCen = new JPanel(new BorderLayout());
		pCen.setBackground(new Color(52, 73, 94));
		p = new JPanel();
		p.setBackground(new Color(52, 73, 94));
		title = new JLabel("LOGIN");
		title.setFont(new Font("Segoe UI", Font.BOLD, 48));
		title.setForeground(new Color(230, 230, 230));
		p.add(title);
//		p.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(128, 140, 151)));
		pCen.add(p, BorderLayout.NORTH);
		box = Box.createVerticalBox();
		box.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

		b = Box.createHorizontalBox();
		loiPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		loiPanel.setOpaque(false);
//		loiPanel.setBackground(new Color(52, 73, 94));
		loiLb = new JLabel(" ");
		loiLb.setFont(new Font("Segoe UI", Font.PLAIN, 26));
		loiLb.setForeground(new Color(231, 76, 60));
//		loiLb.setHorizontalAlignment(JLabel.CENTER);
		loiPanel.add(loiLb);
		b.add(loiPanel);

		b1 = Box.createHorizontalBox();
		tenLb = new JLabel("Tên đăng nhập");
		tenLb.setFont(new Font("Segoe UI", Font.BOLD, 16));
		tenLb.setForeground(Color.WHITE);
		b1.add(tenLb);
		b2 = Box.createHorizontalBox();

		userPanel = new JPanel(new BorderLayout());
		userPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		userPanel.setBackground(Color.WHITE);
		userIcon = new JLabel(loadIcon("/icons/user.png", 24, 24));
		userIcon.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
		tenTxt = new JTextField();
		tenTxt.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		tenTxt.setBorder(null);
		userPanel.add(userIcon, BorderLayout.WEST);
		userPanel.add(tenTxt, BorderLayout.CENTER);
		b2.add(userPanel);
		b3 = Box.createHorizontalBox();
		mkLb = new JLabel("Mật khẩu");
		mkLb.setFont(new Font("Segoe UI", Font.BOLD, 16));
		mkLb.setForeground(Color.WHITE);
		b3.add(mkLb);
		b4 = Box.createHorizontalBox();

		passPanel = new JPanel(new BorderLayout());
		passPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		passPanel.setBackground(Color.WHITE);
		lockIcon = new JLabel(loadIcon("/icons/lock.png", 24, 24));
		lockIcon.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
		mkTxt = new JPasswordField();
		mkTxt.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		mkTxt.setBorder(null);
		passPanel.add(lockIcon, BorderLayout.WEST);
		passPanel.add(mkTxt, BorderLayout.CENTER);
		b4.add(passPanel);
		b5 = Box.createHorizontalBox();
		dnBtn = new JButton("Đăng nhập");
		dnBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
		dnBtn.setForeground(Color.WHITE);
		dnBtn.setBackground(new Color(76, 175, 80));
		dnBtn.setFocusPainted(false);
		dnBtn.setBorderPainted(false);
		dnBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		dnBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
		b5.add(dnBtn);
		b6 = Box.createHorizontalBox();

		b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 37));
		b1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
		b2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		b3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
		b4.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		b5.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
		b6.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

		b.setAlignmentX(LEFT_ALIGNMENT);
		b1.setAlignmentX(LEFT_ALIGNMENT);
		b2.setAlignmentX(LEFT_ALIGNMENT);
		b3.setAlignmentX(LEFT_ALIGNMENT);
		b4.setAlignmentX(LEFT_ALIGNMENT);
		b5.setAlignmentX(LEFT_ALIGNMENT);
		b6.setAlignmentX(LEFT_ALIGNMENT);
		box.add(Box.createVerticalStrut(5));
		box.add(b);
		box.add(Box.createVerticalStrut(20));
		box.add(b1);
		box.add(Box.createVerticalStrut(8));
		box.add(b2);
		box.add(Box.createVerticalStrut(15));
		box.add(b3);
		box.add(Box.createVerticalStrut(8));
		box.add(b4);
		box.add(Box.createVerticalStrut(20));
		box.add(b5);
		box.add(Box.createVerticalStrut(15));
		box.add(b6);
		pCen.add(box, BorderLayout.CENTER);
		add(pCen, BorderLayout.CENTER);
		tenTxt.addActionListener(e -> mkTxt.requestFocus());
		mkTxt.addActionListener(e -> dnBtn.doClick());
		dnBtn.addActionListener(this);

		setSize(600, 650);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	}

	private ImageIcon loadIcon(String path, int w, int h) {
		ImageIcon icon = new ImageIcon(getClass().getResource(path));
		Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
		return new ImageIcon(img);
	}

	public static void main(String[] args) {
		new Login_GUI().setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == dnBtn) {
			if (validateLogin()) {
				checkLogin();
			}
		}

	}

	private boolean validateLogin() {
		userPanel.setBorder(null);
		tenLb.setForeground(Color.WHITE);
		passPanel.setBorder(null);
		mkLb.setForeground(Color.WHITE);
		loiLb.setText("");

		String user = tenTxt.getText().trim();
		String pwd = new String(mkTxt.getPassword()).trim();

		if (user.isEmpty() && pwd.isEmpty()) {
			userPanel.setBorder(BorderFactory.createLineBorder(new Color(231, 76, 60)));
			tenLb.setForeground(new Color(231, 76, 60));
			passPanel.setBorder(BorderFactory.createLineBorder(new Color(231, 76, 60)));
			mkLb.setForeground(new Color(231, 76, 60));
			tenTxt.requestFocusInWindow();
			return false;
		}

		if (user.isEmpty()) {
			userPanel.setBorder(BorderFactory.createLineBorder(new Color(231, 76, 60)));
			tenLb.setForeground(new Color(231, 76, 60));
			mkTxt.setText("");
			tenTxt.requestFocusInWindow();
			return false;
		}

		if (pwd.isEmpty()) {
			passPanel.setBorder(BorderFactory.createLineBorder(new Color(231, 76, 60)));
			mkLb.setForeground(new Color(231, 76, 60));
			mkTxt.requestFocusInWindow();
			return false;
		}

		return true;
	}

	private void checkLogin() {
		userPanel.setBorder(null);
		tenLb.setForeground(Color.WHITE);
		passPanel.setBorder(null);
		mkLb.setForeground(Color.WHITE);
		loiLb.setText("");
		String user = tenTxt.getText().trim();
		String pass = new String(mkTxt.getPassword()).trim();

		TaiKhoan_DAO dao = new TaiKhoan_DAO();
		 tk = dao.dangNhap(user, pass);

		if (tk != null) {
			showSuccessAndNext(tk.getTenNV());
		} else {
			loiLb.setText("Sai tên đăng nhập hoặc mật khẩu");
			tenTxt.setText("");
			mkTxt.setText("");
			tenTxt.requestFocusInWindow();
		}
	}

	private void showSuccessAndNext(String tenNV) {
		JDialog dialog = new JDialog(this, false);
		dialog.setUndecorated(true);

		JLabel lb = new JLabel("Xin chào " + tenNV, JLabel.CENTER);
		lb.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lb.setForeground(Color.WHITE);
		lb.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
		JPanel panel = new JPanel();
		panel.setBackground(new Color(46, 204, 110));
		panel.add(lb);
		dialog.add(panel);
		dialog.pack();
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);

		t = new Timer(1500, e -> {
			dialog.dispose();
			new TrangChu_GUI(tk).setVisible(true);
			this.dispose();
		});
		t.setRepeats(false);
		t.start();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}
}