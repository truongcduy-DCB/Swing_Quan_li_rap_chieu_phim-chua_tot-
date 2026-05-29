package GUI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import DAO.KhuyenMai_DAO;
import Entity.KhuyenMai;

public class KhuyenMaiNV_GUI extends JFrame implements ActionListener, MouseListener {

    private JPanel pTop;
    private JPanel pCenter;
    private JPanel pTable;
    private JPanel pBtn;
    private JTextField maTxt;
    private JTextField tenTxt;
    private JTextField giaTriTxt;
    private JTextField ngayBDTxt;
    private JTextField ngayKTTxt;
    private JTextField timTxt;
    private JComboBox<String> loaiCb;
    private JLabel trangThaiLb;
    private JLabel titleLb;
    private JButton timBtn;
    private JButton chonBtn;
    private JButton taiLaiBtn;
    private JTable table;
    private JLabel tongKMLb;
    private DefaultTableModel model;
    private KhuyenMai_DAO khuyenMai_dao;
    public KhuyenMaiNV_GUI() {
        ConnectDB.getInstance().connect();
        khuyenMai_dao = new KhuyenMai_DAO();

        setTitle("Khuyến mãi");
        setSize(1500, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        Font titleFont = new Font("Tahoma", Font.BOLD, 32);
        Font btnFont = new Font("Tahoma", Font.BOLD, 20);
        Font txtFont = new Font("Tahoma", Font.PLAIN, 20);

        pTop = new JPanel();
        pTop.setBackground(new Color(63, 82, 99));
        pTop.setPreferredSize(new Dimension(0, 80));
        JLabel title = new JLabel("KHUYẾN MÃI");
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        pTop.add(title);
        add(pTop, BorderLayout.NORTH);

        pCenter = new JPanel(new BorderLayout());
        pCenter.setBackground(new Color(236, 240, 241));
        pBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        pBtn.setBackground(Color.WHITE);
        timTxt = new JTextField(20);
        timTxt.setFont(txtFont);
        timTxt.setPreferredSize(new Dimension(250, 45));
        timBtn = createButton("Tìm", btnFont, Color.WHITE, Color.BLACK, "glass");
        chonBtn = createButton("Chọn", btnFont, new Color(46, 204, 113), Color.WHITE, null);
        taiLaiBtn = createButton("Tải lại", btnFont, Color.WHITE, Color.BLACK, "reload");
        chonBtn.setVisible(false);
        pBtn.add(timTxt);
        pBtn.add(timBtn);
        pBtn.add(taiLaiBtn);
        pBtn.add(chonBtn);

        pTable = new JPanel(new BorderLayout());
        pTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY),"Danh sách khuyến mãi",0, 0,new Font("Tahoma", Font.BOLD, 22)));
        String[] cols = {"Mã", "Tên", "Loại", "Giá trị", "Ngày bắt đầu", "Ngày kết thúc", "Trạng thái"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        table.setFont(new Font("Tahoma", Font.PLAIN, 24));
        table.setRowHeight(35);
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 20));
        JScrollPane scroll = new JScrollPane(table);
        pTable.add(scroll, BorderLayout.CENTER);
        
        JPanel topForm = new JPanel(new BorderLayout());
        titleLb = new JLabel("KHUYẾN MÃI ĐANG ÁP DỤNG");
        titleLb.setFont(titleFont);
        titleLb.setBorder(BorderFactory.createEmptyBorder(10, 20, 40, 0));
        topForm.add(titleLb, BorderLayout.CENTER);
        topForm.add(pBtn, BorderLayout.SOUTH);
        pCenter.add(topForm, BorderLayout.NORTH);
        pCenter.add(pTable, BorderLayout.CENTER);
        add(pCenter, BorderLayout.CENTER);
        
        JPanel pBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        pBottom.setBackground(Color.WHITE);

        tongKMLb = new JLabel("Tổng số: 0 khuyến mãi");
        tongKMLb.setFont(new Font("Tahoma", Font.BOLD, 24));
        tongKMLb.setForeground(new Color(41, 128, 185));
        pBottom.add(tongKMLb);
        add(pBottom, BorderLayout.SOUTH);

        table.addMouseListener(this);
        timBtn.addActionListener(this);
        chonBtn.addActionListener(this);
        taiLaiBtn.addActionListener(this);
        timTxt.addActionListener(e -> timBtn.doClick());
        loadData();
    }

    public static void main(String[] args) {
        new KhuyenMaiNV_GUI().setVisible(true);
    }

    private JButton createButton(String text, Font font, Color bg, Color fg, String icon) {
        JButton btn;	
        if (icon == null) {
            btn = new JButton(text);
        } else {
            btn = new JButton(text, loadIcon("/icons/" + icon + ".png", 28, 28));
//            btn.setHorizontalTextPosition(SwingConstants.RIGHT);
            btn.setIconTextGap(10);
        }
        btn.setFont(font);
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private ImageIcon loadIcon(String path, int w, int h) {
        ImageIcon icon = new ImageIcon(getClass().getResource(path));
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private void loadData() {
        model.setRowCount(0);
        for (KhuyenMai km : khuyenMai_dao.getAllKhuyenMai()) {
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
        capNhatTong();
    }
    
    private void capNhatTong() {
        int n = model.getRowCount();
        tongKMLb.setText("Tổng số: " + n + " khuyến mãi");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        Object ob = e.getSource();
        if (ob == timBtn) {
            chonBtn.setVisible(false);
            String ma = timTxt.getText().trim();
            if (ma.isEmpty()) return;
            model.setRowCount(0);
            KhuyenMai km = khuyenMai_dao.getKhuyenMaiTheoMa(ma);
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
                model.setRowCount(0);
            }
        }

        else if (ob == taiLaiBtn) {
            timTxt.setText("");
            timTxt.requestFocus();
            chonBtn.setVisible(false);
            loadData();
        }

        else if (ob == chonBtn) {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Chọn khuyến mãi!");
                return;
            }

            String trangThai = model.getValueAt(row, 6).toString();

            if (!trangThai.equals("Đang áp dụng")) {
                JOptionPane.showMessageDialog(this, "Khuyến mãi hết hạn!");
                return;
            }

            String maKM = model.getValueAt(row, 0).toString();
            String tenKM = model.getValueAt(row, 1).toString();

            JOptionPane.showMessageDialog(this, "Đã chọn: " + tenKM + " (" + maKM + ")");
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (table.getSelectedRow() != -1) {
            chonBtn.setVisible(true);
        }
    }

    @Override 
    public void mousePressed(MouseEvent e)
    {
    	
    }
    @Override 
    public void mouseReleased(MouseEvent e) 
    {
    	
    }
    @Override 
    public void mouseEntered(MouseEvent e)
    {
    	
    }
    @Override 
    public void mouseExited(MouseEvent e)
    {
    	
    }
}