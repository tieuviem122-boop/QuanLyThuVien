public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieuDe, double donGia, int soLuong, double thue) {
        super(maSach, tieuDe, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("[STK] Mã: " + maSach
                + " | Tiêu đề: " + tieuDe
                + " | Thuế: " + thue
                + " | Đơn giá: " + donGia
                + " | SL: " + soLuong
                + " | Thành tiền: " + tinhThanhTien());
    }
}