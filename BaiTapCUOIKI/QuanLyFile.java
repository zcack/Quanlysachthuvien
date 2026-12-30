import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class QuanLyFile {
    public static final String FILE_NAME = "SACH.TXT";

    public void ghiFile(ArrayList<Sach> danhSach) throws IOException {
        FileWriter fw = new FileWriter(FILE_NAME);
        BufferedWriter bw = new BufferedWriter(fw);

        for (Sach s : danhSach) {
            bw.write(s.toFileString());
            bw.newLine();
        }

        bw.close();
        fw.close();
    }

    public void docFile(DSSach dsSach) throws IOException {
        dsSach.getDanhSach().clear();

        FileReader fr = new FileReader(FILE_NAME);
        BufferedReader br = new BufferedReader(fr);

        String line;
        int soDong = 0;
        int soDongLoi = 0;

        while ((line = br.readLine()) != null) {
            soDong++;
            line = line.trim();
            if (line.equals("")) {
                continue;
            }
            try {
                Sach s = parseSach(line);
                dsSach.themSach(s);
            } catch (Exception e) {
                soDongLoi++;
                System.out.println("Dong " + soDong + " loi, bo qua: " + e.getMessage());
            }
        }

        br.close();
        fr.close();

        System.out.println("Doc file xong. So dong loi bi bo qua: " + soDongLoi);
    }

    private Sach parseSach(String line) throws DuLieuKhongHopLeException {
        String[] parts = line.split("\\|");
        if (parts.length != 9) {
            throw new DuLieuKhongHopLeException("Dong khong du 9 cot du lieu.");
        }

        String loai = parts[0].trim();
        String ma = parts[1].trim();
        String ten = parts[2].trim();
        String ngayNhap = parts[3].trim();
        int namXB = Integer.parseInt(parts[4].trim());
        double donGia = Double.parseDouble(parts[5].trim());
        int soLuong = Integer.parseInt(parts[6].trim());
        String nxb = parts[7].trim();

        if (loai.equalsIgnoreCase("SGK")) {
            String tinhTrang = parts[8].trim();
            return new SachGiaoKhoa(ma, ten, ngayNhap, namXB, donGia, soLuong, nxb, tinhTrang);
        } else if (loai.equalsIgnoreCase("STK")) {
            double thue = Double.parseDouble(parts[8].trim());
            return new SachThamKhao(ma, ten, ngayNhap, namXB, donGia, soLuong, nxb, thue);
        } else {
            throw new DuLieuKhongHopLeException("Loai sach khong hop le: " + loai);
        }
    }
}