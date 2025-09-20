public class KhoiB extends ThiSinh {
    private final String monThi_2138 = "Toán, Hóa, Sinh";

    public KhoiB(String sbd_2138, String hoTen_2138, String diaChi_2138, String uuTien_2138) {
        super(sbd_2138, hoTen_2138, diaChi_2138, uuTien_2138);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Môn thi: " + monThi_2138);
    }
}