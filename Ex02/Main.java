package Session13.Ex06.Ex02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Nhập ID sinh viên: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập tên sinh viên: ");
                    String name = sc.nextLine();
                    manager.add(new Student(id, name));
                }
                case 2 -> {
                    System.out.print("Nhập ID sinh viên cần sửa: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập tên mới sinh viên: ");
                    String name = sc.nextLine();
                    manager.update(id, new Student(id, name));
                }
                case 3 -> {
                    System.out.print("Nhập ID sinh viên cần xóa: ");
                    int id = Integer.parseInt(sc.nextLine());
                    manager.delete(id);
                }
                case 4 -> manager.display();
                case 5 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 5);
    }
}
