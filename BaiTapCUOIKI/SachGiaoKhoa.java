public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        String tt = tinhTrang.trim().toLowerCase();
        if (tt.equals("moi") || tt.equals("cu")) {
            this.tinhTrang = tt;
        } else {
            throw new DuLieuKhongHopLeException("Tinh trang phai la 'moi' hoac 'cu'.");
        }
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5;
        }
    }

    @Override
    public String toFileString() {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNgayNhap()
                + "|" + getNamXuatBan() + "|" + getDonGia() + "|" + getSoLuong()
                + "|" + getNhaXuatBan() + "|" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + " | Tinh trang: " + tinhTrang
                + " | Thanh tien: " + tinhThanhTien();
    }
}