import java.util.Scanner;

public class miniprj {

    static String[] mssvList = new String[100];
    static int count = 0;
    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    hienThi();
                    break;
                case 2:
                    themMoi(sc);
                    break;
                case 3:
                    capNhat(sc);
                    break;
                case 4:
                    xoa(sc);
                    break;
                case 5:
                    timKiem(sc);
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    static void hienThi() {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    static void themMoi(Scanner sc) {
        if (count == 100) {
            System.out.println("Mảng đã đầy!");
            return;
        }

        String mssv;
        while (true) {
            System.out.print("Nhập MSSV: ");
            mssv = sc.nextLine();
            if (mssv.matches(MSSV_REGEX)) break;
            System.out.println("Sai định dạng!");
        }

        mssvList[count++] = mssv;
        System.out.println("Thêm thành công!");
    }

    static void capNhat(Scanner sc) {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.print("Nhập index: ");
        int index = Integer.parseInt(sc.nextLine());

        if (index < 0 || index >= count) {
            System.out.println("Index không hợp lệ!");
            return;
        }

        String mssv;
        while (true) {
            System.out.print("Nhập MSSV mới: ");
            mssv = sc.nextLine();
            if (mssv.matches(MSSV_REGEX)) break;
            System.out.println("Sai định dạng!");
        }

        mssvList[index] = mssv;
        System.out.println("Cập nhật thành công!");
    }

    static void xoa(Scanner sc) {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String mssv = sc.nextLine();

        int pos = -1;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].equalsIgnoreCase(mssv)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Không tìm thấy!");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }

        mssvList[--count] = null;
        System.out.println("Xóa thành công!");
    }

    static void timKiem(Scanner sc) {
        if (count == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.print("Nhập chuỗi tìm kiếm: ");
        String key = sc.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (mssvList[i].toLowerCase().contains(key)) {
                System.out.println((i + 1) + ". " + mssvList[i]);
                found = true;
            }
        }

        if (!found) System.out.println("Không có kết quả!");
    }
}