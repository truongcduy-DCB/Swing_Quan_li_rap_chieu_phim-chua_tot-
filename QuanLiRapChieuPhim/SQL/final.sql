--create database QuanLyRapChieuPhim

GO

use QuanLyRapChieuPhim
go

create table PhongChieu(
    MaPhong varchar(15) not null,
    TenPhong nvarchar(100) not null,
    SucChua int not null,
    SoHang int not null,
    SoCot int not null
)

create table Ghe(
    MaGhe varchar(15) not null,
    Hang char(1) not null,
    SoGhe int not null,
    TrangThai nvarchar(30) not null,
    MaPhong varchar(15) not null
)

create table Phim(
    MaPhim varchar(15) not null,
    TenPhim nvarchar(200) not null,
    TheLoai nvarchar(100) not null,
    ThoiLuong int not null,
    NgayKhoiChieu date,
    HinhAnh nvarchar(255)
)

create table LichChieu(
    MaLichChieu varchar(15) not null,
    NgayChieu date not null,
    GioBatDau time not null,
    MaPhim varchar(15) not null,
    MaPhong varchar(15) not null
)

create table Ve(
    MaVe varchar(15) not null,
    Gia decimal(12,2) not null,
    MaLichChieu varchar(15) not null,
    MaGhe varchar(15) not null,
    MaDon varchar(15) null 
)

create table TaiKhoan(
    TenDangNhap varchar(50) not null,
    MatKhau varchar(50) not null,
	ChucVu varchar(30) not null,
    TrangThai bit not null
)

create table NhanVien(
    MaNV varchar(15) not null,
    TenNV nvarchar(100) not null,
    GioiTinh nvarchar(10) not null,
    NgaySinh date not null,
    SoDienThoai varchar(15) not null,
    DiaChi nvarchar(200),
    Email varchar(100) not null,
    TenDangNhap varchar(50) not null
)

create table KhachHang(
    MaKH varchar(15) not null,
    TenKH nvarchar(100) not null,
    SoDienThoai varchar(15) not null,
    NgaySinh date
)

create table KhuyenMai(
    MaKM varchar(15) not null,
    TenKM nvarchar(200) not null,
    Loai nvarchar(20) not null,
    GiaTri decimal(12,2) not null,
    NgayBatDau date not null,
    NgayKetThuc date not null
)

create table DonDatVe(
    MaDon varchar(15) not null,
    NgayDat datetime not null,
    TongTien decimal(14,2),
    MaNV varchar(15),
    MaKH varchar(15) not null
)

create table HoaDon(
    MaHoaDon varchar(15) not null,
    TongTien decimal(14,2),
    ThueVAT decimal(5,2),
    PhuongThuc nvarchar(30),
    TrangThai nvarchar(30),
    NgayThanhToan datetime,
    MaDon varchar(15) unique not null,
    MaKM varchar(15) null
)

alter table PhongChieu add constraint PK_PC primary key(MaPhong)
alter table Ghe add constraint PK_Ghe primary key(MaGhe)
alter table Phim add constraint PK_Phim primary key(MaPhim)
alter table LichChieu add constraint PK_LC primary key(MaLichChieu)
alter table Ve add constraint PK_Ve primary key(MaVe)
alter table TaiKhoan add constraint PK_TK primary key(TenDangNhap)
alter table NhanVien add constraint PK_NV primary key(MaNV)
alter table KhachHang add constraint PK_KH primary key(MaKH)
alter table KhuyenMai add constraint PK_KM primary key(MaKM)
alter table DonDatVe add constraint PK_DON primary key(MaDon)
alter table HoaDon add constraint PK_HD primary key(MaHoaDon)

alter table Ghe 
add constraint FK_Ghe_Phong foreign key (MaPhong) references PhongChieu(MaPhong)

alter table LichChieu 
add constraint FK_LC_Phim foreign key (MaPhim) references Phim(MaPhim)

alter table LichChieu 
add constraint FK_LC_Phong foreign key (MaPhong) references PhongChieu(MaPhong)

alter table Ve 
add constraint FK_Ve_LC foreign key (MaLichChieu) references LichChieu(MaLichChieu)

alter table Ve 
add constraint FK_Ve_Ghe foreign key (MaGhe) references Ghe(MaGhe)

alter table HoaDon
add constraint fk_HD_KM foreign key (MaKM) references KhuyenMai(MaKM)

alter table Ve
add constraint FK_Ve_Don foreign key (MaDon) references DonDatVe(MaDon)

alter table NhanVien 
add constraint FK_NV_TK foreign key (TenDangNhap) references TaiKhoan(TenDangNhap)

alter table DonDatVe 
add constraint FK_Don_NV foreign key (MaNV) references NhanVien(MaNV)

alter table DonDatVe 
add constraint FK_Don_KH foreign key (MaKH) references KhachHang(MaKH)

alter table HoaDon 
add constraint FK_HD_Don foreign key (MaDon) references DonDatVe(MaDon)

alter table Ve
add constraint UQ_LC_Ghe unique (MaLichChieu, MaGhe)

alter table Ghe 
add constraint DF_Ghe_TrangThai default N'Trống' for TrangThai

alter table NhanVien
add constraint CK_NV_GioiTinh check (GioiTinh in (N'Nam', N'Nữ', N'Khác'))

alter table Phim add constraint CK_ThoiLuong check (ThoiLuong > 0)

alter table Ve add constraint CK_Gia check (Gia >= 0)

alter table DonDatVe add constraint CK_TongTien check (TongTien >= 0)

alter table KhuyenMai add constraint CK_KM_Ngay check (NgayKetThuc >= NgayBatDau)

alter table KhuyenMai add constraint CK_KM_Loai check (Loai in ('PERCENT', 'FIXED'))

alter table HoaDon 
add constraint CK_HD_TrangThai check (TrangThai in (N'Chưa thanh toán', N'Đã thanh toán', N'Đã hủy'))
 alter table TaiKhoan
add constraint CK_TK_ChucVu check (ChucVu in (N'Nhân viên',N'ADMIN'))
alter table HoaDon
add constraint CK_HD_PhuongThuc check (PhuongThuc in (N'Tiền mặt', N'Chuyển khoản'))

alter table Ghe 
add constraint CK_Ghe_TrangThai check(TrangThai in (N'Trống', N'Đã đặt'))

alter table Ghe 
add constraint CK_Ghe_SoGhe check(SoGhe > 0)

alter table PhongChieu
add constraint CK_PC_So check (SoHang > 0 and SoCot > 0)

go

create procedure Phim_them
    @MaPhim varchar(15),
    @TenPhim nvarchar(200),
    @TheLoai nvarchar(100),
    @ThoiLuong int,
    @NgayKhoiChieu date,
    @HinhAnh nvarchar(255)
as
begin
    if exists (select 1 from Phim where MaPhim = @MaPhim)
    begin
        select -1 as Result
        return
    end
    if (@ThoiLuong <= 0)
    begin
        select -1 as Result
        return
    end
    insert into Phim (MaPhim, TenPhim, TheLoai, ThoiLuong, NgayKhoiChieu, HinhAnh)
    values (@MaPhim, @TenPhim, @TheLoai, @ThoiLuong, @NgayKhoiChieu, @HinhAnh)
end
go

create procedure Phim_xoa
    @MaPhim varchar(15) 
as 
begin
    if not exists(select 1 from Phim where MaPhim = @MaPhim)
    begin
        return
    end
    delete from Ve where MaLichChieu in (select MaLichChieu from LichChieu where MaPhim = @MaPhim)
    delete from LichChieu where MaPhim = @MaPhim
    delete from Phim where MaPhim = @MaPhim
end
go

create procedure Phim_sua
    @MaPhim varchar(15),
    @TenPhim nvarchar(200),
    @TheLoai nvarchar(100),
    @ThoiLuong int,
    @NgayKhoiChieu date,
    @HinhAnh nvarchar(255)
as
begin
    if not exists(select 1 from Phim where MaPhim = @MaPhim)
    begin
        return
    end
    if (@ThoiLuong <= 0)
    begin
        return
    end
    update Phim
    set TenPhim = @TenPhim, TheLoai = @TheLoai, ThoiLuong = @ThoiLuong,
        NgayKhoiChieu = @NgayKhoiChieu, HinhAnh = @HinhAnh
    where MaPhim = @MaPhim
end
go

create procedure Phim_doctheomaphim
    @maphim varchar(15)
as
begin
    if not exists (select 1 from Phim where MaPhim = @maphim)
    begin 
        select -1 as Result
        return
    end
    select MaPhim, TenPhim, TheLoai, ThoiLuong, NgayKhoiChieu, HinhAnh
    from Phim
    where MaPhim = @maphim
end
go

create Procedure Phim_read_all
as
begin
    SELECT MaPhim, TenPhim, TheLoai, ThoiLuong, NgayKhoiChieu, HinhAnh from Phim 
    end
go

CREATE PROCEDURE Phim_SearchByName
    @tuKhoa NVARCHAR(200) 
AS 
BEGIN
    
    IF (@tuKhoa IS NULL OR LTRIM(RTRIM(@tuKhoa)) = '')
    BEGIN
        SELECT MaPhim, TenPhim, TheLoai, ThoiLuong, NgayKhoiChieu, HinhAnh 
        FROM Phim;
        RETURN;
    END

    
    SELECT MaPhim, TenPhim, TheLoai, ThoiLuong, NgayKhoiChieu, HinhAnh 
    FROM Phim
    WHERE TenPhim LIKE N'%' + @tuKhoa + N'%';
END
GO

create procedure Phim_laytheolichchieu
    @malich varchar(15)
as
begin
    if not exists(
        select 1 from LichChieu lc
        join Phim p on lc.MaPhim = p.MaPhim
        where MaLichChieu = @malich
    )
    begin
        select -1 as Result
        return
    end
    select p.*
    from LichChieu lc
    join Phim p on lc.MaPhim = p.MaPhim
end
go

create procedure Phim_timphimhotnhat
    @ngay date
as
begin
    select top 1 
        p.TenPhim,
        count(v.MaVe) as SoVeBan
    from Ve v
    join LichChieu lc on v.MaLichChieu = lc.MaLichChieu
    join Phim p on lc.MaPhim = p.MaPhim
    where month(NgayChieu) = month(@ngay) and year(NgayChieu) = year(@ngay)
    group by p.TenPhim
    order by SoVeBan desc
end
go
USE [QuanLyRapChieuPhim]
GO

SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE PROC [dbo].[KhuyenMai_lay]
    @action NVARCHAR(20),
    @MaKM VARCHAR(20) = NULL
AS
BEGIN
    IF @action = 'SELECT_ALL'
        SELECT * FROM KhuyenMai

    ELSE IF @action = 'SELECT_ONE'
        SELECT * FROM KhuyenMai WHERE MaKM = @MaKM
END
GO

SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE PROC [dbo].[KiemTraDangNhap]
    @user VARCHAR(50),
    @pass VARCHAR(50)
AS
BEGIN
    SELECT tk.TenDangNhap as TenDangNhap, tk.MatKhau as MatKhau, nv.TenNV,tk.ChucVu
    FROM TaiKhoan tk
    JOIN NhanVien nv ON tk.TenDangNhap = nv.TenDangNhap
    WHERE tk.TenDangNhap = @user 
      AND tk.MatKhau = @pass 
      AND tk.TrangThai = 1
END
GO

create procedure PhongChieu_read_all
as
begin
    select MaPhong, TenPhong, SucChua, SoHang, SoCot 
    from PhongChieu
end
go

create procedure Ghe_read_Phong
    @maphong varchar(10)
as
begin
    if not exists(select 1 from Ghe where MaPhong = @maphong)
    begin
        select -1 as Result
        return
    end
    
    select * 
    from Ghe 
    where MaPhong = @maphong 
    order by SoGhe asc
end
go

create procedure KhachHang_doctatca
as
begin
    select MaKH, TenKH, SoDienThoai, NgaySinh 
    from KhachHang
end
go

create procedure KhachHang_timtheosdt
    @sdt varchar(15)
as
begin
    select MaKH, TenKH, SoDienThoai, NgaySinh 
    from KhachHang 
    where SoDienThoai = @sdt
end
go

create procedure KhachHang_them
    @maKH varchar(15),
    @tenKH nvarchar(100),
    @sdt varchar(15),
    @ngaySinh date
as
begin
    if exists (select 1 from KhachHang where MaKH = @maKH)
    begin
        select -1 as Result 
        return
    end
    if exists (select 1 from KhachHang where SoDienThoai = @sdt)
    begin
        select -2 as Result 
        return
    end
    insert into KhachHang (MaKH, TenKH, SoDienThoai, NgaySinh)
    values (@maKH, @tenKH, @sdt, @ngaySinh)
    
    select 1 as Result 
end
go
create procedure KhachHang_sua
    @maKH varchar(15),
    @tenKH nvarchar(100),
    @sdt varchar(15),
    @ngaySinh date
as
begin
    if not exists (select 1 from KhachHang where MaKH = @maKH)
    begin
        select -1 as Result
        return
    end

    update KhachHang
    set TenKH = @tenKH,
        SoDienThoai = @sdt,
        NgaySinh = @ngaySinh
    where MaKH = @maKH
    
    select 1 as Result
end
go
create procedure KhachHang_laymalonnhat
as
begin
    select top 1 MaKH 
    from KhachHang 
    order by MaKH desc
end
go

create procedure LichChieu_laytheomaphim
    @maphim varchar(15)
as
begin
    if not exists(select 1 from LichChieu where MaPhim = @maphim)
    begin
        select -1 as Result
        return
    end

    select 
        lc.MaLichChieu, lc.NgayChieu,lc.GioBatDau,lc.MaPhim,lc.MaPhong,p.TenPhim      
    from LichChieu lc
    join Phim p on lc.MaPhim = p.MaPhim
    where lc.MaPhim = @maphim
end
go
create procedure LichChieu_laytheongay
    @ngay date
as 
begin
    if not exists(select 1 from LichChieu where NgayChieu = @ngay)
    begin
        select -1 as Result
        return
    end 
    select lc.MaLichChieu, lc.NgayChieu, lc.GioBatDau, lc.MaPhim, lc.MaPhong, p.TenPhim 
    from LichChieu lc
    join Phim p on lc.MaPhim = p.MaPhim
    where lc.MaPhim = p.MaPhim and NgayChieu = @ngay
end
go

create procedure LichChieu_laylichchieuphimtheongay
    @maphim varchar(15),
    @ngay date
as 
begin
    if not exists(select 1 from LichChieu where NgayChieu = @ngay and MaPhim = @maphim)
    begin
        select -1 as Result
        return
    end
    select * from LichChieu where NgayChieu = @ngay and MaPhim = @maphim
end
go

create procedure Ghe_laytheomaphong
    @maphong varchar(15)
as
begin
    if not exists(select 1 from Ghe where MaPhong = @maphong)
    begin
        select -1 as Result
        return
    end
    select * from Ghe where MaPhong = @maphong order by SoGhe asc
end
go

create procedure Phong_tinhsophong
as
begin
    select count(distinct MaPhong) as SoPhong
    from PhongChieu
end
go

create procedure KhuyenMai_tao
    @MaKM varchar(15),
    @TenKM nvarchar(200),
    @Loai nvarchar(20),
    @GiaTri decimal(12,2),
    @NgayBatDau date,
    @NgayKetThuc date 
as
begin
    if (@Loai not in ('PERCENT', 'FIXED'))
    begin
        return
    end
    if (@NgayBatDau > @NgayKetThuc)
    begin 
        return
    end
    if (@GiaTri <= 0)
    begin 
        return
    end
    if exists (select 1 from KhuyenMai where MaKM = @MaKM)
    begin
        return
    end
    insert into KhuyenMai(MaKM, TenKM, Loai, GiaTri, NgayBatDau, NgayKetThuc)
    values (@MaKM, @TenKM, @Loai, @GiaTri, @NgayBatDau, @NgayKetThuc)
end
go

create procedure KhuyenMai_xoa
    @makm varchar(15)
as 
begin
    if not exists(select 1 from KhuyenMai where MaKM = @makm)
    begin
        return
    end
    update HoaDon set MaKM = null where MaKM = @makm
    delete from KhuyenMai where MaKM = @makm
end
go

create procedure KhuyenMai_sua
    @MaKM varchar(15),
    @TenKM nvarchar(200),
    @Loai nvarchar(20),
    @GiaTri decimal(12,2),
    @NgayBatDau date,
    @NgayKetThuc date 
as
begin
    if not exists(select 1 from KhuyenMai where MaKM = @MaKM)
    begin
        return
    end
    if (@Loai not in ('PERCENT', 'FIXED'))
    begin
        return
    end
    if (@NgayBatDau > @NgayKetThuc)
    begin
        return
    end
    if (@GiaTri <= 0)
    begin 
        return
    end
    update KhuyenMai
    set TenKM = @TenKM, Loai = @Loai, GiaTri = @GiaTri,
        NgayBatDau = @NgayBatDau, NgayKetThuc = @NgayKetThuc
    where MaKM = @MaKM
end
go

create procedure KhuyenMai_laytatca
as
begin
    if not exists(select 1 from KhuyenMai)
    begin
        select -1 as Result
        return
    end
    select * from KhuyenMai
end
go

create procedure DonDatVe_kiemtratrung
@madon varchar(15)
as 
begin
if exists(select 1 from DonDatVe where MaDon = @madon)
begin
select -1 as Result
return
end
if not exists(select 1 from DonDatVe where MaDon = @madon)
begin
select 1 as Result
return
end
end
go
create procedure DonDatVe_tao
    @MaDon varchar(15),
    @NgayDat datetime,
    @TongTien decimal(14,2),
    @MaNV varchar(15),
    @MaKH varchar(15) 
as
begin
    if exists(select 1 from DonDatVe where MaDon = @MaDon)
    begin
        return
    end
    if (@MaNV is null)
    begin
        return
    end
    insert into DonDatVe(MaDon, NgayDat, TongTien, MaNV, MaKH)
    values (@MaDon, @NgayDat, @TongTien, @MaNV, @MaKH)
end
go

create procedure Ve_capnhatmadondat
    @mave varchar(15),
    @madon varchar(15)
as 
begin
    update Ve
    set MaDon = @madon
    where MaVe = @mave
end
go

create procedure Ve_laytheolichchieu
    @malichchieu varchar(15)
as
begin
    if not exists(
        select 1 from LichChieu lc
        join Ve v on lc.MaLichChieu = v.MaLichChieu
        where v.MaLichChieu = @malichchieu
    )
    begin
        select -1 as Result
        return
    end
    select * from LichChieu lc
    join Ve v on lc.MaLichChieu = v.MaLichChieu
    where v.MaLichChieu = @malichchieu
end
go

create procedure Ve_demsovedabanvaongay
    @ngay date
as
begin
    select count(v.MaVe) as SoVeDaBan
    from Ve v
    join DonDatVe ddv on v.MaDon = ddv.MaDon
    join HoaDon hd on ddv.MaDon = hd.MaDon
    where cast(hd.NgayThanhToan as date) = @ngay and hd.TrangThai = N'Đã thanh toán' 
end
go

create procedure Ve_tinhtongsovedabanvaothang
    @thang date
as
begin
    select count(distinct v.MaVe) as SoVe
    from Ve v
    join DonDatVe ddv on v.MaDon = ddv.MaDon
    join HoaDon hd on hd.MaDon = ddv.MaDon
    where month(hd.NgayThanhToan) = month(@thang)
      and hd.TrangThai = N'Đã thanh toán'
      and year(hd.NgayThanhToan) = year(@thang)
end
go

create procedure HoaDon_tao
    @MaHoaDon varchar(15),
    @TongTien decimal(14,2),
    @ThueVAT decimal(5,2),
    @PhuongThuc nvarchar(30),
    @TrangThai nvarchar(30),
    @NgayThanhToan datetime,
    @MaDon varchar(15),
    @MaKM varchar(15)
as
begin
    if exists(select 1 from HoaDon where MaHoaDon = @MaHoaDon)
    begin
        return
    end
    if (@PhuongThuc not in (N'Tiền mặt', N'Chuyển khoản'))
    begin
        return
    end
    if (@TrangThai not in (N'Chưa thanh toán', N'Đã thanh toán', N'Đã hủy'))
    begin
        return
    end
    insert into HoaDon(MaHoaDon, TongTien, ThueVAT, PhuongThuc, TrangThai, NgayThanhToan, MaDon, MaKM)
    values (@MaHoaDon, @TongTien, @ThueVAT, @PhuongThuc, @TrangThai, @NgayThanhToan, @MaDon, @MaKM)
end
go

create procedure HoaDon_tinhtientheongay
    @ngay date
as 
begin
    if (@ngay > cast(getdate() as date))
    begin
        select 0 as DoanhThu
        return
    end
    if not exists(select 1 from HoaDon where cast(NgayThanhToan as date) = @ngay and TrangThai = N'Đã thanh toán')
    begin
        select 0 as DoanhThu
        return
    end
    select sum(HoaDon.TongTien) as DoanhThu, cast(NgayThanhToan as date) as ngay
    from HoaDon
    where cast(NgayThanhToan as date) = @ngay and TrangThai = N'Đã thanh toán'
    group by cast(NgayThanhToan as date)
end
go

create procedure HoaDon_tinhdoanhthu
as 
begin
    if not exists(select 1 from HoaDon)
    begin
        select 0 as DoanhThu
        return
    end
    select sum(TongTien) as DoanhThu, TrangThai
    from HoaDon
    where TrangThai = N'Đã thanh toán'
    group by TrangThai
end
go

create procedure HoaDon_tinhdoanhthutheothang
    @thang date
as
begin
    if not exists(
        select 1 from HoaDon
        where month(NgayThanhToan) = month(@thang)
          and year(NgayThanhToan) = year(@thang)
          and TrangThai = N'Đã thanh toán'
    )
    begin
        select 0 as DoanhThu
        return
    end
    select sum(TongTien) as DoanhThu 
    from HoaDon 
    where month(NgayThanhToan) = month(@thang)
      and year(NgayThanhToan) = year(@thang)
      and TrangThai = N'Đã thanh toán' 
    group by TrangThai
end
go

create procedure HoaDon_tinhdoanhthutheophim
    @maPhim varchar(15)
as 
begin
    if not exists(
        select 1 from HoaDon hd
        join DonDatVe ddv on hd.MaDon = ddv.MaDon
        join Ve v on v.MaDon = ddv.MaDon
        join LichChieu lc on lc.MaLichChieu = v.MaLichChieu
        where MaPhim = @maPhim and hd.TrangThai = N'Đã thanh toán'
    )
    begin
        select 0 as DoanhThu
        return
    end
    select sum(hd.TongTien) as DoanhThu
    from HoaDon hd
    where hd.MaDon in (
        select distinct ddv.MaDon
        from DonDatVe ddv
        join Ve v on v.MaDon = ddv.MaDon
        join LichChieu lc on lc.MaLichChieu = v.MaLichChieu
        where lc.MaPhim = @maPhim
    )
end
go

create procedure HoaDon_tinhdoanhthuphimtheongay
    @maPhim varchar(15),
    @ngay date
as
begin
    if not exists(
        select 1 from HoaDon hd
        join DonDatVe ddv on hd.MaDon = ddv.MaDon
        join Ve v on v.MaDon = ddv.MaDon
        join LichChieu lc on lc.MaLichChieu = v.MaLichChieu
        where MaPhim = @maPhim and hd.TrangThai = N'Đã thanh toán'
          and cast(hd.NgayThanhToan as date) = @ngay
    )
    begin
        select 0 as DoanhThu
        return
    end
    select sum(hd.TongTien) as DoanhThu
    from HoaDon hd
    where hd.MaDon in (
        select distinct ddv.MaDon
        from DonDatVe ddv
        join Ve v on v.MaDon = ddv.MaDon
        join LichChieu lc on lc.MaLichChieu = v.MaLichChieu
        where lc.MaPhim = @maPhim
    )
    and cast(hd.NgayThanhToan as date) = @ngay
end
go

create procedure HoaDon_chitiet1
    @mahd varchar(15)
as
begin
    if not exists(select 1 from HoaDon where MaHoaDon = @mahd)
    begin
        select -1 as Result
        return
    end
    select hd.MaHoaDon, hd.NgayThanhToan, nv.TenNV, k.TenKH, hd.PhuongThuc,
           p.TenPhim, pc.TenPhong, l.GioBatDau, l.NgayChieu,
           count(distinct v.MaVe) as SoLuongVe, hd.TongTien, hd.ThueVAT
    from HoaDon hd
    join DonDatVe d on hd.MaDon = d.MaDon
    join Ve v on d.MaDon = v.MaDon
    join LichChieu l on l.MaLichChieu = v.MaLichChieu
    join Phim p on p.MaPhim = l.MaPhim
    join PhongChieu pc on l.MaPhong = pc.MaPhong
    join NhanVien nv on nv.MaNV = d.MaNV
    join KhachHang k on k.MaKH = d.MaKH
    where hd.MaHoaDon = @mahd
    group by hd.MaHoaDon, hd.NgayThanhToan, nv.TenNV, k.TenKH, hd.PhuongThuc,
             p.TenPhim, pc.TenPhong, l.GioBatDau, l.NgayChieu, hd.TongTien, hd.ThueVAT
end
go

create procedure HoaDon_chitiet2
    @mahd varchar(15)
as 
begin
    if not exists(select 1 from HoaDon where MaHoaDon = @mahd)
    begin
        select -1 as Result
        return
    end
    select v.MaVe, v.Gia, v.MaGhe
    from HoaDon hd
    join DonDatVe d on hd.MaDon = d.MaDon
    join Ve v on d.MaDon = v.MaDon
    where hd.MaHoaDon = @mahd
end
go

create procedure HoaDon_timhoadon
    @mahd varchar(15)
as 
begin
    if not exists(select 1 from HoaDon where MaHoaDon = @mahd)
    begin
        select -1 as Result
        return
    end
    select * 
    from HoaDon 
    where MaHoaDon = @mahd
end
go

create procedure HoaDon_laytatca
as
begin
    if not exists(select 1 from HoaDon)
    begin
        select -1 as Result
        return
    end
    select * from HoaDon
end
go
create procedure HoaDon_huyhoadon
    @mahd varchar(15)
as
begin
    if not exists(select 1 from HoaDon where MaHoaDon = @mahd)
    begin
        return
    end
    if not exists(
        select 1 from HoaDon
        where MaHoaDon = @mahd
          and datediff(minute, HoaDon.NgayThanhToan, getdate()) < 30
          and TrangThai not in (N'Đã hủy')
    )
    begin
        return
    end
    update Ve
    set MaDon = null
    where MaDon in(select hd.MaDon from HoaDon hd join DonDatVe ddv on hd.MaDon = ddv.MaDon
    where hd.MaHoaDon=@mahd )
    update HoaDon
    set TrangThai = N'Đã hủy'
    where MaHoaDon = @mahd
      and datediff(minute, NgayThanhToan, getdate()) < 30
      and TrangThai not in (N'Đã hủy')
end
go
create procedure HoaDon_huyhoadonadmin
    @mahd varchar(15)
as
begin
    if not exists(select 1 from HoaDon where MaHoaDon = @mahd)
    begin
        return
    end
    update Ve
    set MaDon = null
    where MaDon in(select hd.MaDon from HoaDon hd join DonDatVe ddv on hd.MaDon = ddv.MaDon
    where hd.MaHoaDon=@mahd )
    update HoaDon
    set TrangThai = N'Đã hủy'
    where MaHoaDon = @mahd
      and TrangThai not in (N'Đã hủy')
end
go

create procedure NhanVien_timtheoten
@ten nvarchar(100)
as
begin
select * from NhanVien
where TenNV = @ten
end    
go

create procedure ThongKe_tinhsovedabantheolichchieu
    @MaLichChieu varchar(15)
as
begin
    select 
        count(distinct v.MaVe) as SoVeDaBan
    from LichChieu lc
    join Ve v on lc.MaLichChieu = v.MaLichChieu
    where lc.MaLichChieu =@MaLichChieu and v.MaDon is not null
end
go
create procedure ThongKe_tinhsovetheolichchieu
@malichchieu varchar(15)
as
begin
      select 
        count(distinct v.MaVe)
    from LichChieu lc
    join Ve v on lc.MaLichChieu = v.MaLichChieu
    where lc.MaLichChieu = @malichchieu
end
go
create procedure ThongKe_thongkephim
as
begin
    select 
        p.TenPhim,
        p.TheLoai,
        count(distinct lc.MaLichChieu) as SoSuatChieu,
        count(distinct g.MaGhe) as TongSoVe,
        count(distinct v.MaVe) as VeDaBan
    from Phim p
    left join LichChieu lc on p.MaPhim = lc.MaPhim
    left join Ghe g on lc.MaPhong = g.MaPhong
    left join Ve v on lc.MaLichChieu = v.MaLichChieu
    group by p.TenPhim, p.TheLoai
end
go

insert into Phim values 
('PH001', N'Avengers', N'Hành động', 120, '2026-04-01', 'img/endgame.jpg'),
('PH002', N'Toy Story 4', N'Hoạt hình', 100, '2019-06-21', 'img/toystory4.jpg'),
('PH003', N'Dune', N'Khoa học viễn tưởng', 155, '2021-10-22', 'img/dune.jpg'),
('PH004', N'No Time To Die', N'Hành động', 163, '2021-10-08', 'img/notimetodie.jpg'),
('PH005', N'Spiderman: No Way Home', N'Hành động', 148, '2021-12-17', 'img/nowayhome.jpg'),
('PH006', N'Mai', N'Tình cảm', 120, '2024-02-10', 'img/mai.jpg'),
('PH007', N'Nhà Bà Nữ', N'Hài', 110, '2023-01-22', 'img/nhabanu.jpg'),
('PH008', N'Bộ Tứ Báo Thủ', N'Hài', 115, '2024-01-01', 'img/botubaothu.jpg'),
('PH009', N'Nụ Hôn Bạc Tỉ', N'Tình cảm', 105, '2025-02-14', 'img/nuhonbacti.jpg'),
('PH010', N'Thám Tử Kiên', N'Hình sự', 130, '2024-06-01', 'img/thamtukien.jpg'),
('PH011', N'Thanh Gươm Diệt Quỷ', N'Anime', 120, '2023-03-03', 'img/thanhguomdietquy.jpg'),
('PH012', N'Venom: Kèo Cuối', N'Hành động', 120, '2024-10-01', 'img/venom.jpg'),
('PH013', N'Conan Movie 27', N'Anime', 110, '2024-04-12', 'img/conan27.jpg'),
('PH014', N'The Lion King', N'Hoạt hình', 118, '2019-07-19', 'img/lionking.jpg');

insert into PhongChieu values 
('PHONG001', N'Rạp Chiếu 01', 48, 6, 8),
('PHONG002', N'Rạp Chiếu 02', 48, 6, 8),
('PHONG003', N'Rạp Chiếu 03', 48, 6, 8),
('PHONG004', N'Rạp Chiếu 04', 48, 6, 8)

DECLARE @phong INT = 1

WHILE @phong <= 4
BEGIN
    DECLARE @hang CHAR = 'A'
    DECLARE @stt INT = 1

    WHILE @hang <= 'F'
    BEGIN
        DECLARE @cot INT = 1

        WHILE @cot <= 8
        BEGIN
            INSERT INTO Ghe
            VALUES (
                @hang + CAST(@phong AS VARCHAR) + '0' + CAST(@cot AS VARCHAR), 
                @hang,
                @stt,
                N'Trống',
                'PHONG00' + CAST(@phong AS VARCHAR)
            )

            SET @stt = @stt + 1
            SET @cot = @cot + 1
        END

        SET @hang = CHAR(ASCII(@hang) + 1)
    END

    SET @phong = @phong + 1
END

go
INSERT INTO LichChieu VALUES 

('LC001', '2026-05-06', '09:00', 'PH001', 'PHONG001'),
('LC002', '2026-05-07', '13:00', 'PH001', 'PHONG002'),
('LC003', '2026-05-08', '18:00', 'PH001', 'PHONG003'),

('LC004', '2026-05-06', '09:00', 'PH002', 'PHONG001'),
('LC005', '2026-05-07', '13:00', 'PH002', 'PHONG002'),
('LC006', '2026-05-08', '18:00', 'PH002', 'PHONG003'),

('LC007', '2026-05-06', '09:00', 'PH003', 'PHONG001'),
('LC008', '2026-05-07', '13:00', 'PH003', 'PHONG002'),
('LC009', '2026-05-08', '18:00', 'PH003', 'PHONG003'),

('LC010', '2026-05-07', '09:00', 'PH004', 'PHONG001'),
('LC011', '2026-05-08', '13:00', 'PH004', 'PHONG002'),
('LC012', '2026-05-09', '18:00', 'PH004', 'PHONG003'),

('LC013', '2026-05-07', '09:00', 'PH005', 'PHONG001'),
('LC014', '2026-05-08', '13:00', 'PH005', 'PHONG002'),
('LC015', '2026-05-09', '18:00', 'PH005', 'PHONG003'),

('LC016', '2026-05-8', '09:00', 'PH006', 'PHONG001'),
('LC017', '2026-05-9', '13:00', 'PH006', 'PHONG002'),
('LC018', '2026-05-10', '18:00', 'PH006', 'PHONG003'),

('LC019', '2026-05-8', '09:00', 'PH007', 'PHONG001'),
('LC020', '2026-05-9', '13:00', 'PH007', 'PHONG002'),
('LC021', '2026-05-11', '18:00', 'PH007', 'PHONG003'),

('LC022', '2026-05-12', '09:00', 'PH008', 'PHONG001'),
('LC023', '2026-05-12', '13:00', 'PH008', 'PHONG002'),
('LC024', '2026-05-12', '18:00', 'PH008', 'PHONG003'),

('LC025', '2026-05-13', '09:00', 'PH009', 'PHONG001'),
('LC026', '2026-05-13', '13:00', 'PH009', 'PHONG002'),
('LC027', '2026-05-13', '18:00', 'PH009', 'PHONG003'),

('LC028', '2026-05-14', '09:00', 'PH010', 'PHONG001'),
('LC029', '2026-05-14', '13:00', 'PH010', 'PHONG002'),
('LC030', '2026-05-14', '18:00', 'PH010', 'PHONG003'),

('LC031', '2026-05-15', '09:00', 'PH011', 'PHONG001'),
('LC032', '2026-05-15', '13:00', 'PH011', 'PHONG002'),
('LC033', '2026-05-15', '18:00', 'PH011', 'PHONG003'),

('LC034', '2026-05-16', '09:00', 'PH012', 'PHONG001'),
('LC035', '2026-05-16', '13:00', 'PH012', 'PHONG002'),
('LC036', '2026-05-16', '18:00', 'PH012', 'PHONG003'),

('LC037', '2026-05-17', '09:00', 'PH013', 'PHONG001'),
('LC038', '2026-05-17', '13:00', 'PH013', 'PHONG002'),
('LC039', '2026-05-17', '18:00', 'PH013', 'PHONG003'),

('LC040', '2026-05-18', '09:00', 'PH014', 'PHONG001'),
('LC041', '2026-05-18', '13:00', 'PH014', 'PHONG002'),
('LC042', '2026-05-18', '18:00', 'PH014', 'PHONG003');						   

insert into TaiKhoan values
('admin1', '123',N'ADMIN', 1),
('admin2', '123',N'ADMIN', 1),
('user1', '123',N'Nhân viên', 1),
('user2', '123',N'Nhân viên', 0);

insert into NhanVien values 
('NV001', N'Nguyễn Văn A', N'Nam', '1995-05-01', '0900000001', N'HCM', 'a@gmail.com', 'admin1'),
('NV002', N'Trần Thị B', N'Nữ', '1998-08-10', '0900000002', N'HCM', 'b@gmail.com', 'admin2'),
('NV003', N'Lê Văn E', N'Nam', '1999-01-01', '0933333333', N'HCM', 'e@gmail.com', 'user1'),
('NV004', N'Nguyễn Thị F', N'Nữ', '2000-02-02', '0944444444', N'HCM', 'f@gmail.com', 'user2');

insert into KhachHang values 
('KH001', N'Lê Văn C', '0911111111', '2000-01-01'),
('KH002', N'Phạm Thị D', '0922222222', '2001-02-02'),
('KH003', N'Hoàng Văn G', '0930000000', '2002-03-03'),
('KH004', N'Nguyễn Văn H', '0940000000', '2003-04-04'),
('KH005', N'Lê Thị I', '0950000000', '2004-05-05');

insert into DonDatVe values 
('D100', getdate(), 300000, 'NV001', 'KH001'),
('D101', getdate(), 200000, 'NV002', 'KH002'),
('D102', GETDATE(), 150000, 'NV003', 'KH003'),
('D103', GETDATE(), 200000, 'NV004', 'KH004'),
('D104', GETDATE(), 250000, 'NV001', 'KH005'),
('D105', GETDATE(), 300000, 'NV002', 'KH003');

insert into Ve values 
('V001', 90000, 'LC001', 'A101', 'D100'), 
('V002', 100000, 'LC001', 'A102', 'D100'), 
('V003', 110000, 'LC001', 'A103', 'D100'), 
('V004', 120000, 'LC001', 'A104', 'D101'), 
('V005', 130000, 'LC001', 'A105', 'D101'),
('V006', 140000, 'LC002', 'A201', 'D102'),
('V007', 150000, 'LC003', 'A202', 'D102'),
('V008', 160000, 'LC004', 'A203', 'D103'),
('V009', 170000, 'LC005', 'A301', 'D104'),
('V010', 180000, 'LC006', 'A302', 'D105');

insert into KhuyenMai values 
('KM001', N'Giảm 10%', 'PERCENT', 10, '2026-01-01', '2026-12-31')

insert into HoaDon values 
('HD100', 300000, 10, N'Tiền mặt', N'Đã thanh toán', getdate(), 'D100', null),
('HD101', 200000, 10, N'Tiền mặt', N'Đã thanh toán', getdate(), 'D101', null)

CREATE PROC LichChieu_them
    @MaLichChieu VARCHAR(15),
    @NgayChieu DATE,
    @GioBatDau TIME,
    @MaPhim VARCHAR(15),
    @MaPhong VARCHAR(15)
AS
BEGIN
    IF EXISTS (SELECT 1 FROM LichChieu WHERE MaLichChieu = @MaLichChieu)
        RETURN

    INSERT INTO LichChieu
    VALUES (@MaLichChieu, @NgayChieu, @GioBatDau, @MaPhim, @MaPhong)
END
GO

CREATE PROC LichChieu_sua
    @MaLichChieu VARCHAR(15),
    @NgayChieu DATE,
    @GioBatDau TIME,
    @MaPhim VARCHAR(15),
    @MaPhong VARCHAR(15)
AS
BEGIN
    UPDATE LichChieu
    SET NgayChieu = @NgayChieu,
        GioBatDau = @GioBatDau,
        MaPhim = @MaPhim,
        MaPhong = @MaPhong
    WHERE MaLichChieu = @MaLichChieu
END
GO

CREATE PROC LichChieu_xoa
    @MaLichChieu VARCHAR(15)
AS
BEGIN
    DELETE FROM LichChieu
    WHERE MaLichChieu = @MaLichChieu
END
GO

CREATE PROC LichChieu_laytatca
AS
BEGIN
    SELECT lc.MaLichChieu,
           lc.NgayChieu,
           lc.GioBatDau,
           lc.MaPhim,
           p.TenPhim,
           lc.MaPhong
    FROM LichChieu lc
    JOIN Phim p ON lc.MaPhim = p.MaPhim
END
GO

CREATE PROC LichChieu_checkTrung
    @MaPhong VARCHAR(15),
    @Ngay DATE,
    @Gio TIME
AS
BEGIN
    SELECT COUNT(*) AS TonTai
    FROM LichChieu
    WHERE MaPhong = @MaPhong
      AND NgayChieu = @Ngay
      AND GioBatDau = @Gio
END
GO

CREATE PROC [dbo].[PhongChieu_lay]
    @action NVARCHAR(20),
    @MaPhong VARCHAR(15) = NULL
AS
BEGIN
    IF @action = 'SELECT_ALL'
        SELECT * FROM PhongChieu

    ELSE IF @action = 'SELECT_ONE'
        SELECT * FROM PhongChieu WHERE MaPhong = @MaPhong
END
GO

CREATE PROCEDURE [dbo].[PhongChieu_laytatca]
AS
BEGIN
    IF NOT EXISTS (SELECT 1 FROM PhongChieu)
    BEGIN
        SELECT -1 AS Result
        RETURN
    END
    SELECT * FROM PhongChieu
END
GO

CREATE PROCEDURE [dbo].[PhongChieu_tao]
    @MaPhong  VARCHAR(15),
    @TenPhong NVARCHAR(100),
    @SucChua  INT,
    @SoHang   INT,
    @SoCot    INT
AS
BEGIN
    IF EXISTS (SELECT 1 FROM PhongChieu WHERE MaPhong = @MaPhong)
        RETURN

    IF (@SucChua <= 0 OR @SoHang <= 0 OR @SoCot <= 0)
        RETURN

    
    IF (@SucChua <> @SoHang * @SoCot)
        RETURN

    INSERT INTO PhongChieu (MaPhong, TenPhong, SucChua, SoHang, SoCot)
    VALUES (@MaPhong, @TenPhong, @SucChua, @SoHang, @SoCot)

    
    DECLARE @h INT = 1
    DECLARE @c INT
    DECLARE @hang CHAR(1)
    DECLARE @maGhe VARCHAR(15)

    WHILE @h <= @SoHang
    BEGIN
        SET @hang = CHAR(64 + @h)  
        SET @c = 1
        WHILE @c <= @SoCot
        BEGIN
            SET @maGhe = @MaPhong + '_' + @hang + CAST(@c AS VARCHAR)
            INSERT INTO Ghe (MaGhe, Hang, SoGhe, TrangThai, MaPhong)
            VALUES (@maGhe, @hang, @c, N'Trống', @MaPhong)
            SET @c = @c + 1
        END
        SET @h = @h + 1
    END
END
GO

CREATE PROCEDURE [dbo].[PhongChieu_sua]
@MaPhong  VARCHAR(15),
    @TenPhong NVARCHAR(100),
    @SucChua  INT,
    @SoHang   INT,
    @SoCot    INT
AS
BEGIN
    IF NOT EXISTS (SELECT 1 FROM PhongChieu WHERE MaPhong = @MaPhong)
        RETURN

    IF (@SucChua <= 0 OR @SoHang <= 0 OR @SoCot <= 0)
        RETURN

    IF (@SucChua <> @SoHang * @SoCot)
        RETURN

    UPDATE PhongChieu
    SET TenPhong = @TenPhong,
        SucChua  = @SucChua,
        SoHang   = @SoHang,
        SoCot    = @SoCot
    WHERE MaPhong = @MaPhong
END
GO

CREATE PROCEDURE [dbo].[PhongChieu_xoa]
    @MaPhong VARCHAR(15)
AS
BEGIN
    IF NOT EXISTS (SELECT 1 FROM PhongChieu WHERE MaPhong = @MaPhong)
        RETURN

    
    IF EXISTS (SELECT 1 FROM LichChieu WHERE MaPhong = @MaPhong)
    BEGIN
        SELECT -1 AS Result
        RETURN
    END

    DELETE FROM Ghe WHERE MaPhong = @MaPhong
    DELETE FROM PhongChieu WHERE MaPhong = @MaPhong
END
GO
go
create procedure TaiKhoan_laytatca
as
begin
    select TenDangNhap, MatKhau, ChucVu, TrangThai 
    from TaiKhoan
end
go

create procedure TaiKhoan_them
    @TenDangNhap varchar(50),
    @MatKhau varchar(50),
    @ChucVu varchar(30),
    @TrangThai bit
as
begin
    if exists (select 1 from TaiKhoan where TenDangNhap = @TenDangNhap)
    begin
        select -1 as Result 
        return
    end
    insert into TaiKhoan(TenDangNhap, MatKhau, ChucVu, TrangThai)
    values (@TenDangNhap, @MatKhau, @ChucVu, @TrangThai)
    
    select 1 as Result 
end
go

create procedure TaiKhoan_sua
    @TenDangNhap varchar(50),
    @MatKhau varchar(50),
    @ChucVu varchar(30),
    @TrangThai bit
as
begin
    if not exists (select 1 from TaiKhoan where TenDangNhap = @TenDangNhap)
    begin
        select -1 as Result 
        return
    end
    update TaiKhoan
    set MatKhau = @MatKhau, ChucVu = @ChucVu, TrangThai = @TrangThai
    where TenDangNhap = @TenDangNhap
    
    select 1 as Result 
end
go

create procedure TaiKhoan_xoa
    @TenDangNhap varchar(50)
as
begin
    
    if exists (select 1 from NhanVien where TenDangNhap = @TenDangNhap)
    begin
        select -2 as Result 
        return
    end
    delete from TaiKhoan where TenDangNhap = @TenDangNhap
    select 1 as Result
end
go

create procedure NhanVien_doctatca
as
begin
    select nv.MaNV, nv.TenNV, tk.ChucVu, nv.GioiTinh, nv.NgaySinh, 
           nv.SoDienThoai, nv.DiaChi, nv.Email, nv.TenDangNhap, tk.MatKhau, tk.TrangThai
    from NhanVien nv
    join TaiKhoan tk on nv.TenDangNhap = tk.TenDangNhap
end
go

create procedure NhanVien_timkiemtheoma
    @MaNV varchar(15)
as
begin
    select nv.MaNV, nv.TenNV, tk.ChucVu, nv.GioiTinh, nv.NgaySinh, 
           nv.SoDienThoai, nv.DiaChi, nv.Email, nv.TenDangNhap, tk.MatKhau, tk.TrangThai
    from NhanVien nv
    join TaiKhoan tk on nv.TenDangNhap = tk.TenDangNhap
    where nv.MaNV = @MaNV
end
go

create procedure NhanVien_timkiemtheotenhoacsdt
    @TuKhoa nvarchar(100)
as
begin
    select nv.MaNV, nv.TenNV, tk.ChucVu, nv.GioiTinh, nv.NgaySinh, 
           nv.SoDienThoai, nv.DiaChi, nv.Email, nv.TenDangNhap, tk.MatKhau, tk.TrangThai
    from NhanVien nv
    join TaiKhoan tk on nv.TenDangNhap = tk.TenDangNhap
    where nv.TenNV like N'%' + @TuKhoa + N'%' 
       or nv.SoDienThoai like '%' + @TuKhoa + '%'
end
go

create procedure NhanVien_them
@MaNV varchar(15),
    @TenNV nvarchar(100),
    @GioiTinh nvarchar(10),
    @NgaySinh date,
    @SoDienThoai varchar(15),
    @DiaChi nvarchar(200),
    @Email varchar(100),
    @TenDangNhap varchar(50),
    @MatKhau varchar(50),
    @ChucVu varchar(30)
as
begin
    begin transaction;
    begin try
        
        if exists (select 1 from TaiKhoan where TenDangNhap = @TenDangNhap)
        begin
            rollback transaction;
            select -1 as Result; 
            return;
        end
        if exists (select 1 from NhanVien where MaNV = @MaNV)
        begin
            rollback transaction;
            select -2 as Result; 
            return;
        end

        
        insert into TaiKhoan (TenDangNhap, MatKhau, ChucVu, TrangThai)
        values (@TenDangNhap, @MatKhau, @ChucVu, 1);

        
        insert into NhanVien (MaNV, TenNV, GioiTinh, NgaySinh, SoDienThoai, DiaChi, Email, TenDangNhap)
        values (@MaNV, @TenNV, @GioiTinh, @NgaySinh, @SoDienThoai, @DiaChi, @Email, @TenDangNhap);

        commit transaction;
        select 1 as Result; 
    end try
    begin catch
        rollback transaction;
        select 0 as Result; 
    end catch
end
go

create procedure NhanVien_sua
    @MaNV varchar(15),
    @TenNV nvarchar(100),
    @GioiTinh nvarchar(10),
    @NgaySinh date,
    @SoDienThoai varchar(15),
    @DiaChi nvarchar(200),
    @Email varchar(100),
    @MatKhau varchar(50),
    @ChucVu varchar(30)
as
begin
    begin transaction;
    begin try
        if not exists (select 1 from NhanVien where MaNV = @MaNV)
        begin
            rollback transaction;
            select -1 as Result; 
            return;
        end

        declare @TenDangNhap varchar(50);
        select @TenDangNhap = TenDangNhap from NhanVien where MaNV = @MaNV;

        update NhanVien 
        set TenNV = @TenNV, GioiTinh = @GioiTinh, NgaySinh = @NgaySinh, 
            SoDienThoai = @SoDienThoai, DiaChi = @DiaChi, Email = @Email
        where MaNV = @MaNV;

        update TaiKhoan 
        set MatKhau = @MatKhau, ChucVu = @ChucVu
        where TenDangNhap = @TenDangNhap;

        commit transaction;
        select 1 as Result; 
    end try
    begin catch
        rollback transaction;
        select 0 as Result; 
    end catch
end
go

create procedure NhanVien_xoa
    @MaNV varchar(15)
as
begin
    begin transaction;
    begin try
        if not exists (select 1 from NhanVien where MaNV = @MaNV)
        begin
            rollback transaction;
            select -1 as Result; 
            return;
        end

        declare @TenDangNhap varchar(50);
        select @TenDangNhap = TenDangNhap from NhanVien where MaNV = @MaNV;

        
if exists (select 1 from DonDatVe where MaNV = @MaNV)
        begin
            update TaiKhoan set TrangThai = 0 where TenDangNhap = @TenDangNhap;
            commit transaction;
            select 2 as Result; 
            return;
        end

        delete from NhanVien where MaNV = @MaNV;
        delete from TaiKhoan where TenDangNhap = @TenDangNhap;

        commit transaction;
        select 1 as Result; 
    end try
    begin catch
        rollback transaction;
        select 0 as Result; 
    end catch
end
go

GO

insert into Phim values 
('PH001', N'Avengers', N'Hành động', 120, '2026-04-01', 'img/endgame.jpg'),
('PH002', N'Toy Story 4', N'Hoạt hình', 100, '2019-06-21', 'img/toystory4.jpg'),
('PH003', N'Dune', N'Khoa học viễn tưởng', 155, '2021-10-22', 'img/dune.jpg'),
('PH004', N'No Time To Die', N'Hành động', 163, '2021-10-08', 'img/notimetodie.jpg'),
('PH005', N'Spiderman: No Way Home', N'Hành động', 148, '2021-12-17', 'img/nowayhome.jpg'),
('PH006', N'Mai', N'Tình cảm', 120, '2024-02-10', 'img/mai.jpg'),
('PH007', N'Nhà Bà Nữ', N'Hài', 110, '2023-01-22', 'img/nhabanu.jpg'),
('PH008', N'Bộ Tứ Báo Thủ', N'Hài', 115, '2024-01-01', 'img/botubaothu.jpg'),
('PH009', N'Nụ Hôn Bạc Tỉ', N'Tình cảm', 105, '2025-02-14', 'img/nuhonbacti.jpg'),
('PH010', N'Thám Tử Kiên', N'Hình sự', 130, '2024-06-01', 'img/thamtukien.jpg'),
('PH011', N'Thanh Gươm Diệt Quỷ', N'Anime', 120, '2023-03-03', 'img/thanhguomdietquy.jpg'),
('PH012', N'Venom: Kèo Cuối', N'Hành động', 120, '2024-10-01', 'img/venom.jpg'),
('PH013', N'Conan Movie 27', N'Anime', 110, '2024-04-12', 'img/conan27.jpg'),
('PH014', N'The Lion King', N'Hoạt hình', 118, '2019-07-19', 'img/lionking.jpg');

insert into PhongChieu values 
('PHONG001', N'Rạp Chiếu 01', 48, 6, 8),
('PHONG002', N'Rạp Chiếu 02', 48, 6, 8),
('PHONG003', N'Rạp Chiếu 03', 48, 6, 8),
('PHONG004', N'Rạp Chiếu 04', 48, 6, 8)

DECLARE @phong INT = 1

WHILE @phong <= 4
BEGIN
    DECLARE @hang CHAR = 'A'
    DECLARE @stt INT = 1

    WHILE @hang <= 'F'
    BEGIN
        DECLARE @cot INT = 1

        WHILE @cot <= 8
        BEGIN
            INSERT INTO Ghe
            VALUES (
                @hang + CAST(@phong AS VARCHAR) + '0' + CAST(@cot AS VARCHAR), -- A101, A201...
                @hang,
                @stt,
                N'Trống',
                'PHONG00' + CAST(@phong AS VARCHAR)
            )

            SET @stt = @stt + 1
            SET @cot = @cot + 1
        END

        SET @hang = CHAR(ASCII(@hang) + 1)
    END

    SET @phong = @phong + 1
END

go
INSERT INTO LichChieu VALUES 

-- PH001
('LC001', '2026-05-06', '09:00', 'PH001', 'PHONG001'),
('LC002', '2026-05-07', '13:00', 'PH001', 'PHONG002'),
('LC003', '2026-05-08', '18:00', 'PH001', 'PHONG003'),

-- PH002
('LC004', '2026-05-06', '09:00', 'PH002', 'PHONG001'),
('LC005', '2026-05-07', '13:00', 'PH002', 'PHONG002'),
('LC006', '2026-05-08', '18:00', 'PH002', 'PHONG003'),

-- PH003
('LC007', '2026-05-06', '09:00', 'PH003', 'PHONG001'),
('LC008', '2026-05-07', '13:00', 'PH003', 'PHONG002'),
('LC009', '2026-05-08', '18:00', 'PH003', 'PHONG003'),

-- PH004
('LC010', '2026-05-07', '09:00', 'PH004', 'PHONG001'),
('LC011', '2026-05-08', '13:00', 'PH004', 'PHONG002'),
('LC012', '2026-05-09', '18:00', 'PH004', 'PHONG003'),

-- PH005
('LC013', '2026-05-07', '09:00', 'PH005', 'PHONG001'),
('LC014', '2026-05-08', '13:00', 'PH005', 'PHONG002'),
('LC015', '2026-05-09', '18:00', 'PH005', 'PHONG003'),

-- PH006
('LC016', '2026-05-8', '09:00', 'PH006', 'PHONG001'),
('LC017', '2026-05-9', '13:00', 'PH006', 'PHONG002'),
('LC018', '2026-05-10', '18:00', 'PH006', 'PHONG003'),

-- PH007
('LC019', '2026-05-8', '09:00', 'PH007', 'PHONG001'),
('LC020', '2026-05-9', '13:00', 'PH007', 'PHONG002'),
('LC021', '2026-05-11', '18:00', 'PH007', 'PHONG003'),

-- PH008
('LC022', '2026-05-12', '09:00', 'PH008', 'PHONG001'),
('LC023', '2026-05-12', '13:00', 'PH008', 'PHONG002'),
('LC024', '2026-05-12', '18:00', 'PH008', 'PHONG003'),

-- PH009
('LC025', '2026-05-13', '09:00', 'PH009', 'PHONG001'),
('LC026', '2026-05-13', '13:00', 'PH009', 'PHONG002'),
('LC027', '2026-05-13', '18:00', 'PH009', 'PHONG003'),

-- PH010
('LC028', '2026-05-14', '09:00', 'PH010', 'PHONG001'),
('LC029', '2026-05-14', '13:00', 'PH010', 'PHONG002'),
('LC030', '2026-05-14', '18:00', 'PH010', 'PHONG003'),

-- PH011
('LC031', '2026-05-15', '09:00', 'PH011', 'PHONG001'),
('LC032', '2026-05-15', '13:00', 'PH011', 'PHONG002'),
('LC033', '2026-05-15', '18:00', 'PH011', 'PHONG003'),

-- PH012
('LC034', '2026-05-16', '09:00', 'PH012', 'PHONG001'),
('LC035', '2026-05-16', '13:00', 'PH012', 'PHONG002'),
('LC036', '2026-05-16', '18:00', 'PH012', 'PHONG003'),

-- PH013
('LC037', '2026-05-17', '09:00', 'PH013', 'PHONG001'),
('LC038', '2026-05-17', '13:00', 'PH013', 'PHONG002'),
('LC039', '2026-05-17', '18:00', 'PH013', 'PHONG003'),

-- PH014
('LC040', '2026-05-18', '09:00', 'PH014', 'PHONG001'),
('LC041', '2026-05-18', '13:00', 'PH014', 'PHONG002'),
('LC042', '2026-05-18', '18:00', 'PH014', 'PHONG003');						   

insert into TaiKhoan values
('admin1', '123',N'ADMIN', 1),
('admin2', '123',N'ADMIN', 1),
('user1', '123',N'Nhân viên', 1),
('user2', '123',N'Nhân viên', 0);

insert into NhanVien values 
('NV001', N'Nguyễn Văn A', N'Nam', '1995-05-01', '0900000001', N'HCM', 'a@gmail.com', 'admin1'),
('NV002', N'Trần Thị B', N'Nữ', '1998-08-10', '0900000002', N'HCM', 'b@gmail.com', 'admin2'),
('NV003', N'Lê Văn E', N'Nam', '1999-01-01', '0933333333', N'HCM', 'e@gmail.com', 'user1'),
('NV004', N'Nguyễn Thị F', N'Nữ', '2000-02-02', '0944444444', N'HCM', 'f@gmail.com', 'user2');

insert into KhachHang values 
('KH001', N'Lê Văn C', '0911111111', '2000-01-01'),
('KH002', N'Phạm Thị D', '0922222222', '2001-02-02'),
('KH003', N'Hoàng Văn G', '0930000000', '2002-03-03'),
('KH004', N'Nguyễn Văn H', '0940000000', '2003-04-04'),
('KH005', N'Lê Thị I', '0950000000', '2004-05-05');

insert into DonDatVe values 
('D100', getdate(), 300000, 'NV001', 'KH001'),
('D101', getdate(), 200000, 'NV002', 'KH002'),
('D102', GETDATE(), 150000, 'NV003', 'KH003'),
('D103', GETDATE(), 200000, 'NV004', 'KH004'),
('D104', GETDATE(), 250000, 'NV001', 'KH005'),
('D105', GETDATE(), 300000, 'NV002', 'KH003');

insert into Ve values 
('V001', 90000, 'LC001', 'A101', 'D100'), 
('V002', 100000, 'LC001', 'A102', 'D100'), 
('V003', 110000, 'LC001', 'A103', 'D100'), 
('V004', 120000, 'LC001', 'A104', 'D101'), 
('V005', 130000, 'LC001', 'A105', 'D101'),
('V006', 140000, 'LC002', 'A201', 'D102'),
('V007', 150000, 'LC003', 'A202', 'D102'),
('V008', 160000, 'LC004', 'A203', 'D103'),
('V009', 170000, 'LC005', 'A301', 'D104'),
('V010', 180000, 'LC006', 'A302', 'D105');

insert into KhuyenMai values 
('KM001', N'Giảm 10%', 'PERCENT', 10, '2026-01-01', '2026-12-31')

insert into HoaDon values 
('HD100', 300000, 10, N'Tiền mặt', N'Đã thanh toán', getdate(), 'D100', null),
('HD101', 200000, 10, N'Tiền mặt', N'Đã thanh toán', getdate(), 'D101', null)


--delete from HoaDon
--delete from KhuyenMai
--delete from Ve
--delete from DonDatVe
--delete from LichChieu
--delete from Phim
--delete from KhachHang
--delete from NhanVien
--delete from TaiKhoan
--delete from Ghe
--delete from PhongChieu