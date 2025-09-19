public class KhoiB extends ThiSinh {
    private final String monThi_141 = "Toán, Hóa, Sinh";

    public KhoiB(String sbd_141, String hoTen_141, String diaChi_141, String uuTien_141) {
        super(sbd_141, hoTen_141, diaChi_141, uuTien_141);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Môn thi: " + monThi_141);
    }
}
