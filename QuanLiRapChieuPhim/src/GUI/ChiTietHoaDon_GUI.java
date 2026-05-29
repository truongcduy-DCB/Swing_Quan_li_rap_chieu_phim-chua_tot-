package GUI;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Entity.ChiTietHoaDon;
import Entity.HoaDon;
import Entity.VePhim;

public class ChiTietHoaDon_GUI extends JDialog {
	private static final Color C_BG = new Color(241, 245, 249);

	public ChiTietHoaDon_GUI(ChiTietHoaDon e) {
		super();
		setSize(600, 800);
		setBackground(C_BG);
		setLocationRelativeTo(null);
		setBackground(Color.white);
		JPanel p = new JPanel();
		p.setBackground(C_BG);
		p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
		p.add(Box.createVerticalStrut(10));
		JPanel logo = new JPanel();
		logo.setBackground(C_BG);
		ImageIcon icon = new ImageIcon(getClass().getResource("/icons/logo.png"));
		Image img = icon.getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH);
		JLabel lblLogo = new JLabel(new ImageIcon(img));
		logo.add(lblLogo);
		p.add(logo);
		JPanel d = new JPanel();
		d.setBackground(C_BG);
		JLabel ten = new JLabel("HÓA ĐƠN");
		ten.setFont(new Font("Arial", Font.BOLD, 22));
		ten.setForeground(Color.blue);
		d.add(ten);
		p.add(d);
		JPanel hoadon = new JPanel(new GridLayout(6, 2, 0, 10));
		hoadon.setBackground(C_BG);
		hoadon.setBorder(new EmptyBorder(0, 24, 10, 24));
		hoadon.add(createBoldText("Mã đơn:"));
		hoadon.add(createPlainText(e.getHd().getMaHoaDon()));
		hoadon.add(createBoldText("Ngày lập:"));
		hoadon.add(createPlainText(LocalDate.of(e.getHd().getNgayThanhToan().getYear(),
				e.getHd().getNgayThanhToan().getMonth(), e.getHd().getNgayThanhToan().getDayOfMonth()).toString()));
		hoadon.add(createBoldText("Giờ lập:"));
		hoadon.add(createPlainText(LocalTime.of(e.getHd().getNgayThanhToan().getHour(),
				e.getHd().getNgayThanhToan().getMinute(), e.getHd().getNgayThanhToan().getSecond()).toString()));
		hoadon.add(createBoldText("Nhân viên:"));
		hoadon.add(createPlainText(e.getNv().getTenNV()));
		hoadon.add(createBoldText("Khách hàng:"));
		hoadon.add(createPlainText(e.getKh().getTenKhachHang()));
		hoadon.add(createBoldText("Phương thức"));
		hoadon.add(createPlainText(e.getHd().getPhuongThuc()));
		p.add(hoadon);
		JPanel chitietten = new JPanel();
		chitietten.setBackground(C_BG);
		JLabel tenchitiet = new JLabel("CHI TIẾT VÉ");
		tenchitiet.setBackground(C_BG);
		tenchitiet.setFont(new Font("Arial", Font.BOLD, 20));
		chitietten.add(tenchitiet);
		p.add(chitietten);
		JPanel chitietve = new JPanel(new GridLayout(5, 2, 0, 10));
		chitietve.setBorder(new EmptyBorder(0, 24, 10, 24));
		chitietve.setBackground(C_BG);
		chitietve.add(createBoldText("Phim:"));
		chitietve.add(createPlainText(e.getP().getTenPhim()));
		chitietve.add(createBoldText("Phòng chiếu:"));
		chitietve.add(createPlainText(e.getPc().getTenPhong()));
		chitietve.add(createBoldText("Xuất chiếu:"));
		chitietve.add(
				createPlainText(e.getLc().getGioBatDau().toString() + " - " + e.getLc().getNgayChieu().toString()));
		chitietve.add(createBoldText("Số lượng ghế:"));
		chitietve.add(createPlainText(e.getSoLuongVe() + ""));
		chitietve.add(createBoldText("Ghế đã chọn:"));
		chitietve.add(createPlainText(LayTenGheDaChon(e.getDsve())));
		p.add(chitietve);
		JPanel gia = new JPanel();
		gia.setBackground(C_BG);
		JLabel lblgia = new JLabel("THANH TOÁN");
		lblgia.setFont(new Font("Arial", Font.BOLD, 20));
		gia.add(lblgia);
		p.add(gia);
		p.add(createChiTietGia(e.getDsve(), e.getHd()));
		add(p);
		setVisible(true);
	}

	Font f1 = new Font("Arial", Font.BOLD, 20);
	Font f2 = new Font("Arial", Font.PLAIN, 16);

	public JLabel createBoldText(String x) {
		JLabel j = new JLabel(x);
		j.setFont(f1);
		return j;
	}

	public String LayTenGheDaChon(ArrayList<VePhim> dsghe) {
		String s = "";
		for (int i = 0; i < dsghe.size(); i++) {
			if (dsghe.size() - 1 == i) {
				s = s.concat(dsghe.get(i).getMaGhe().getMaGhe());
			} else {
				s = s.concat(dsghe.get(i).getMaGhe().getMaGhe() + ", ");
			}
		}
		return s;
	}

	public JLabel createPlainText(String x) {
		JLabel j = new JLabel(x);
		j.setFont(f2);
		return j;
	}

	public JPanel createChiTietGia(ArrayList<VePhim> dsve, HoaDon e) {
		JPanel p = new JPanel();
		p.setBorder(new EmptyBorder(0, 24, 10, 24));
		p.setBackground(C_BG);
		p.setLayout(new GridLayout(dsve.size() + 3, 2, 0, 10));
		for (int i = 0; i < dsve.size(); i++) {
			p.add(createPlainText("Ghế " + dsve.get(i).getMaGhe().getMaGhe()));
			p.add(createPlainText(String.format("%,2.0f", dsve.get(i).getGiaVe()) + " VND"));
		}
		p.add(createPlainText("Thuế VAT "));
		p.add(createPlainText(String.format("%,2.0f", e.getThueVAT()) + "%"));
		JLabel tongtien = new JLabel("Tổng tiền");
		tongtien.setFont(f1);
		tongtien.setForeground(Color.red);
		JLabel giatri = new JLabel(String.format("%,2.0f", e.getTongTien() * (1 + (e.getThueVAT() / 100))) + " VND");
		giatri.setFont(f1);
		giatri.setForeground(Color.red);
		p.add(tongtien);
		p.add(giatri);
		return p;
	}
}
