public abstract class Sach implements IThanhTien {
    private String maSach;
    private String tieuDe;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tieuDe, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }
    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    @Override
    public String toString() {
        return String.format("Ma: %s | Tieu de: %s | Don gia: %.0f | SL: %d | Thanh tien: %.0f",
                maSach, tieuDe, donGia, soLuong, tinhThanhTien());
    }
}