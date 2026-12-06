public class Test {
    public static void main(String[] args) {
        DSSach dsSach = new DSSach();
        dsSach.them(new SachGiaoKhoa("GK01", "Toan 12", 50000, 10, true));
        dsSach.them(new SachGiaoKhoa("GK02", "Ly 12", 40000, 5, false));
        dsSach.them(new SachThamKhao("TK01", "Lap trinh Java", 120000, 3, 10));
        dsSach.them(new SachThamKhao("TK02", "Cau truc du lieu", 90000, 2, 5));

        System.out.println("=== DANH SACH ===");
        dsSach.hienThi();

        System.out.println("Thanh tien GK01: " + dsSach.timTheoMa("GK01").tinhThanhTien());

        System.out.println("\n=== CAP NHAT GK02 (don gia 45000, SL 8) ===");
        dsSach.capNhat("GK02", 45000, 8);
        dsSach.hienThi();

        System.out.println("\n=== XOA TK02 ===");
        dsSach.xoa("TK02");
        dsSach.hienThi();

        System.out.println("\n=== THONG KE THEO LOAI ===");
        dsSach.thongKe();
    }
}