import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n========= QUAN LY THU VIEN =========");
            System.out.println("1. Nhap Sach Giao Khoa");
            System.out.println("2. Nhap Sach Tham Khao");
            System.out.println("3. Hien thi cac sach");
            System.out.println("4. Tinh tong thanh tien cho tung loai");
            System.out.println("5. Tinh trung binh cong don gia cua cac sach tham khao");
            System.out.println("6. Xuat ra cac sach giao khoa cua nha xuat ban");
            System.out.println("7. Tinh tong tien cua tat ca cac cuon sach trong thu vien");
            System.out.println("0. Thoat");
            System.out.print("Moi ban chon chuc nang (0 - 7): ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.println("--- NHAP SACH GIAO KHOA ---");
                    System.out.print("Nhap ma sach (VD: SGK01): ");
                    String maSGK = sc.nextLine();
                    System.out.print("Nhap ten sach (VD: Toan 12): ");
                    String tenSGK = sc.nextLine();
                    System.out.print("Nhap ngay nhap (dd/MM/yyyy, VD: 11/12/2026): ");
                    String ngaySGK = sc.nextLine();
                    System.out.print("Nhap don gia (VND, VD: 20000): ");
                    double giaSGK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhap so luong (VD: 5): ");
                    int slSGK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap nha xuat ban (VD: NXB Giao Duc): ");
                    String nxbSGK = sc.nextLine();
                    System.out.print("Nhap tinh trang (moi / cu): ");
                    String tinhTrang = sc.nextLine();

                    danhSachSach.add(new SachGiaoKhoa(maSGK, tenSGK, ngaySGK, giaSGK, slSGK, nxbSGK, tinhTrang));
                    System.out.println("-> Da them Sach Giao Khoa thanh cong!");
                    break;

                case 2:
                    System.out.println("--- NHAP SACH THAM KHAO ---");
                    System.out.print("Nhap ma sach (VD: STK01): ");
                    String maSTK = sc.nextLine();
                    System.out.print("Nhap ten sach (VD: Lap trinh Java): ");
                    String tenSTK = sc.nextLine();
                    System.out.print("Nhap ngay nhap (dd/MM/yyyy, VD: 11/12/2026): ");
                    String ngaySTK = sc.nextLine();
                    System.out.print("Nhap don gia (VND, VD: 50000): ");
                    double giaSTK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhap so luong (VD: 2): ");
                    int slSTK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap nha xuat ban (VD: NXB Tre): ");
                    String nxbSTK = sc.nextLine();
                    System.out.print("Nhap tien thue (VND, VD: 10000): ");
                    double thue = Double.parseDouble(sc.nextLine());

                    danhSachSach.add(new SachThamKhao(maSTK, tenSTK, ngaySTK, giaSTK, slSTK, nxbSTK, thue));
                    System.out.println("-> Da them Sach Tham Khao thanh cong!");
                    break;

                case 3:
                    System.out.println("--- DANH SACH CAC SACH ---");
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach dang trong!");
                    } else {
                        for (Sach s : danhSachSach) {
                            System.out.print("Ma: " + s.getMaSach() + " | Ten: " + s.getTenSach()
                                    + " | Ngay nhap: " + s.getNgayNhap() + " | Don gia: " + s.getDonGia()
                                    + " | SL: " + s.getSoLuong() + " | NXB: " + s.getNhaXuatBan());
                            if (s instanceof SachGiaoKhoa) {
                                SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                                System.out.println(" | Tinh trang: " + sgk.getTinhTrang() + " | Thanh tien: " + sgk.tinhThanhTien());
                            } else if (s instanceof SachThamKhao) {
                                SachThamKhao stk = (SachThamKhao) s;
                                System.out.println(" | Thue: " + stk.getThue() + " | Thanh tien: " + stk.tinhThanhTien());
                            }
                        }
                    }
                    break;

                case 4:
                    double tongTienSGK = 0;
                    double tongTienSTK = 0;
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachGiaoKhoa) {
                            tongTienSGK += s.tinhThanhTien();
                        } else if (s instanceof SachThamKhao) {
                            tongTienSTK += s.tinhThanhTien();
                        }
                    }
                    System.out.println("Tong thanh tien Sach Giao Khoa: " + tongTienSGK);
                    System.out.println("Tong thanh tien Sach Tham Khao: " + tongTienSTK);
                    break;

                case 5:
                    double tongDonGiaSTK = 0;
                    int demSTK = 0;
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachThamKhao) {
                            tongDonGiaSTK += s.getDonGia();
                            demSTK++;
                        }
                    }
                    if (demSTK > 0) {
                        System.out.println("Trung binh cong don gia Sach Tham Khao: " + (tongDonGiaSTK / demSTK));
                    } else {
                        System.out.println("Chua co Sach Tham Khao nao trong danh sach!");
                    }
                    break;

                case 6:
                    System.out.print("Nhap ten Nha Xuat Ban can tim (VD: NXB Giao Duc): ");
                    String nxbCanTim = sc.nextLine();
                    boolean timThay = false;
                    System.out.println("--- SACH GIAO KHOA CUA NXB: " + nxbCanTim + " ---");
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                            SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                            System.out.println("Ma: " + sgk.getMaSach() + " | Ten: " + sgk.getTenSach()
                                    + " | Don gia: " + sgk.getDonGia() + " | SL: " + sgk.getSoLuong()
                                    + " | Tinh trang: " + sgk.getTinhTrang() + " | Thanh tien: " + sgk.tinhThanhTien());
                            timThay = true;
                        }
                    }
                    if (!timThay) {
                        System.out.println("Khong tim thay Sach Giao Khoa nao cua NXB nay!");
                    }
                    break;

                case 7:
                    double tongTienTatCa = 0;
                    for (Sach s : danhSachSach) {
                        tongTienTatCa += s.tinhThanhTien();
                    }
                    System.out.println("Tong tien cua tat ca cac cuon sach trong thu vien: " + tongTienTatCa);
                    break;

                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai!");
            }
        } while (chon != 0);

        sc.close();
    }
}
