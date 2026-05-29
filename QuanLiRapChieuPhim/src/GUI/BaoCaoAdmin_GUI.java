package GUI;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;


public class BaoCaoAdmin_GUI extends JPanel implements ActionListener {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Color C_BG     = new Color(241, 245, 249);
    private static final Color C_WHITE  = Color.WHITE;
    private static final Color C_TEXT   = new Color(15, 23, 42);
    private static final Color C_SUB    = new Color(100, 116, 139);
    private static final Color C_BORDER = new Color(226, 232, 240);
    private static final Color C_BLUE   = new Color(37, 99, 235);

    // ── Bộ lọc ───────────────────────────────────────────
    JTextField txtTu, txtDen;
    JComboBox<String> cmbPhong;
    JButton btnLoc, btnXuatExcel;

    // ── KPI ──────────────────────────────────────────────
    JLabel lblDoanhThu, lblVeBan, lblVeHuy, lblKM;

    // ── Tab buttons ───────────────────────────────────────
    JButton[] tabBtns;
    String[] tabNames = {"Theo ngay", "Theo phim", "Theo phong", "Theo nhan vien", "Khuyen mai"};
    int activeTab = 0;

    // ── CardLayout cho 5 bảng ────────────────────────────
    CardLayout cardLayout = new CardLayout();
    JPanel cardPanel = new JPanel(cardLayout);

    // ── 5 TableModel ─────────────────────────────────────
    DefaultTableModel dfNgay, dfPhim, dfPhong, dfNV, dfKM;
    JTable tblNgay, tblPhim, tblPhong, tblNV, tblKM;

    public BaoCaoAdmin_GUI() {
        setLayout(new BorderLayout());
        setBackground(C_BG);
        setSize(800, 800);
        setVisible(true);
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(C_BG);

        body.add(buildTopBar());
        body.add(Box.createVerticalStrut(14));
        body.add(buildKpiRow());
        body.add(Box.createVerticalStrut(14));
        body.add(buildTabRow());
        body.add(Box.createVerticalStrut(10));
        body.add(buildCardPanel());

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(C_BG);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        add(scroll, BorderLayout.CENTER);

        btnLoc.addActionListener(this);
        btnXuatExcel.addActionListener(this);

        loadKPI();
        loadTab(0);
    }

    // ─────────────────────────────────────────────────────
    // TOP BAR
    // ─────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        JLabel title = new JLabel("Bao cao he thong");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(C_TEXT);
        p.add(title, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        right.setOpaque(false);

        right.add(makeLabel("Tu:"));
        txtTu = makeTextField("01/05/2026", 9);
        right.add(txtTu);

        right.add(makeLabel("Den:"));
        txtDen = makeTextField("31/05/2026", 9);
        right.add(txtDen);

        cmbPhong = new JComboBox<>(new String[]{
            "Tat ca phong", "Phong 1", "Phong 2", "Phong 3"
        });
        cmbPhong.setFont(new Font("Arial", Font.PLAIN, 13));
        right.add(cmbPhong);

        btnLoc = makeBtn("Loc", true);
        right.add(btnLoc);

        btnXuatExcel = makeBtn("Xuat Excel", false);
        right.add(btnXuatExcel);

        p.add(right, BorderLayout.EAST);
        return p;
    }

    // ─────────────────────────────────────────────────────
    // 4 KPI CARDS
    // ─────────────────────────────────────────────────────
    private JPanel buildKpiRow() {
        JPanel row = new JPanel(new GridLayout(1, 4, 12, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        lblDoanhThu = new JLabel("...");
        lblVeBan    = new JLabel("...");
        lblVeHuy    = new JLabel("...");
        lblKM       = new JLabel("...");

        row.add(kpiCard("Tong doanh thu",  lblDoanhThu, "+12.4%", true));
        row.add(kpiCard("Tong ve ban",     lblVeBan,    "+8.1%",  true));
        row.add(kpiCard("Ve bi huy",       lblVeHuy,    "2.3% ty le", false));
        row.add(kpiCard("KM da su dung",   lblKM,       null,     true));
        return row;
    }

    private JPanel kpiCard(String label, JLabel valLbl, String sub, boolean up) {
        JPanel c = new JPanel();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        c.setBackground(C_WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER),
            new EmptyBorder(12, 14, 12, 14)
        ));
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        lbl.setForeground(C_SUB);
        valLbl.setFont(new Font("Arial", Font.BOLD, 19));
        valLbl.setForeground(C_TEXT);
        c.add(lbl);
        c.add(Box.createVerticalStrut(5));
        c.add(valLbl);
        if (sub != null) {
            JLabel s = new JLabel(sub);
            s.setFont(new Font("Arial", Font.PLAIN, 11));
            s.setForeground(up ? new Color(59,109,17) : new Color(163,45,45));
            c.add(Box.createVerticalStrut(3));
            c.add(s);
        }
        return c;
    }

    // ─────────────────────────────────────────────────────
    // TAB ROW
    // ─────────────────────────────────────────────────────
    private JPanel buildTabRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        tabBtns = new JButton[tabNames.length];
        for (int i = 0; i < tabNames.length; i++) {
            final int idx = i;
            JButton btn = new JButton(tabNames[i]);
            btn.setFont(new Font("Arial", Font.PLAIN, 13));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setOpaque(true);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> switchTab(idx));
            tabBtns[i] = btn;
            row.add(btn);
        }
        updateTabStyle();
        return row;
    }

    private void switchTab(int idx) {
        activeTab = idx;
        updateTabStyle();
        cardLayout.show(cardPanel, String.valueOf(idx));
        loadTab(idx);
    }

    private void updateTabStyle() {
        for (int i = 0; i < tabBtns.length; i++) {
            if (i == activeTab) {
                tabBtns[i].setBackground(C_BLUE);
                tabBtns[i].setForeground(C_WHITE);
            } else {
                tabBtns[i].setBackground(C_WHITE);
                tabBtns[i].setForeground(C_TEXT);
            }
        }
    }

    // ─────────────────────────────────────────────────────
    // CARD PANEL (5 bảng)
    // ─────────────────────────────────────────────────────
    private JPanel buildCardPanel() {
        cardPanel.setOpaque(false);
        cardPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        // Tab 0: Theo ngay
        dfNgay  = makeModel("Ngay", "So suat", "Ve ban", "Ve huy", "Doanh thu", "Ti le lap day");
        tblNgay = makeTable(dfNgay);
        cardPanel.add(tableCard("Doanh thu theo ngay", tblNgay), "0");

        // Tab 1: Theo phim
        dfPhim  = makeModel("#", "Ten phim", "The loai", "So suat", "Ve ban", "Ve huy", "Doanh thu", "Trang thai");
        tblPhim = makeTable(dfPhim);
        // Renderer cột Trang thai (cột 7)
        tblPhim.getColumnModel().getColumn(7).setCellRenderer(statusRenderer());
        cardPanel.add(tableCard("Thong ke theo phim", tblPhim), "1");

        // Tab 2: Theo phong
        dfPhong  = makeModel("Phong", "Loai", "Suc chua", "So suat", "Ve ban", "Ti le lap day", "Doanh thu");
        tblPhong = makeTable(dfPhong);
        cardPanel.add(tableCard("Thong ke theo phong chieu", tblPhong), "2");

        // Tab 3: Theo nhan vien
        dfNV  = makeModel("Ma NV", "Ten nhan vien", "So HD tao", "Ve ban", "Ve huy", "Doanh thu xu ly");
        tblNV = makeTable(dfNV);
        cardPanel.add(tableCard("Thong ke theo nhan vien", tblNV), "3");

        // Tab 4: Khuyen mai
        dfKM  = makeModel("Ma KM", "Ten KM", "Giam (%)", "So lan dung", "Tong tien giam", "Hieu luc");
        tblKM = makeTable(dfKM);
        tblKM.getColumnModel().getColumn(5).setCellRenderer(statusRenderer2());
        cardPanel.add(tableCard("Thong ke khuyen mai", tblKM), "4");

        return cardPanel;
    }

    // ─────────────────────────────────────────────────────
    // LOAD DỮ LIỆU
    // ─────────────────────────────────────────────────────
    private void loadKPI() {
        // TODO: BaoCaoAdmin_DAO dao = new BaoCaoAdmin_DAO();
        //       dao.getKPI(txtTu.getText(), txtDen.getText());
        lblDoanhThu.setText("67,000,000 d");
        lblVeBan.setText("2,100 ve");
        lblVeHuy.setText("48 ve");
        lblKM.setText("312 lan");
    }

    private void loadTab(int idx) {
        // TODO: Thay dữ liệu mẫu bằng gọi DAO thực
        // BaoCaoAdmin_DAO dao = new BaoCaoAdmin_DAO();
        switch (idx) {
            case 0 -> {
                dfNgay.setRowCount(0);
                Object[][] d = {
                    {"01/05/2026",6,280,5,"21,000,000 d","82%"},
                    {"02/05/2026",5,210,8,"15,750,000 d","70%"},
                    {"03/05/2026",6,260,3,"19,500,000 d","72%"},
                    {"04/05/2026",7,310,12,"23,250,000 d","88%"},
                    {"05/05/2026",5,190,6,"14,250,000 d","63%"},
                };
                for (Object[] r : d) dfNgay.addRow(r);
            }
            case 1 -> {
                dfPhim.setRowCount(0);
                Object[][] d = {
                    {1,"Avengers: Endgame","Hanh dong",28,420,8,"31,500,000 d","Dang chieu"},
                    {2,"Inside Out 2","Hoat hinh",22,380,5,"28,500,000 d","Dang chieu"},
                    {3,"Dune: Part Two","Vien tuong",18,310,10,"23,250,000 d","Dang chieu"},
                    {4,"Godzilla x Kong","Hanh dong",15,270,7,"20,250,000 d","Sap chieu"},
                    {5,"The Substance","Kinh di",12,230,18,"17,250,000 d","Ket thuc"},
                };
                for (Object[] r : d) dfPhim.addRow(r);
            }
            case 2 -> {
                dfPhong.setRowCount(0);
                Object[][] d = {
                    {"Phong 1","2D",60,52,820,"88%","24,600,000 d"},
                    {"Phong 2","2D",60,48,760,"79%","22,800,000 d"},
                    {"Phong 3","3D",80,45,520,"58%","19,600,000 d"},
                };
                for (Object[] r : d) dfPhong.addRow(r);
            }
            case 3 -> {
                dfNV.setRowCount(0);
                Object[][] d = {
                    {"NV001","Nguyen Van A",312,680,12,"25,500,000 d"},
                    {"NV002","Tran Thi B",287,620,8,"23,250,000 d"},
                    {"NV003","Le Van C",264,580,18,"21,750,000 d"},
                    {"NV004","Pham Thi D",241,220,10,"8,250,000 d"},
                };
                for (Object[] r : d) dfNV.addRow(r);
            }
            case 4 -> {
                dfKM.setRowCount(0);
                Object[][] d = {
                    {"KM001","Sinh nhat rap","20%",145,"2,175,000 d","Con hieu luc"},
                    {"KM002","Thang 5 vui ve","15%",98,"1,102,500 d","Con hieu luc"},
                    {"KM003","Flash sale thu 6","30%",69,"1,552,500 d","Het hieu luc"},
                };
                for (Object[] r : d) dfKM.addRow(r);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLoc) {
            loadKPI();
            loadTab(activeTab);
        }
        if (e.getSource() == btnXuatExcel) {
            JOptionPane.showMessageDialog(this, "Xuat Excel thanh cong!");
        }
    }

    // ─────────────────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────────────────
    private JPanel tableCard(String title, JTable tbl) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(C_WHITE);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER),
            new EmptyBorder(12, 12, 12, 12)
        ));
        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(C_TEXT);
        lbl.setBorder(new EmptyBorder(0,0,4,0));
        card.add(lbl, BorderLayout.NORTH);

        JScrollPane sc = new JScrollPane(tbl);
        sc.setBorder(BorderFactory.createMatteBorder(1,0,0,0,C_BORDER));
        sc.getViewport().setBackground(C_WHITE);
        card.add(sc, BorderLayout.CENTER);
        return card;
    }

    private JTable makeTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(new Font("Arial", Font.PLAIN, 13));
        t.setRowHeight(34);
        t.setBackground(C_WHITE);
        t.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        t.setAutoCreateRowSorter(true);
        t.setDefaultEditor(Object.class, null);
        t.setSelectionBackground(new Color(241,245,249));
        t.setSelectionForeground(C_TEXT);
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0,0));
        t.getTableHeader().setFont(new Font("Arial", Font.PLAIN, 12));
        t.getTableHeader().setForeground(C_SUB);
        t.getTableHeader().setBackground(C_WHITE);
        t.getTableHeader().setBorder(
            BorderFactory.createMatteBorder(0,0,1,0,C_BORDER));
        return t;
    }

    private DefaultTableModel makeModel(String... cols) {
        return new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    // Renderer trạng thái phim
    private javax.swing.table.TableCellRenderer statusRenderer() {
        return (table, val, sel, foc, row, col) -> {
            String s = val.toString();
            JLabel l = new JLabel(s, SwingConstants.CENTER);
            l.setOpaque(true);
            l.setFont(new Font("Arial", Font.PLAIN, 11));
            if (s.equals("Dang chieu")) {
                l.setBackground(new Color(234,243,222)); l.setForeground(new Color(59,109,17));
            } else if (s.equals("Sap chieu")) {
                l.setBackground(new Color(250,238,218)); l.setForeground(new Color(133,79,11));
            } else {
                l.setBackground(new Color(252,235,235)); l.setForeground(new Color(163,45,45));
            }
            return l;
        };
    }

    // Renderer trạng thái KM
    private javax.swing.table.TableCellRenderer statusRenderer2() {
        return (table, val, sel, foc, row, col) -> {
            String s = val.toString();
            JLabel l = new JLabel(s, SwingConstants.CENTER);
            l.setOpaque(true);
            l.setFont(new Font("Arial", Font.PLAIN, 11));
            if (s.equals("Con hieu luc")) {
                l.setBackground(new Color(234,243,222)); l.setForeground(new Color(59,109,17));
            } else {
                l.setBackground(new Color(252,235,235)); l.setForeground(new Color(163,45,45));
            }
            return l;
        };
    }

    private JLabel makeLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", Font.PLAIN, 13));
        l.setForeground(C_SUB);
        return l;
    }

    private JTextField makeTextField(String text, int cols) {
        JTextField tf = new JTextField(text, cols);
        tf.setFont(new Font("Arial", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(C_BORDER),
            new EmptyBorder(4,8,4,8)
        ));
        return tf;
    }

    private JButton makeBtn(String text, boolean primary) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.PLAIN, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(!primary);
        b.setOpaque(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (primary) {
            b.setBackground(C_BLUE);
            b.setForeground(C_WHITE);
            b.setBorder(new EmptyBorder(6,14,6,14));
        } else {
            b.setBackground(C_WHITE);
            b.setForeground(C_TEXT);
            b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(C_BORDER),
                new EmptyBorder(5,12,5,12)
            ));
        }
        return b;
    }
    public static void main(String[] args) {
		new BaoCaoAdmin_GUI();
	}
}
