import java.io.IOException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        QuanLyFile quanLyFile = new QuanLyFile();
        int chon = -1;

        try {
            quanLyFile.docFile(dsSach);
        } catch (IOException e) {
            System.out.println("Chua doc duoc file: " + e.getMessage());
        }

        do {
            System.out.println("\n========= QUAN LY THU VIEN =========");
            System.out.println("1. Them Sach Giao Khoa");
            System.out.println("2. Them Sach Tham Khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Sua sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke tong tien tung loai & tong tat ca");
            System.out.println("8. Tinh trung binh don gia Sach Tham Khao");
            System.out.println("9. Xuat Sach Giao Khoa theo NXB");
            System.out.println("10. Ghi danh sach ra SACH.TXT");
            System.out.println("11. Doc danh sach tu SACH.TXT");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());

                switch (chon) {
                    case 1:
                        System.out.print("Ma sach: ");
                        String maSGK = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String tenSGK = sc.nextLine();
                        System.out.print("Ngay nhap (dd/MM/yyyy): ");
                        String ngaySGK = sc.nextLine();
                        System.out.print("Nam xuat ban: ");
                        int namSGK = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia: ");
                        double giaSGK = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("So luong: ");
                        int slSGK = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nha xuat ban: ");
                        String nxbSGK = sc.nextLine();
                        System.out.print("Tinh trang (moi/cu): ");
                        String tt = sc.nextLine();

                        dsSach.themSach(maSGK, tenSGK, ngaySGK, namSGK, giaSGK, slSGK, nxbSGK, tt);
                        System.out.println("-> Them SGK thanh cong!");
                        break;

                    case 2:
                        System.out.print("Ma sach: ");
                        String maSTK = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String tenSTK = sc.nextLine();
                        System.out.print("Ngay nhap (dd/MM/yyyy): ");
                        String ngaySTK = sc.nextLine();
                        System.out.print("Nam xuat ban: ");
                        int namSTK = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia: ");
                        double giaSTK = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("So luong: ");
                        int slSTK = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nha xuat ban: ");
                        String nxbSTK = sc.nextLine();
                        System.out.print("Thue: ");
                        double thue = Double.parseDouble(sc.nextLine().trim());

                        dsSach.themSach(maSTK, tenSTK, ngaySTK, namSTK, giaSTK, slSTK, nxbSTK, thue);
                        System.out.println("-> Them STK thanh cong!");
                        break;

                    case 3:
                        dsSach.hienThiTatCa();
                        break;

                    case 4:
                        System.out.print("Nhap ma sach can tim: ");
                        String maTim = sc.nextLine();
                        System.out.println(dsSach.timKiemTheoMa(maTim));
                        break;

                    case 5:
                        System.out.print("Nhap ma sach can sua: ");
                        String maSua = sc.nextLine();
                        Sach sachCu = dsSach.timKiemTheoMa(maSua);

                        System.out.print("Ten moi: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Nam XB moi: ");
                        int namMoi = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia moi: ");
                        double giaMoi = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("So luong moi: ");
                        int slMoi = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("NXB moi: ");
                        String nxbMoi = sc.nextLine();

                        String riengMoi;
                        if (sachCu instanceof SachGiaoKhoa) {
                            System.out.print("Tinh trang moi (moi/cu): ");
                            riengMoi = sc.nextLine();
                        } else {
                            System.out.print("Thue moi: ");
                            riengMoi = sc.nextLine();
                        }

                        dsSach.suaSach(maSua, tenMoi, namMoi, giaMoi, slMoi, nxbMoi, riengMoi);
                        System.out.println("-> Cap nhat thanh cong!");
                        break;

                    case 6:
                        System.out.print("Nhap ma sach can xoa: ");
                        String maXoa = sc.nextLine();
                        dsSach.xoaSach(maXoa);
                        System.out.println("-> Da xoa sach!");
                        break;

                    case 7:
                        System.out.println("Tong thanh tien SGK: " + dsSach.tinhTongTienSGK());
                        System.out.println("Tong thanh tien STK: " + dsSach.tinhTongTienSTK());
                        System.out.println("Tong thanh tien tat ca: " + dsSach.tinhTongTienTatCa());
                        break;

                    case 8:
                        System.out.println("Trung binh don gia STK: " + dsSach.tinhTrungBinhDonGiaSTK());
                        break;

                    case 9:
                        System.out.print("Nhap ten NXB: ");
                        String nxbTim = sc.nextLine();
                        dsSach.xuatSGKTheoNXB(nxbTim);
                        break;

                    case 10:
                        quanLyFile.ghiFile(dsSach.getDanhSach());
                        System.out.println("-> Da ghi ra " + QuanLyFile.FILE_NAME);
                        break;

                    case 11:
                        quanLyFile.docFile(dsSach);
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi nhap so: " + e.getMessage());
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("Loi du lieu: " + e.getMessage());
            } catch (KhongTimThaySachException e) {
                System.out.println("Loi tim kiem: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}