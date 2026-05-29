package Entity;

import java.time.LocalDate;

public class KhuyenMai {

    private String maKM;
    private String tenKM;
    private String loai;
    private double giaTri;
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;
    private String trangThai;

    public KhuyenMai() {}

    public KhuyenMai(String maKM, String tenKM, String loai, double giaTri,
                     LocalDate ngayBatDau, LocalDate ngayKetThuc, String trangThai) {
        this.maKM = maKM;
        this.tenKM = tenKM;
        this.loai = loai;
        this.giaTri = giaTri;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.trangThai = trangThai;
    }

    public KhuyenMai(String maKM, String tenKM, String loai, double giaTri,
                     LocalDate ngayBatDau, LocalDate ngayKetThuc) {
        this(maKM, tenKM, loai, giaTri, ngayBatDau, ngayKetThuc, "");
    }

    public KhuyenMai(String maKM) {
        this(maKM, "", "", 0, LocalDate.now(), LocalDate.now(), "");
    }

    // Getters & Setters
    public String getMaKM()                       
    { 
    	return maKM; 
    }
    public void   setMaKM(String maKM)            
    { 
    	this.maKM = maKM; 
    }
    public String getTenKM()                      
    { 
    	return tenKM; 
    }
    public void setTenKM(String tenKM)          
    { 
    	this.tenKM = tenKM; 
    }
    public String getLoai()                       
    { 
    	return loai; 
    }
    public void   setLoai(String loai)            
    { 
    	this.loai = loai; 
    }
    
    public double getGiaTri()                     
    { 
    	return giaTri; 
    }
    public void setGiaTri(double giaTri)        
    { 
    	this.giaTri = giaTri; 
    }
    public LocalDate getNgayBatDau()              
    { return ngayBatDau; }
    public void setNgayBatDau(LocalDate d)      
    { 
    	this.ngayBatDau = d; 
    }
    public LocalDate getNgayKetThuc()             
    { 
    	return ngayKetThuc; 
    }
    public void setNgayKetThuc(LocalDate d)     
    { 
    	this.ngayKetThuc = d; 
    }
    public String getTrangThai()                  
    { 
    	return trangThai; 
    }
    public void setTrangThai(String trangThai)  
    { 
    	this.trangThai = trangThai; 
    }
}