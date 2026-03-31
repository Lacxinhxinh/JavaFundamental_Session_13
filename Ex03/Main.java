package Session13.Ex06.Ex03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ManageInventory manager = new ManageInventory();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("*************** MENU QUẢN LÝ HÀNG HÓA ***************");
            System.out.println("1. Thêm hàng hóa");
            System.out.println("2. Sửa hàng hóa");
            System.out.println("3. Xóa hàng hóa");
            System.out.println("4. Hiển thị danh sách hàng hóa");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> manager.add();
                case 2 -> {
                    System.out.print("Nhập mã hàng hóa cần sửa: ");
                    String code = sc.nextLine();
                    manager.edit(code);
                }
                case 3 -> {
                    System.out.print("Nhập mã hàng hóa cần xóa: ");
                    String code = sc.nextLine();
                    manager.delete(code);
                }
                case 4 -> manager.display();
                case 5 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 5);
    }
}
