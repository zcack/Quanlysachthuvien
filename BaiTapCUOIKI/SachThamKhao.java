public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, ngayNhap, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNgayNhap()
                + "|" + getNamXuatBan() + "|" + getDonGia() + "|" + getSoLuong()
                + "|" + getNhaXuatBan() + "|" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + " | Thue: " + thue
                + " | Thanh tien: " + tinhThanhTien();
    }
}