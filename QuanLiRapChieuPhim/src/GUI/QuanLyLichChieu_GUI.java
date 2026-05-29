package GUI;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import connectDB.ConnectDB;
import DAO.LichChieu_DAO;
import Entity.LichChieu;
import Entity.Phim;
import Entity.PhongChieu;

public class QuanLyLichChieu_GUI extends JPanel implements ActionListener, MouseListener {

    private static final Color C_BG = new Color(241, 245, 249);
    private static final Color C_TEXT = new Color(15, 23, 42);
    private static final Color C_GREEN = new Color(29, 158, 117);
    private static final Color C_WHITE = Color.WHITE;

    private JTextField maLCTxt, gioBatDauTxt, maPhimTxt, maPhongTxt, timTxt;
    private JDateChooser ngayChieuChooser;

    private JButton themBtn, suaBtn, xoaBtn, taiLaiBtn, timBtn;

    private JTable table;
    private DefaultTableModel model;

    private LichChieu_DAO dao;
    private DateTimeFormatter ttf = DateTimeFormatter.ofPattern("HH:mm:ss");

    public QuanLyLichChieu_GUI() {

        ConnectDB.getInstance().connect();
        dao = new LichChieu_DAO();

        setLayout(new BorderLayout(0, 16));
        setBackground(C_BG);
        setBorder(new EmptyBorder(24, 24, 24, 24));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildBottom(), BorderLayout.SOUTH);

        themBtn.addActionListener(this);
        suaBtn.addActionListener(this);
        xoaBtn.addActionListener(this);
        taiLaiBtn.addActionListener(this);
        timBtn.addActionListener(this);

        table.addMouseListener(this);

        loadData();
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBackground(C_BG);

        JLabel lb = new JLabel("Quản lý lịch chiếu phim");
        lb.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lb.setForeground(C_TEXT);

        p.add(lb);
        return p;
    }

    private JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0, 16));
        p.setBackground(C_BG);

        p.add(buildForm(), BorderLayout.NORTH);
        p.add(buildTable(), BorderLayout.CENTER);

        return p;
    }

    private JPanel buildForm() {

        Font f = new Font("Segoe UI", Font.PLAIN, 18);

        maLCTxt = styledField(f);
        gioBatDauTxt = styledField(f);
        maPhimTxt = styledField(f);
        maPhongTxt = styledField(f);

        ngayChieuChooser = new JDateChooser();
        ngayChieuChooser.setFont(f);
        ngayChieuChooser.setDateFormatString("yyyy-MM-dd");

        JPanel p = new JPanel(new GridLayout(3, 4, 12, 12));
        p.setBackground(C_BG);

        p.add(lbl("Mã LC")); p.add(maLCTxt);
        p.add(lbl("Ngày")); p.add(ngayChieuChooser);
        p.add(lbl("Giờ")); p.add(gioBatDauTxt);
        p.add(lbl("Phim")); p.add(maPhimTxt);
        p.add(lbl("Phòng")); p.add(maPhongTxt);

        return p;
    }

    private JPanel buildBottom() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        p.setBackground(C_BG);

        themBtn = btn("Thêm", C_GREEN);
        suaBtn = btn("Sửa", C_WHITE);
        xoaBtn = btn("Xóa", C_WHITE);
        taiLaiBtn = btn("Tải lại", C_WHITE);
        timBtn = btn("Tìm", C_WHITE);

        timTxt = new JTextField(12);
        timTxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        timTxt.setPreferredSize(new Dimension(160, 38));

        p.add(themBtn);
        p.add(suaBtn);
        p.add(xoaBtn);
        p.add(taiLaiBtn);
        p.add(timTxt);
        p.add(timBtn);

        return p;
    }

    private JScrollPane buildTable() {

        String[] cols = {"Mã", "Ngày", "Giờ", "Mã phim", "Tên phim", "Mã phòng"};

        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(model);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));

        return new JScrollPane(table);
    }

    private JLabel lbl(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l.setForeground(C_TEXT);
        return l;
    }

    private JTextField styledField(Font f) {
        JTextField tf = new JTextField();
        tf.setFont(f);
        return tf;
    }

    private JButton btn(String t, Color bg) {
        JButton b = new JButton(t);
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setPreferredSize(new Dimension(110, 38));
        b.setBackground(bg);
        b.setForeground(bg.equals(C_WHITE) ? C_TEXT : Color.WHITE);
        return b;
    }

    private void loadData() {

        model.setRowCount(0);

        ArrayList<LichChieu> list = dao.getAllListLichChieu();

        for (LichChieu lc : list) {
            model.addRow(new Object[]{
                    lc.getMaLichChieu(),
                    lc.getNgayChieu(),
                    lc.getGioBatDau().format(ttf),
                    lc.getMaPhim().getMaPhim(),
                    lc.getMaPhim().getTenPhim(),
                    lc.getMaPhong().getMaPhong()
            });
        }
    }

  
    private void search(String key) {

        model.setRowCount(0);

        ArrayList<LichChieu> list = dao.getAllListLichChieu();

        for (LichChieu lc : list) {

            if (lc.getMaLichChieu().toLowerCase().contains(key.toLowerCase())
                    || lc.getMaPhim().getMaPhim().toLowerCase().contains(key.toLowerCase())
                    || lc.getMaPhong().getMaPhong().toLowerCase().contains(key.toLowerCase())) {

                model.addRow(new Object[]{
                        lc.getMaLichChieu(),
                        lc.getNgayChieu(),
                        lc.getGioBatDau().format(ttf),
                        lc.getMaPhim().getMaPhim(),
                        lc.getMaPhim().getTenPhim(),
                        lc.getMaPhong().getMaPhong()
                });
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object o = e.getSource();

        if (o == timBtn) {

            String key = timTxt.getText().trim();

            if (key.isEmpty()) {
                loadData();
            } else {
                search(key);
                timTxt.setText("");
            }
        }

        if (o == taiLaiBtn) {
            loadData();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        int r = table.getSelectedRow();

        if (r != -1) {

            maLCTxt.setText(model.getValueAt(r, 0).toString());
            gioBatDauTxt.setText(model.getValueAt(r, 2).toString());
            maPhimTxt.setText(model.getValueAt(r, 3).toString());
            maPhongTxt.setText(model.getValueAt(r, 5).toString());

            try {
                ngayChieuChooser.setDate(
                        java.sql.Date.valueOf(model.getValueAt(r, 1).toString())
                );
            } catch (Exception ex) {
                ngayChieuChooser.setDate(null);
            }
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}