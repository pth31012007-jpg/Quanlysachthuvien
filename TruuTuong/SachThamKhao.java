public class SachThamKhao extends Sach {
    private double thue; // phan tram thue, vi du 10 = 10%

    public SachThamKhao(String maSach, String tieuDe, double donGia, int soLuong, double thue) {
        super(maSach, tieuDe, donGia, soLuong);
        this.thue = thue;
    }

    // Thanh tien = don gia * so luong + thue
    @Override
    public double tinhThanhTien() {
        double tien = getDonGia() * getSoLuong();
        return tien + tien * thue / 100;
    }

    @Override
    public String toString() {
        return "[Tham khao - thue " + thue + "%] " + super.toString();
    }
}