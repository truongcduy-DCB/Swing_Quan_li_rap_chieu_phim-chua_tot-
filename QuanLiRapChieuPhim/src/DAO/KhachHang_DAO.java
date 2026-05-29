package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.KhachHang;

public class KhachHang_DAO {

    public KhachHang_DAO() {
    }

    /**
     * Lấy toàn bộ danh sách khách hàng
     * Gọi Procedure: KhachHang_doctatca
     */
    public ArrayList<KhachHang> getAllKhachHang() {
        ArrayList<KhachHang> dsKH = new ArrayList<>();
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "{call KhachHang_doctatca}";
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                KhachHang kh = new KhachHang(
                    rs.getString("MaKH"),
                    rs.getString("TenKH"),
                    rs.getString("SoDienThoai"),
                    rs.getDate("NgaySinh") != null ? rs.getDate("NgaySinh").toLocalDate() : null
                );
                dsKH.add(kh);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dsKH;
    }

    /**
     * Tìm khách hàng theo số điện thoại
     * Gọi Procedure: KhachHang_timtheosdt
     */
    public KhachHang timKhachHangTheoSDT(String sdt) {
        KhachHang kh = null;
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "{call KhachHang_timtheosdt(?)}";
            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, sdt);
            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                kh = new KhachHang(
                    rs.getString("MaKH"),
                    rs.getString("TenKH"),
                    rs.getString("SoDienThoai"),
                    rs.getDate("NgaySinh") != null ? rs.getDate("NgaySinh").toLocalDate() : null
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kh;
    }

    /**
     * Thêm khách hàng mới
     * Gọi Procedure: KhachHang_them
     */
    public boolean themKhachHang(KhachHang kh) {
        int n = 0;
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "{call KhachHang_them(?, ?, ?, ?)}";
            CallableStatement cs = con.prepareCall(sql);
            
            cs.setString(1, kh.getMaKhachHang());
            cs.setString(2, kh.getTenKhachHang());
            cs.setString(3, kh.getSoDienThoai());
            
            if (kh.getNgaySinh() != null) {
                cs.setDate(4, java.sql.Date.valueOf(kh.getNgaySinh()));
            } else {
                cs.setNull(4, java.sql.Types.DATE);
            }

            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                n = rs.getInt("Result");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return n == 1; // Result = 1 là thành công
    }

    /**
     * Tự động phát sinh mã khách hàng mới (KH001, KH002...)
     * Gọi Procedure: KhachHang_laymalonnhat
     */
    public String phatSinhMaKHMoi() {
        String maMoi = "KH001";
        try {
            Connection con = ConnectDB.getConnection();
            String sql = "{call KhachHang_laymalonnhat}";
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                String maHienTai = rs.getString("MaKH");
                if (maHienTai != null && maHienTai.startsWith("KH")) {
                    int soHienTai = Integer.parseInt(maHienTai.substring(2));
                    maMoi = String.format("KH%03d", soHienTai + 1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maMoi;
    }
}