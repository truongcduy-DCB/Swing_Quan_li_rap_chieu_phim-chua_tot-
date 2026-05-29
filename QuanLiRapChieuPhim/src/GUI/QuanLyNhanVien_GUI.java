package GUI;

import DAO.NhanVien_DAO;
import Entity.NhanVien;
import Entity.TaiKhoan;
import connectDB.ConnectDB;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class QuanLyNhanVien_GUI extends JPanel implements ActionListener, MouseListener {

    private final Font fontBtn = new Font("Segoe UI", Font.BOLD, 14);

    private JTextField txtTimKiem;

    private JButton btnTim;
    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnXoaTrang;
    private JButton btnReload;

    private JTextField txtMaNV;
    private JTextField txtTenNV;
    private JDateChooser dateNgaySinh;
    private JTextField txtSDT;
    private JTextField txtDiaChi;
    private JTextField txtEmail;
    private JTextField txtTenDangNhap;
    private JTextField txtMatKhau;

    private JComboBox<String> cboGioiTinh, cboChucVu;

    private JTable tblNhanVien;
    private DefaultTableModel modelNhanVien;

    private Font fontChu = new Font("Segoe UI", Font.PLAIN, 14);
    private Font fontDam = new Font("Segoe UI", Font.BOLD, 14);

    private NhanVien_DAO nvDao;
    private SimpleDateFormat df;

    public QuanLyNhanVien_GUI() {

        try {
            ConnectDB.getInstance().connect();
        } catch (Exception e) {
            e.printStackTrace();
        }

        nvDao = new NhanVien_DAO();
        df = new SimpleDateFormat("yyyy-MM-dd");

        setLayout(new BorderLayout(10, 10));

        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        pnlTop.setBackground(new Color(245, 246, 250));

        txtTimKiem = new JTextField(20);
        txtTimKiem.setFont(fontChu);
        txtTimKiem.setPreferredSize(new Dimension(200, 35));

        btnTim = new JButton("Tìm");
        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnXoaTrang = new JButton("Xóa trắng");
        btnReload = new JButton("Reload");

        JButton[] btns = {btnTim, btnThem, btnSua, btnXoa, btnXoaTrang, btnReload};
        Color[] colors = {
                Color.WHITE,
                new Color(52, 168, 83),
                new Color(251, 188, 5),
                new Color(234, 67, 53),
                Color.GRAY,
                new Color(66, 133, 244)
        };

        for (int i = 0; i < btns.length; i++) {
            btns[i].setFont(fontBtn);
            btns[i].setForeground(Color.WHITE);
            btns[i].setBackground(colors[i]);
            btns[i].setPreferredSize(new Dimension(120, 35));
        }

        btnTim.setForeground(Color.BLACK);

        pnlTop.add(txtTimKiem);
        pnlTop.add(btnTim);
        pnlTop.add(btnThem);
        pnlTop.add(btnSua);
        pnlTop.add(btnXoa);
        pnlTop.add(btnXoaTrang);
        pnlTop.add(btnReload);

        JPanel pnlForm = new JPanel(new GridLayout(5, 4, 30, 20));
        pnlForm.setBackground(Color.WHITE);
        pnlForm.setPreferredSize(new Dimension(0, 260));

        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(15, 20, 20, 20),
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        "Thông tin nhân viên",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 18),
                        Color.BLUE
                )
        ));

        txtMaNV = new JTextField();
        txtTenNV = new JTextField();
        dateNgaySinh = new JDateChooser();
        dateNgaySinh.setDateFormatString("yyyy-MM-dd");

        txtSDT = new JTextField();
        txtDiaChi = new JTextField();
        txtEmail = new JTextField();
        txtTenDangNhap = new JTextField();
        txtMatKhau = new JTextField();

        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ", "Khác"});
        cboChucVu = new JComboBox<>(new String[]{"Nhân viên", "ADMIN"});

        Font bigFont = new Font("Segoe UI", Font.PLAIN, 16);

        txtMaNV.setFont(bigFont);
        txtTenNV.setFont(bigFont);
        dateNgaySinh.setFont(bigFont);
        txtSDT.setFont(bigFont);
        txtDiaChi.setFont(bigFont);
        txtEmail.setFont(bigFont);
        txtTenDangNhap.setFont(bigFont);
        txtMatKhau.setFont(bigFont);
        cboGioiTinh.setFont(bigFont);
        cboChucVu.setFont(bigFont);

        Dimension size = new Dimension(200, 30);

        txtMaNV.setPreferredSize(size);
        txtTenNV.setPreferredSize(size);
        txtSDT.setPreferredSize(size);
        txtDiaChi.setPreferredSize(size);
        txtEmail.setPreferredSize(size);
        txtTenDangNhap.setPreferredSize(size);
        txtMatKhau.setPreferredSize(size);
        dateNgaySinh.setPreferredSize(size);
        cboGioiTinh.setPreferredSize(size);
        cboChucVu.setPreferredSize(size);

        pnlForm.add(new JLabel("Mã NV")); pnlForm.add(txtMaNV);
        pnlForm.add(new JLabel("Tên NV")); pnlForm.add(txtTenNV);
        pnlForm.add(new JLabel("Giới tính")); pnlForm.add(cboGioiTinh);
        pnlForm.add(new JLabel("Ngày sinh")); pnlForm.add(dateNgaySinh);

        pnlForm.add(new JLabel("SĐT")); pnlForm.add(txtSDT);
        pnlForm.add(new JLabel("Email")); pnlForm.add(txtEmail);
        pnlForm.add(new JLabel("Địa chỉ")); pnlForm.add(txtDiaChi);
        pnlForm.add(new JLabel("Tên đăng nhập")); pnlForm.add(txtTenDangNhap);

        pnlForm.add(new JLabel("Mật khẩu")); pnlForm.add(txtMatKhau);
        pnlForm.add(new JLabel("Chức vụ")); pnlForm.add(cboChucVu);

        JPanel pnlNorth = new JPanel(new BorderLayout());
        pnlNorth.setBackground(new Color(245, 246, 250));
        pnlNorth.add(pnlTop, BorderLayout.NORTH);
        pnlNorth.add(pnlForm, BorderLayout.CENTER);

        add(pnlNorth, BorderLayout.NORTH);

        modelNhanVien = new DefaultTableModel(new String[]{
                "Mã NV", "Tên NV", "Chức vụ", "Giới tính",
                "Ngày sinh", "SĐT", "Địa chỉ", "Email", "Tên đăng nhập"
        }, 0);

        tblNhanVien = new JTable(modelNhanVien);
        tblNhanVien.setRowHeight(35);
        tblNhanVien.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        tblNhanVien.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblNhanVien.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 20));

        JScrollPane sp = new JScrollPane(tblNhanVien);
        add(sp, BorderLayout.CENTER);

        btnTim.addActionListener(this);
        btnThem.addActionListener(this);
        btnSua.addActionListener(this);
        btnXoa.addActionListener(this);
        btnXoaTrang.addActionListener(this);
        btnReload.addActionListener(this);

        tblNhanVien.addMouseListener(this);

        loadDataToTable();
    }

    private void loadDataToTable() {
        modelNhanVien.setRowCount(0);
        ArrayList<NhanVien> list = nvDao.layTatCaNhanVien();

        for (NhanVien nv : list) {
            TaiKhoan tk = nv.getTenDangNhap();
            modelNhanVien.addRow(new Object[]{
                    nv.getMaNV(),
                    nv.getTenNV(),
                    tk.getChucVu(),
                    nv.getGioiTinh(),
                    df.format(nv.getNgaySinh()),
                    nv.getSDT(),
                    nv.getDiaChi(),
                    nv.getEmail(),
                    tk.getTenDangNhap()
            });
        }
    }

    private NhanVien docDuLieuTuForm() {
        try {
            String maNV = txtMaNV.getText().trim();
            String tenNV = txtTenNV.getText().trim();
            String gioiTinh = cboGioiTinh.getSelectedItem().toString();
            java.util.Date ns = dateNgaySinh.getDate();

            String sdt = txtSDT.getText().trim();
            String diaChi = txtDiaChi.getText().trim();
            String email = txtEmail.getText().trim();

            String tenDN = txtTenDangNhap.getText().trim();
            String mk = txtMatKhau.getText().trim();
            String chucVu = cboChucVu.getSelectedItem().toString();

            if (maNV.isEmpty() || tenNV.isEmpty() || ns == null) return null;

            TaiKhoan tk = new TaiKhoan(tenDN, mk, tenNV, chucVu, true);

            return new NhanVien(maNV, tenNV, gioiTinh, ns, sdt, diaChi, email, tk);

        } catch (Exception e) {
            return null;
        }
    }

    public void actionPerformed(ActionEvent e) {

        Object o = e.getSource();

        if (o == btnReload) loadDataToTable();

        if (o == btnThem) {
            NhanVien nv = docDuLieuTuForm();
            if (nv != null) nvDao.themNhanVien(nv);
            loadDataToTable();
        }

        if (o == btnSua) {
            NhanVien nv = docDuLieuTuForm();
            if (nv != null) nvDao.suaNhanVien(nv);
            loadDataToTable();
        }

        if (o == btnXoa) {
            int r = tblNhanVien.getSelectedRow();
            if (r != -1) {
                nvDao.xoaNhanVien(modelNhanVien.getValueAt(r, 0).toString());
                loadDataToTable();
            }
        }

        if (o == btnXoaTrang) {
            txtMaNV.setText("");
            txtTenNV.setText("");
            dateNgaySinh.setDate(null);
            txtSDT.setText("");
            txtDiaChi.setText("");
            txtEmail.setText("");
            txtTenDangNhap.setText("");
            txtMatKhau.setText("");
        }

        if (o == btnTim) {
            String key = txtTimKiem.getText().trim();
            ArrayList<NhanVien> list = nvDao.timKiemTheoTenHoacSDT(key);

            modelNhanVien.setRowCount(0);
            for (NhanVien nv : list) {
                TaiKhoan tk = nv.getTenDangNhap();
                modelNhanVien.addRow(new Object[]{
                        nv.getMaNV(),
                        nv.getTenNV(),
                        tk.getChucVu(),
                        nv.getGioiTinh(),
                        df.format(nv.getNgaySinh()),
                        nv.getSDT(),
                        nv.getDiaChi(),
                        nv.getEmail(),
                        tk.getTenDangNhap()
                });
            }
        }
    }

    public void mouseClicked(MouseEvent e) {
        int r = tblNhanVien.getSelectedRow();
        if (r == -1) return;

        txtMaNV.setText(modelNhanVien.getValueAt(r, 0).toString());
        txtTenNV.setText(modelNhanVien.getValueAt(r, 1).toString());
        cboChucVu.setSelectedItem(modelNhanVien.getValueAt(r, 2).toString());
        cboGioiTinh.setSelectedItem(modelNhanVien.getValueAt(r, 3).toString());

        try {
            dateNgaySinh.setDate(df.parse(modelNhanVien.getValueAt(r, 4).toString()));
        } catch (Exception ex) {}

        txtSDT.setText(modelNhanVien.getValueAt(r, 5).toString());
        txtDiaChi.setText(modelNhanVien.getValueAt(r, 6).toString());
        txtEmail.setText(modelNhanVien.getValueAt(r, 7).toString());
        txtTenDangNhap.setText(modelNhanVien.getValueAt(r, 8).toString());
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}