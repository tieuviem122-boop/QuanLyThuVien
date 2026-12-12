public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoi;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tieuDe, double donGia, int soLuong, boolean tinhTrangMoi) {
        super(maSach, tieuDe, donGia, soLuong);
        this.tinhTrangMoi = tinhTrangMoi;
    }

    public boolean isTinhTrangMoi() {
        return tinhTrangMoi;
    }

    public void setTinhTrangMoi(boolean tinhTrangMoi) {
        this.tinhTrangMoi = tinhTrangMoi;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrangMoi) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        String trangThai = tinhTrangMoi ? "Mới" : "Cũ";
        System.out.println("[SGK] Mã: " + maSach
                + " | Tiêu đề: " + tieuDe
                + " | Tình trạng: " + trangThai
                + " | Đơn giá: " + donGia
                + " | SL: " + soLuong
                + " | Thành tiền: " + tinhThanhTien());
    }
}