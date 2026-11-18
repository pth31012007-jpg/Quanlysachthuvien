import java.util.ArrayList;
import java.util.Scanner;

// ================= LỚP CHA: SÁCH THƯ VIỆN =================
class SachThuVien {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public SachThuVien() {}

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.printf("Ma: %s | Ngay: %s | Don gia: %.0f | SL: %d | NXB: %s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }

    public double tinhThanhTien() {
        return 0;
    }

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
}

// ================= LỚP CON: SÁCH GIÁO KHOA =================
class SachGiaoKhoa extends SachThuVien {
    private String tinhTrang; // "moi" hoac "cu"

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang (moi / cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public void xuat() {
        System.out.print("[SGK] ");
        super.xuat();
        System.out.printf(" | Tinh trang: %s | Thanh tien: %.0f\n", tinhTrang, tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }
}

// ================= LỚP CON: SÁCH THAM KHẢO =================
class SachThamKhao extends SachThuVien {
    private double thue;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tien thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void xuat() {
        System.out.print("[STK] ");
        super.xuat();
        System.out.printf(" | Thue: %.0f | Thanh tien: %.0f\n", thue, tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}

// ================= LỚP CHÍNH CHẠY CHƯƠNG TRÌNH =================
public class QuanLySach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SachThuVien> danhSach = new ArrayList<>();

        System.out.print("Nhap so luong dau sach: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n < 0) {
            System.out.println("So luong dau sach khong hop le.");
            sc.close();
            return;
        }

        // 1. Nhập danh sách các loại sách
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap sach thu " + (i + 1) + " ---");
            int loai;
            do {
                System.out.print("Chon loai (1 - Sach Giao Khoa, 2 - Sach Tham Khao): ");
                loai = Integer.parseInt(sc.nextLine());
                if (loai != 1 && loai != 2) {
                    System.out.println("Lua chon khong hop le!");
                }
            } while (loai != 1 && loai != 2);

            SachThuVien s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhap(sc);
            danhSach.add(s);
        }

        // 2. Xuất danh sách các loại sách
        System.out.println("\n================ DANH SACH SACH ================");
        for (SachThuVien s : danhSach) {
            s.xuat();
        }

        // 3. Tính tổng thành tiền từng loại & 4. Trung bình cộng đơn giá STK
        double tongTienSGK = 0, tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (SachThuVien s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.println("\n================ THONG KE ================");
        System.out.printf("Tong thanh tien Sach Giao Khoa: %.0f\n", tongTienSGK);
        System.out.printf("Tong thanh tien Sach Tham Khao: %.0f\n", tongTienSTK);

        if (demSTK > 0) {
            System.out.printf("Trung binh cong don gia Sach Tham Khao: %.0f\n", (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Khong co Sach Tham Khao trong danh sach.");
        }

        // 5. Xuất ra các sách giáo khoa của nhà xuất bản X
        System.out.print("\nNhap ten NXB X can tim (cho SGK): ");
        String nxbX = sc.nextLine();

        System.out.println("Cac Sach Giao Khoa cua NXB \"" + nxbX + "\":");
        boolean timThay = false;
        for (SachThuVien s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                s.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa nao cua NXB nay.");
        }

        sc.close();
    }
}