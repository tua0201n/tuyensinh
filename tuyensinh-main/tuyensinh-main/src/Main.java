import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TuyenSinh ts_2138 = new TuyenSinh();
        Scanner sc_2138 = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU TUYỂN SINH =====");
            System.out.println("1. Nhập thí sinh mới");
            System.out.println("2. Hiển thị tất cả thí sinh");
            System.out.println("3. Tìm kiếm theo SBD");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_2138 = sc_2138.nextInt();
            sc_2138.nextLine();

            switch (chon_2138) {
                case 1 -> ts_2138.nhapThiSinh(sc_2138);
                case 2 -> ts_2138.hienThiTatCa();
                case 3 -> {
                    System.out.print("Nhập SBD cần tìm: ");
                    String sbdTim_2138 = sc_2138.nextLine();
                    ts_2138.timTheoSBD(sbdTim_2138);
                }
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_2138.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}