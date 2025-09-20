public class ThiSinh {
    private String soBaoDanh_2138;
    private String hoTen_2138;
    private String diaChi_2138;
    private String uuTien_2138;

    public ThiSinh(String soBaoDanh_2138, String hoTen_2138, String diaChi_2138, String uuTien_2138) {
        this.soBaoDanh_2138 = soBaoDanh_2138;
        this.hoTen_2138 = hoTen_2138;
        this.diaChi_2138 = diaChi_2138;
        this.uuTien_2138 = uuTien_2138;
    }

    public String getSoBaoDanh() { return soBaoDanh_2138; }
    public void setSoBaoDanh(String soBaoDanh_2138) { this.soBaoDanh_2138 = soBaoDanh_2138; }

    public void hienThiThongTin() {
        System.out.printf("SBD: %s, Họ tên: %s, Địa chỉ: %s, Ưu tiên: %s%n",
                soBaoDanh_2138, hoTen_2138, diaChi_2138, uuTien_2138);
    }
}