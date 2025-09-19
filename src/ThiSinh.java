public class ThiSinh {
    private String soBaoDanh_141;
    private String hoTen_141;
    private String diaChi_141;
    private String uuTien_141;

    public ThiSinh(String soBaoDanh_141, String hoTen_141, String diaChi_141, String uuTien_141) {
        this.soBaoDanh_141 = soBaoDanh_141;
        this.hoTen_141 = hoTen_141;
        this.diaChi_141 = diaChi_141;
        this.uuTien_141 = uuTien_141;
    }

    public String getSoBaoDanh() { return soBaoDanh_141; }
    public void setSoBaoDanh(String soBaoDanh_141) { this.soBaoDanh_141 = soBaoDanh_141; }

    public void hienThiThongTin() {
        System.out.printf("SBD: %s, Họ tên: %s, Địa chỉ: %s, Ưu tiên: %s%n",
                soBaoDanh_141, hoTen_141, diaChi_141, uuTien_141);
    }
}
