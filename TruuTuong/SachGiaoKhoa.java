public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoi; // true: moi, false: cu

    public SachGiaoKhoa(String maSach, String tieuDe, double donGia, int soLuong, boolean tinhTrangMoi) {
        super(maSach, tieuDe, donGia, soLuong);
        this.tinhTrangMoi = tinhTrangMoi;
    }

    // Sach moi: don gia * so luong; sach cu: giam 50%
    @Override
    public double tinhThanhTien() {
        double tien = getDonGia() * getSoLuong();
        return tinhTrangMoi ? tien : tien * 0.5;
    }

    @Override
    public String toString() {
        return "[Giao khoa - " + (tinhTrangMoi ? "moi" : "cu") + "] " + super.toString();
    }
}