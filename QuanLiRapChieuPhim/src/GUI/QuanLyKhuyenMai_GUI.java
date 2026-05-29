package GUI;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import connectDB.ConnectDB;
import DAO.KhuyenMai_DAO;
import Entity.KhuyenMai;

public class QuanLyKhuyenMai_GUI extends JPanel implements ActionListener, MouseListener {

    private static final Color C_BG    = new Color(241, 245, 249);
    private static final Color C_TEXT  = new Color(15, 23, 42);
    private static final Color C_GREEN = new Color(29, 158, 117);
    private static final Color C_WHITE = Color.WHITE;

    private JTextField   maTxt, tenTxt, giaTriTxt, timTxt;
    private JComboBox<String> loaiCb;
    private JDateChooser ngayBDChooser, ngayKTChooser;

    private JButton themBtn, suaBtn, xoaBtn, taiLaiBtn, timBtn;

    private JTable table;
    private DefaultTableModel model;

    private KhuyenMai_DAO dao;

    public QuanLyKhuyenMai_GUI() {
        ConnectDB.getInstance().connect();
        dao = new KhuyenMai_DAO();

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
        maTxt.addActionListener(e -> timBtn.doClick());

        loadData();
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setBackground(C_BG);
        JLabel title = new JLabel("Quản lý khuyến mãi");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(C_TEXT);
        p.add(title);
        return p;
    }

    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setBackground(C_BG);
        center.add(buildForm(),  BorderLayout.NORTH);
        center.add(buildTable(), BorderLayout.CENTER);
        return center;
    }

    private JPanel buildForm() {
        Font lblFont = new Font("Segoe UI", Font.PLAIN, 18);
        Font txtFont = new Font("Segoe UI", Font.PLAIN, 18);
        Font calFont = new Font("Segoe UI", Font.PLAIN, 14);

        maTxt = styledField(txtFont);
        tenTxt = styledField(txtFont);
        giaTriTxt = styledField(txtFont);

        loaiCb = new JComboBox<>(new String[]{"PERCENT", "FIXED"});
        loaiCb.setFont(txtFont);
        loaiCb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if ("PERCENT".equals(value)) setText("Phần trăm (%)");
                else if ("FIXED".equals(value))   setText("Tiền mặt (VND)");
                return this;
            }
        });

        ngayBDChooser = new JDateChooser();
        ngayKTChooser = new JDateChooser();
        ngayBDChooser.setFont(calFont);
        ngayKTChooser.setFont(calFont);

        JPanel form = new JPanel(new GridLayout(3, 4, 12, 12));
        form.setBackground(C_BG);
        form.setBorder(new EmptyBorder(0, 0, 8, 0));

        form.add(lbl("Mã KM",lblFont)); form.add(maTxt);
        form.add(lbl("Tên KM",lblFont)); form.add(tenTxt);
        form.add(lbl("Loại",lblFont)); form.add(loaiCb);
        form.add(lbl("Giá trị",lblFont)); form.add(giaTriTxt);
        form.add(lbl("Ngày bắt đầu",lblFont)); form.add(ngayBDChooser);
        form.add(lbl("Ngày kết thúc",lblFont)); form.add(ngayKTChooser);

        return form;
    }

    private JScrollPane buildTable() {
        String[] cols = {"Mã KM", "Tên KM", "Loại", "Giá trị",
                         "Ngày bắt đầu", "Ngày kết thúc", "Trạng thái"};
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

        themBtn = btn("Thêm",C_GREEN);
        suaBtn = btn("Sửa",C_WHITE);
        xoaBtn = btn("Xóa",C_WHITE);
        taiLaiBtn = btn("Tải lại",C_WHITE);
        timBtn = btn("Tìm",C_WHITE);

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

    private void loadData() {
        model.setRowCount(0);
        for (KhuyenMai km : dao.getAllKhuyenMai()) {
            model.addRow(new Object[]{
                    km.getMaKM(),
                    km.getTenKM(),
                    km.getLoai(),
                    km.getGiaTri(),
                    km.getNgayBatDau(),
                    km.getNgayKetThuc(),
                    km.getTrangThai()
            });
        }
    }

    private KhuyenMai getForm() {
        String ma  = maTxt.getText().trim();
        String ten = tenTxt.getText().trim();
        String gt  = giaTriTxt.getText().trim();

        if (ma.isEmpty() || ten.isEmpty() || gt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.",
                    "Thiếu dữ liệu", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (ngayBDChooser.getDate() == null || ngayKTChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày bắt đầu và kết thúc.",
                    "Thiếu ngày", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        try {
            double giaTri = Double.parseDouble(gt);
            if (giaTri <= 0) {
                JOptionPane.showMessageDialog(this, "Giá trị phải lớn hơn 0.",
                        "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            LocalDate bd = ngayBDChooser.getDate()
                    .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalDate kt = ngayKTChooser.getDate()
                    .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

            if (kt.isBefore(bd)) {
                JOptionPane.showMessageDialog(this,
                        "Ngày kết thúc phải sau ngày bắt đầu.",
                        "Ngày không hợp lệ", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            return new KhuyenMai(ma, ten,
                    loaiCb.getSelectedItem().toString(),
                    giaTri, bd, kt);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá trị phải là số.",
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void clearForm() {
        maTxt.setText("");
        tenTxt.setText("");
        giaTriTxt.setText("");
        ngayBDChooser.setDate(null);
        ngayKTChooser.setDate(null);
        loaiCb.setSelectedIndex(0);
        timTxt.setText("");
    }

 
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == themBtn) {

            KhuyenMai km = getForm();
            if (km == null) return;

            // CHECK TRÙNG MÃ
            KhuyenMai check = dao.getKhuyenMaiTheoMa(km.getMaKM());
            if (check != null) {
                JOptionPane.showMessageDialog(this,
                        "Mã khuyến mãi đã tồn tại!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (dao.create(km)) {
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Thêm thành công!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Thêm thất bại!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (src == suaBtn) {

            int r = table.getSelectedRow();
            if (r == -1) {
                JOptionPane.showMessageDialog(this,
                        "Vui lòng chọn dòng cần sửa!");
                return;
            }

            KhuyenMai km = getForm();
            if (km == null) return;

            // CHECK TỒN TẠI
            KhuyenMai check = dao.getKhuyenMaiTheoMa(km.getMaKM());
            if (check == null) {
                JOptionPane.showMessageDialog(this,
                        "Không tìm thấy mã để cập nhật!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (dao.update(km)) {
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Cập nhật thất bại!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (src == xoaBtn) {

            int r = table.getSelectedRow();
            if (r == -1) {
                JOptionPane.showMessageDialog(this,
                        "Vui lòng chọn dòng cần xóa!");
                return;
            }

            String ma = model.getValueAt(r, 0).toString();

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Xác nhận xóa khuyến mãi: " + ma + "?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.delete(ma)) {
                    loadData();
                    clearForm();
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Xóa thất bại!",
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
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

            KhuyenMai km = dao.getKhuyenMaiTheoMa(keyword);

            if (km != null) {
                model.addRow(new Object[]{
                        km.getMaKM(),
                        km.getTenKM(),
                        km.getLoai(),
                        km.getGiaTri(),
                        km.getNgayBatDau(),
                        km.getNgayKetThuc(),
                        km.getTrangThai()
                });
            } else {
                JOptionPane.showMessageDialog(this,
                        "Không tìm thấy mã: " + keyword);
            }
        }
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        int r = table.getSelectedRow();
        if (r == -1) return;

        maTxt.setText(model.getValueAt(r, 0).toString());
        tenTxt.setText(model.getValueAt(r, 1).toString());
        loaiCb.setSelectedItem(model.getValueAt(r, 2).toString()); // "PERCENT"/"FIXED"
        giaTriTxt.setText(model.getValueAt(r, 3).toString());

        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            ngayBDChooser.setDate(sdf.parse(model.getValueAt(r, 4).toString()));
            ngayKTChooser.setDate(sdf.parse(model.getValueAt(r, 5).toString()));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override public void mousePressed(MouseEvent e)  {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e)  {}
    @Override public void mouseExited(MouseEvent e)   {}
}