package Session13.Ex06.Ex01;

import java.util.ArrayList;
import java.util.Scanner;

public class UserManager {
    private static ArrayList<Person> users = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("*************** MENU QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.print("Vui lòng chọn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addUser();
                case 2 -> deleteUser();
                case 3 -> displayUsers();
                case 4 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 4);
    }

    private static void addUser() {
        System.out.print("Nhập tên người dùng: ");
        String name = scanner.nextLine();
        System.out.print("Nhập email người dùng: ");
        String email = scanner.nextLine();
        System.out.print("Nhập số điện thoại người dùng: ");
        String phone = scanner.nextLine();

        users.add(new Person(name, email, phone));
        System.out.println("Người dùng đã được thêm thành công.\n");
    }

    private static void deleteUser() {
        System.out.print("Nhập email người dùng để xóa: ");
        String email = scanner.nextLine();

        boolean removed = users.removeIf(user -> user.getEmail().equals(email));
        if (removed) {
            System.out.println("Người dùng đã được xóa thành công.\n");
        } else {
            System.out.println("Không tìm thấy người dùng với email này.\n");
        }
    }

    private static void displayUsers() {
        System.out.println("Danh sách người dùng:");
        if (users.isEmpty()) {
            System.out.println("Không có người dùng nào.\n");
        } else {
            users.forEach(System.out::println);
            System.out.println();
        }
    }
}
