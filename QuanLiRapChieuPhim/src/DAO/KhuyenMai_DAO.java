package DAO;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import Entity.KhuyenMai;

public class KhuyenMai_DAO {

    private Connection getConn() {
        return ConnectDB.getInstance().getConnection();
    }

    private KhuyenMai map(ResultSet rs) throws SQLException {
        String ma = rs.getString("MaKM");
        if (ma == null) return null;

        Date bdSql = rs.getDate("NgayBatDau");
        Date ktSql = rs.getDate("NgayKetThuc");
        if (bdSql == null || ktSql == null) return null;

        LocalDate bd = bdSql.toLocalDate();
        LocalDate kt = ktSql.toLocalDate();
        String tt = kt.isBefore(LocalDate.now()) ? "Ngưng áp dụng" : "Đang áp dụng";

        return new KhuyenMai(
                ma,
                rs.getString("TenKM"),
                rs.getString("Loai"),
                rs.getDouble("GiaTri"),
                bd, kt, tt
        );
    }

    public ArrayList<KhuyenMai> getAllKhuyenMai() {
        ArrayList<KhuyenMai> ds = new ArrayList<>();
        try (CallableStatement cs = getConn()
                .prepareCall("{call KhuyenMai_laytatca}")) {

            ResultSet rs = cs.executeQuery();
            if (rs.getMetaData().getColumnCount() == 1 &&
                rs.getMetaData().getColumnName(1).equals("Result")) {
                return ds;
            }

            while (rs.next()) {
                KhuyenMai km = map(rs);
                if (km != null) ds.add(km);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }

    public KhuyenMai getKhuyenMaiTheoMa(String maKM) {
        try (CallableStatement cs = getConn()
                .prepareCall("{call KhuyenMai_lay(?, ?)}")) {

            cs.setString(1, "SELECT_ONE");
            cs.setString(2, maKM);

            ResultSet rs = cs.executeQuery();
            if (rs.next()) return map(rs);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean create(KhuyenMai km) {
        try (CallableStatement cs = getConn()
                .prepareCall("{call KhuyenMai_tao(?, ?, ?, ?, ?, ?)}")) {

            cs.setString(1, km.getMaKM());
            cs.setString(2, km.getTenKM());
            cs.setString(3, km.getLoai());
            cs.setDouble(4, km.getGiaTri());
            cs.setDate(5, Date.valueOf(km.getNgayBatDau()));
            cs.setDate(6, Date.valueOf(km.getNgayKetThuc()));

            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(KhuyenMai km) {
        try (CallableStatement cs = getConn()
                .prepareCall("{call KhuyenMai_sua(?, ?, ?, ?, ?, ?)}")) {

            cs.setString(1, km.getMaKM());
            cs.setString(2, km.getTenKM());
            cs.setString(3, km.getLoai());
            cs.setDouble(4, km.getGiaTri());
            cs.setDate(5, Date.valueOf(km.getNgayBatDau()));
            cs.setDate(6, Date.valueOf(km.getNgayKetThuc()));

            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maKM) {
        try (CallableStatement cs = getConn()
                .prepareCall("{call KhuyenMai_xoa(?)}")) {

            cs.setString(1, maKM);
            cs.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}