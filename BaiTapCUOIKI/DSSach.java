import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    // Nap chong (overloading) phuong thuc themSach
    public void themSach(Sach sach) throws DuLieuKhongHopLeException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new DuLieuKhongHopLeException("Ma sach da ton tai: " + sach.getMaSach());
            }
        }
        danhSach.add(sach);
    }

    public void themSach(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                         double donGia, int soLuong, String nhaXuatBan, String tinhTrang)
            throws DuLieuKhongHopLeException {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tenSach, ngayNhap, namXuatBan,
                donGia, soLuong, nhaXuatBan, tinhTrang);
        themSach(sgk);
    }

    public void themSach(String maSach, String tenSach, String ngayNhap, int namXuatBan,
                         double donGia, int soLuong, String nhaXuatBan, double thue)
            throws DuLieuKhongHopLeException {
        SachThamKhao stk = new SachThamKhao(maSach, tenSach, ngayNhap, namXuatBan,
                donGia, soLuong, nhaXuatBan, thue);
        themSach(stk);
    }

    public Sach timKiemTheoMa(String maSach) throws KhongTimThaySachException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new KhongTimThaySachException("Khong tim thay sach co ma: " + maSach);
    }

    public void suaSach(String maSach, String tenMoi, int namXuatBanMoi, double donGiaMoi,
                        int soLuongMoi, String nxbMoi, String thuocTinhRieng)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach cu = timKiemTheoMa(maSach);
        Sach moi;
        if (cu instanceof SachGiaoKhoa) {
            moi = new SachGiaoKhoa(cu.getMaSach(), tenMoi, cu.getNgayNhap(), namXuatBanMoi,
                    donGiaMoi, soLuongMoi, nxbMoi, thuocTinhRieng);
        } else {
            moi = new SachThamKhao(cu.getMaSach(), tenMoi, cu.getNgayNhap(), namXuatBanMoi,
                    donGiaMoi, soLuongMoi, nxbMoi, Double.parseDouble(thuocTinhRieng.trim()));
        }
        danhSach.set(danhSach.indexOf(cu), moi);
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        Sach s = timKiemTheoMa(maSach);
        danhSach.remove(s);
    }

    public void hienThiTatCa() {
        if (danhSach.size() == 0) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }

    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong = tong + s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong = tong + s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong = tong + s.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia = tongDonGia + s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        } else {
            return tongDonGia / dem;
        }
    }

    public void xuatSGKTheoNXB(String nxb) {
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Khong co sach giao khoa nao thuoc NXB: " + nxb);
        }
    }
}