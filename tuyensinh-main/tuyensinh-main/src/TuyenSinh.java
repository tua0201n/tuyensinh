import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
    private ArrayList<ThiSinh> danhSach_2138 = new ArrayList<>();

    // Nhập thông tin thí sinh
    public void nhapThiSinh(Scanner sc_2138) {
        System.out.println("Chọn khối: 1-Khối A, 2-Khối B, 3-Khối C");
        int loai_2138 = sc_2138.nextInt();
        sc_2138.nextLine();

        System.out.print("Số báo danh: ");
        String sbd_2138 = sc_2138.nextLine();
        System.out.print("Họ tên: ");
        String hoTen_2138 = sc_2138.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi_2138 = sc_2138.nextLine();
        System.out.print("Diện ưu tiên: ");
        String uuTien_2138 = sc_2138.nextLine();

        switch (loai_2138) {
            case 1 -> danhSach_2138.add(new KhoiA(sbd_2138, hoTen_2138, diaChi_2138, uuTien_2138));
            case 2 -> danhSach_2138.add(new KhoiB(sbd_2138, hoTen_2138, diaChi_2138, uuTien_2138));
            case 3 -> danhSach_2138.add(new KhoiC(sbd_2138, hoTen_2138, diaChi_2138, uuTien_2138));
            default -> System.out.println("❗ Khối không hợp lệ!");
        }
    }

    // Hiển thị tất cả thí sinh
    public void hienThiTatCa() {
        for (ThiSinh ts_2138 : danhSach_2138) {
            ts_2138.hienThiThongTin();
            System.out.println("-----------------");
        }
    }

    // Tìm kiếm theo SBD
    public void timTheoSBD(String sbd_2138) {
        boolean found_2138 = false;
        for (ThiSinh ts_2138 : danhSach_2138) {
            if (ts_2138.getSoBaoDanh().equalsIgnoreCase(sbd_2138)) {
                ts_2138.hienThiThongTin();
                found_2138 = true;
            }
        }
        if (!found_2138) System.out.println("❗ Không tìm thấy thí sinh có SBD: " + sbd_2138);
    }
}