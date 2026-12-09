import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Them moi
    public boolean them(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            return false; // trung ma
        }
        ds.add(s);
        return true;
    }

    // Xoa theo ma
    public boolean xoa(String ma) {
        Sach s = timTheoMa(ma);
        return s != null && ds.remove(s);
    }

    // Cap nhat don gia va so luong
    public boolean capNhat(String ma, double donGiaMoi, int soLuongMoi) {
        Sach s = timTheoMa(ma);
        if (s == null) return false;
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        return true;
    }

    public Sach timTheoMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return s;
        }
        return null;
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) System.out.println(s);
    }

    // Thong ke theo loai sach
    public void thongKe() {
        int slGK = 0, slTK = 0;
        double tienGK = 0, tienTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                slGK++;
                tienGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                slTK++;
                tienTK += s.tinhThanhTien();
            }
        }
        System.out.printf("Sach giao khoa: %d cuon, tong thanh tien %.0f%n", slGK, tienGK);
        System.out.printf("Sach tham khao: %d cuon, tong thanh tien %.0f%n", slTK, tienTK);
    }
    // 1. Them mot doi tuong Sach da tao san
    public boolean themSach(Sach s) {
        return them(s);
    }

    // 2. Tao va them SachThamKhao moi tu thong tin co ban + thue
    public boolean themSach(String ma, String tieuDe, double donGia, int soLuong, double thue) {
        return them(new SachThamKhao(ma, tieuDe, donGia, soLuong, thue));
    }

    // 3. Tao va them SachGiaoKhoa moi tu thong tin co ban + tinhTrangMoiCu
    public boolean themSach(String ma, String tieuDe, double donGia, int soLuong, boolean tinhTrangMoi) {
        return them(new SachGiaoKhoa(ma, tieuDe, donGia, soLuong, tinhTrangMoi));
    }

    // ===== Yeu cau 3: tong tien cua tat ca cac cuon sach =====
    public double tinhTongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien(); // da hinh: moi loai sach tinh theo cach rieng
        }
        return tong;
    }
}