public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String ngayNhap;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan)
            throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        if (maSach == null || maSach.trim().equals("") || maSach.contains("|")) {
            throw new DuLieuKhongHopLeException("Ma sach khong duoc de trong hoac chua ky tu |");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        if (tenSach == null || tenSach.trim().equals("") || tenSach.contains("|")) {
            throw new DuLieuKhongHopLeException("Ten sach khong duoc de trong hoac chua ky tu |");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) throws DuLieuKhongHopLeException {
        if (ngayNhap == null) {
            this.ngayNhap = "";
        } else if (ngayNhap.contains("|")) {
            throw new DuLieuKhongHopLeException("Ngay nhap khong duoc chua ky tu |");
        } else {
            this.ngayNhap = ngayNhap.trim();
        }
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = java.time.Year.now().getValue();
        if (namXuatBan < 1500 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException("Nam xuat ban phai tu 1500 den " + namHienTai + ".");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (donGia < 0) {
            throw new DuLieuKhongHopLeException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong < 0) {
            throw new DuLieuKhongHopLeException("So luong khong duoc am.");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        if (nhaXuatBan == null || nhaXuatBan.trim().equals("") || nhaXuatBan.contains("|")) {
            throw new DuLieuKhongHopLeException("Nha xuat ban khong duoc de trong hoac chua ky tu |");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public abstract String toFileString();

    @Override
    public String toString() {
        return "Ma: " + maSach
                + " | Ten: " + tenSach
                + " | Ngay nhap: " + ngayNhap
                + " | Nam XB: " + namXuatBan
                + " | Don gia: " + donGia
                + " | SL: " + soLuong
                + " | NXB: " + nhaXuatBan;
    }
}