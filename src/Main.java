import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TuyenSinh ts_141 = new TuyenSinh();
        Scanner sc_141 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU TUYỂN SINH =====");
            System.out.println("1. Nhập thí sinh mới");
            System.out.println("2. Hiển thị tất cả thí sinh");
            System.out.println("3. Tìm kiếm theo SBD");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_141 = sc_141.nextInt();
            sc_141.nextLine();

            switch (chon_141) {
                case 1 -> ts_141.nhapThiSinh(sc_141);
                case 2 -> ts_141.hienThiTatCa();
                case 3 -> {
                    System.out.print("Nhập SBD cần tìm: ");
                    String sbdTim_141 = sc_141.nextLine();
                    ts_141.timTheoSBD(sbdTim_141);
                }
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_141.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
