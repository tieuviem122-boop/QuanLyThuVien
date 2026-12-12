import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhập số lượng cuốn sách muốn thêm: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập cuốn sách thứ " + (i + 1) + " ---");
            System.out.print("Chọn loại (1: Sách giáo khoa, 2: Sách tham khảo): ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Mã sách: ");
            String maSach = sc.nextLine();

            System.out.print("Tiêu đề: ");
            String tieuDe = sc.nextLine();

            System.out.print("Đơn giá: ");
            double donGia = Double.parseDouble(sc.nextLine());

            System.out.print("Số lượng: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            if (loai == 1) {
                System.out.print("Sách mới? (true/false): ");
                boolean tinhTrangMoi = Boolean.parseBoolean(sc.nextLine());
                danhSachSach.add(new SachGiaoKhoa(maSach, tieuDe, donGia, soLuong, tinhTrangMoi));
            } else if (loai == 2) {
                System.out.print("Thuế: ");
                double thue = Double.parseDouble(sc.nextLine());
                danhSachSach.add(new SachThamKhao(maSach, tieuDe, donGia, soLuong, thue));
            } else {
                System.out.println("Loại không hợp lệ, bỏ qua cuốn sách này.");
            }
        }

        System.out.println("\n=== DANH SÁCH SÁCH TRONG THƯ VIỆN ===");
        double tongTien = 0;
        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
            tongTien += sach.tinhThanhTien();
        }

        System.out.println("-------------------------------------");
        System.out.println("Tổng tiền của tất cả các cuốn sách: " + tongTien);

        sc.close();
    }
}