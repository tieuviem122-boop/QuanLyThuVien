
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }

    public static int nhapSoNguyen(String thongBao) {
        System.out.print(thongBao);
        return Integer.parseInt(sc.nextLine());
    }

    public static double nhapSoThuc(String thongBao) {
        System.out.print(thongBao);
        return Double.parseDouble(sc.nextLine().replace(",", "."));
    }

    public static void main(String[] args) {
        ArrayList<Sach> danhSach = new ArrayList<>();

        int n = nhapSoNguyen("Nhap so luong sach: ");

        for (int i = 0; i < n; i++) {
            System.out.println("\n1. Sach giao khoa");
            System.out.println("2. Sach tham khao");

            int chon = nhapSoNguyen("Chon loai sach: ");

            String maSach = nhapChuoi("Nhap ma sach: ");
            String ngayNhap = nhapChuoi("Nhap ngay nhap (dd/mm/yyyy): ");
            double donGia = nhapSoThuc("Nhap don gia: ");
            int soLuong = nhapSoNguyen("Nhap so luong: ");
            String nhaXuatBan = nhapChuoi("Nhap nha xuat ban: ");

            if (chon == 1) {
                String tinhTrang = nhapChuoi("Nhap tinh trang (moi/cu): ");

                SachGiaoKhoa sach = new SachGiaoKhoa(
                    maSach, ngayNhap, donGia, soLuong,
                    nhaXuatBan, tinhTrang
                );

                danhSach.add(sach);

            } else if (chon == 2) {
                double thue = nhapSoThuc("Nhap thue: ");

                SachThamKhao sach = new SachThamKhao(
                    maSach, ngayNhap, donGia, soLuong,
                    nhaXuatBan, thue
                );

                danhSach.add(sach);

            } else {
                System.out.println("Loai sach khong hop le!");
                i--;
            }
        }

        System.out.println("\n===== DANH SACH SACH =====");

        for (Sach sach : danhSach) {
            System.out.println("--------------------");
            sach.xuatThongTin();
        }

        double tongSachGiaoKhoa = 0;
        double tongSachThamKhao = 0;
        double tongDonGiaThamKhao = 0;
        int demSachThamKhao = 0;

        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                tongSachGiaoKhoa += sach.tinhThanhTien();
            }

            if (sach instanceof SachThamKhao) {
                tongSachThamKhao += sach.tinhThanhTien();

                SachThamKhao stk = (SachThamKhao) sach;
                tongDonGiaThamKhao += stk.getDonGia();
                demSachThamKhao++;
            }
        }

        System.out.println("\n===== TONG THANH TIEN =====");
        System.out.println("Sach giao khoa: " + tongSachGiaoKhoa);
        System.out.println("Sach tham khao: " + tongSachThamKhao);

        if (demSachThamKhao > 0) {
            double trungBinh = tongDonGiaThamKhao / demSachThamKhao;
            System.out.println("Trung binh don gia sach tham khao: " + trungBinh);
        } else {
            System.out.println("Khong co sach tham khao!");
        }

        System.out.println("\n===== SACH GIAO KHOA NHA XUAT BAN X =====");

        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa &&
                sach.nhaXuatBan.equalsIgnoreCase("X")) {
                sach.xuatThongTin();
            }
        }
    }
}
