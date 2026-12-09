import java.util.Scanner;

/*
 * Yeu cau 1 - Tinh da hinh nam o:
 * - tinhThanhTien(): IThanhTien khai bao, SachGiaoKhoa/SachThamKhao ghi de (override)
 * - toString(): cac lop con ghi de
 * - ArrayList<Sach> chua ca 2 loai, goi phuong thuc tu chon ban cua lop con (da hinh luc chay)
 * - themSach(): nap chong (overload) voi nhieu danh sach tham so
 */
public class Test {
    static Scanner sc = new Scanner(System.in);

    static int docInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    static double docDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }
    }

    public static void main(String[] args) {
        DSSach dsSach = new DSSach();

        // Them san 1 doi tuong Sach da tao truoc (themSach phien ban 1)
        Sach sanCo = new SachGiaoKhoa("GK00", "Toan 10", 45000, 4, true);
        dsSach.themSach(sanCo);

        int chon;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Them sach tham khao");
            System.out.println("2. Them sach giao khoa");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tinh tong tien");
            System.out.println("0. Thoat");
            chon = docInt("Chon: ");

            switch (chon) {
                case 1:
                case 2:
                    System.out.print("Ma sach: ");
                    String ma = sc.nextLine().trim();
                    System.out.print("Tieu de: ");
                    String tieuDe = sc.nextLine().trim();
                    double donGia;
                    do { donGia = docDouble("Don gia (> 0): "); } while (donGia <= 0);
                    int soLuong;
                    do { soLuong = docInt("So luong (>= 0): "); } while (soLuong < 0);

                    boolean ok;
                    if (chon == 1) {
                        double thue = docDouble("Thue (%): ");
                        ok = dsSach.themSach(ma, tieuDe, donGia, soLuong, thue);
                    } else {
                        System.out.print("Sach moi? (1 = moi, 0 = cu): ");
                        boolean moi = sc.nextLine().trim().equals("1");
                        ok = dsSach.themSach(ma, tieuDe, donGia, soLuong, moi);
                    }
                    System.out.println(ok ? "Da them sach." : "Ma sach da ton tai!");
                    break;
                case 3:
                    dsSach.hienThi();
                    break;
                case 4:
                    System.out.printf("Tong tien tat ca sach: %.0f%n", dsSach.tinhTongTien());
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }
}