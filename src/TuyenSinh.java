import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> danhSach_141 = new ArrayList<>();

    // Nhập thông tin thí sinh
    public void nhapThiSinh(Scanner sc_141) {
        System.out.println("Chọn khối: 1-Khối A, 2-Khối B, 3-Khối C");
        int loai_141 = sc_141.nextInt();
        sc_141.nextLine();

        System.out.print("Số báo danh: ");
        String sbd_141 = sc_141.nextLine();
        System.out.print("Họ tên: ");
        String hoTen_141 = sc_141.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi_141 = sc_141.nextLine();
        System.out.print("Diện ưu tiên: ");
        String uuTien_141 = sc_141.nextLine();

        switch (loai_141) {
            case 1 -> danhSach_141.add(new KhoiA(sbd_141, hoTen_141, diaChi_141, uuTien_141));
            case 2 -> danhSach_141.add(new KhoiB(sbd_141, hoTen_141, diaChi_141, uuTien_141));
            case 3 -> danhSach_141.add(new KhoiC(sbd_141, hoTen_141, diaChi_141, uuTien_141));
            default -> System.out.println("❗ Khối không hợp lệ!");
        }
    }

    // Hiển thị tất cả thí sinh
    public void hienThiTatCa() {
        for (ThiSinh ts_141 : danhSach_141) {
            ts_141.hienThiThongTin();
            System.out.println("-----------------");
        }
    }

    // Tìm kiếm theo SBD
    public void timTheoSBD(String sbd_141) {
        boolean found_141 = false;
        for (ThiSinh ts_141 : danhSach_141) {
            if (ts_141.getSoBaoDanh().equalsIgnoreCase(sbd_141)) {
                ts_141.hienThiThongTin();
                found_141 = true;
            }
        }
        if (!found_141) System.out.println("❗ Không tìm thấy thí sinh có SBD: " + sbd_141);
    }
}
