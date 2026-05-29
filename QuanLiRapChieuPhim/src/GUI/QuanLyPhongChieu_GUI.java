package GUI;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import DAO.PhongChieu_DAO;
import Entity.PhongChieu;

public class QuanLyPhongChieu_GUI extends JPanel implements ActionListener, MouseListener {

    private static final Color C_BG    = new Color(241, 245, 249);
    private static final Color C_TEXT  = new Color(15, 23, 42);
    private static final Color C_GREEN = new Color(29, 158, 117);
    private static final Color C_WHITE = Color.WHITE;

    private JTextField maPhongTxt, tenPhongTxt, sucChuaTxt,
                       soHangTxt, soCotTxt, timTxt;

    private JButton themBtn, suaBtn, xoaBtn, taiLaiBtn, timBtn;

    private JTable table;
    private DefaultTableModel model;

    private PhongChieu_DAO dao;

    public QuanLyPhongChieu_GUI() {
        ConnectDB.getInstance().connect();
        dao = new PhongChieu_DAO();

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

        soHangTxt.addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) { tinhSucChua(); }
        });
        soCotTxt.addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) { tinhSucChua(); }
        });

        loadData();
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setBackground(C_BG);
        JLabel title = new JLabel("Quản lý phòng chiếu");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(C_TEXT);
        p.add(title);
        return p;
    }

    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setBackground(C_BG);
        center.add(buildForm(), BorderLayout.NORTH);
        center.add(buildTable(), BorderLayout.CENTER);
        return center;
    }

    private JPanel buildForm() {
        Font lblFont = new Font("Segoe UI", Font.PLAIN, 18);
        Font txtFont = new Font("Segoe UI", Font.PLAIN, 18);

        maPhongTxt  = styledField(txtFont);
        tenPhongTxt = styledField(txtFont);
        sucChuaTxt  = styledField(txtFont);
        sucChuaTxt.setEditable(false);
        sucChuaTxt.setBackground(new Color(230, 234, 240));
        soHangTxt   = styledField(txtFont);
        soCotTxt    = styledField(txtFont);

        JPanel form = new JPanel(new GridLayout(3, 4, 12, 12));
        form.setBackground(C_BG);
        form.setBorder(new EmptyBorder(0, 0, 8, 0));

        form.add(lbl("Mã phòng", lblFont)); form.add(maPhongTxt);
        form.add(lbl("Tên phòng", lblFont)); form.add(tenPhongTxt);

        form.add(lbl("Số hàng", lblFont)); form.add(soHangTxt);
        form.add(lbl("Số cột", lblFont)); form.add(soCotTxt);

        form.add(lbl("Sức chứa", lblFont)); form.add(sucChuaTxt);
        form.add(new JLabel());
        form.add(new JLabel());

        return form;
    }

    private JScrollPane buildTable() {
        String[] cols = {"Mã phòng", "Tên phòng", "Sức chứa", "Số hàng", "Số cột"};
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        table.setRowHeight(35);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));
        table.setGridColor(new Color(220, 224, 230));

        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(0, 320));
        return sp;
    }

    private JPanel buildBottom() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 8));
        p.setBackground(C_BG);

        themBtn   = btn("Thêm", C_GREEN);
        suaBtn    = btn("Sửa", C_WHITE);
        xoaBtn    = btn("Xóa", C_WHITE);
        taiLaiBtn = btn("Tải lại", C_WHITE);
        timBtn    = btn("Tìm", C_WHITE);

        timTxt = new JTextField(14);
        timTxt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        timTxt.setPreferredSize(new Dimension(180, 38));

        p.add(themBtn);
        p.add(suaBtn);
        p.add(xoaBtn);
        p.add(taiLaiBtn);
        p.add(new JLabel("  "));
        p.add(timTxt);
        p.add(timBtn);

        return p;
    }

    private JLabel lbl(String text, Font f) {
        JLabel l = new JLabel(text);
        l.setFont(f);
        l.setForeground(C_TEXT);
        return l;
    }

    private JTextField styledField(Font f) {
        JTextField tf = new JTextField();
        tf.setFont(f);
        return tf;
    }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setPreferredSize(new Dimension(110, 38));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBackground(bg);
        b.setForeground(bg.equals(C_WHITE) ? C_TEXT : Color.WHITE);
        if (bg.equals(C_WHITE))
            b.setBorder(BorderFactory.createLineBorder(new Color(200, 205, 215)));
        return b;
    }

    private void tinhSucChua() {
        try {
            int h = Integer.parseInt(soHangTxt.getText().trim());
            int c = Integer.parseInt(soCotTxt.getText().trim());
            sucChuaTxt.setText(String.valueOf(h * c));
        } catch (Exception e) {
            sucChuaTxt.setText("");
        }
    }

    private void loadData() {
        model.setRowCount(0);
        for (PhongChieu p : dao.getAllListPhongChieu()) {
            model.addRow(new Object[]{
                    p.getMaPhong(),
                    p.getTenPhong(),
                    p.getSucChua(),
                    p.getSoHang(),
                    p.getSoCot()
            });
        }
    }

    private PhongChieu getForm() {
        try {
            String ma = maPhongTxt.getText().trim();
            String ten = tenPhongTxt.getText().trim();
            int soHang = Integer.parseInt(soHangTxt.getText().trim());
            int soCot = Integer.parseInt(soCotTxt.getText().trim());

            if (ma.isEmpty() || ten.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nhập đầy đủ!");
                return null;
            }

            if (soHang <= 0 || soCot <= 0) {
                JOptionPane.showMessageDialog(this, "Số phải > 0!");
                return null;
            }

            int sucChua = soHang * soCot;

            return new PhongChieu(ma, ten, sucChua, soHang, soCot);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Sai định dạng số!");
            return null;
        }
    }

    private void clearForm() {
        maPhongTxt.setText("");
        tenPhongTxt.setText("");
        soHangTxt.setText("");
        soCotTxt.setText("");
        sucChuaTxt.setText("");
        timTxt.setText("");
        table.clearSelection();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == themBtn) {
            PhongChieu p = getForm();
            if (p == null) return;

            if (dao.getPhongChieuTheoMa(p.getMaPhong()) != null) {
                JOptionPane.showMessageDialog(this, "Mã phòng đã tồn tại!");
                return;
            }

            if (dao.create(p)) {
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
            }
        }

        else if (src == suaBtn) {
            int r = table.getSelectedRow();
            if (r == -1) {
                JOptionPane.showMessageDialog(this, "Chọn dòng cần sửa!");
                return;
            }

            PhongChieu p = getForm();
            if (p == null) return;

            if (dao.update(p)) {
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            }
        }

        else if (src == xoaBtn) {
            int r = table.getSelectedRow();
            if (r == -1) {
                JOptionPane.showMessageDialog(this, "Chọn dòng cần xóa!");
                return;
            }

            String ma = model.getValueAt(r, 0).toString();

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Xóa phòng " + ma + "?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.delete(ma)) {
                    loadData();
                    clearForm();
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        else if (src == taiLaiBtn) {
            loadData();
            clearForm();
        }

        else if (src == timBtn) {
            String keyword = timTxt.getText().trim();
            if (keyword.isEmpty()) {
                loadData();
                return;
            }

            model.setRowCount(0);
            PhongChieu p = dao.getPhongChieuTheoMa(keyword);
            if (p != null) {
                model.addRow(new Object[]{
                        p.getMaPhong(), p.getTenPhong(),
                        p.getSucChua(), p.getSoHang(), p.getSoCot()
                });
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy!");
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int r = table.getSelectedRow();
        if (r != -1) {
            maPhongTxt.setText(model.getValueAt(r, 0).toString());
            tenPhongTxt.setText(model.getValueAt(r, 1).toString());
            sucChuaTxt.setText(model.getValueAt(r, 2).toString());
            soHangTxt.setText(model.getValueAt(r, 3).toString());
            soCotTxt.setText(model.getValueAt(r, 4).toString());
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}