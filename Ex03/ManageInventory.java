package Session13.Ex06.Ex03;

import java.util.ArrayList;
import java.util.Scanner;

class ManageInventory {
    private ArrayList<Inventory> items = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void add() {
        System.out.print("Nhập mã hàng hóa: ");
        String code = sc.nextLine();
        System.out.print("Nhập tên hàng hóa: ");
        String name = sc.nextLine();
        System.out.print("Nhập đơn vị tính: ");
        String unit = sc.nextLine();
        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập đơn giá: ");
        double price = Double.parseDouble(sc.nextLine());

        items.add(new Inventory(code, name, unit, quantity, price));
        System.out.println("Thêm hàng hóa thành công.\n");
    }

    public void edit(String code) {
        for (Inventory item : items) {
            if (item.getCode().equals(code)) {
                System.out.print("Nhập tên hàng hóa mới: ");
                item.setName(sc.nextLine());
                System.out.print("Nhập đơn vị tính mới: ");
                item.setUnit(sc.nextLine());
                System.out.print("Nhập số lượng mới: ");
                item.setQuantity(Integer.parseInt(sc.nextLine()));
                System.out.print("Nhập đơn giá mới: ");
                item.setPrice(Double.parseDouble(sc.nextLine()));
                System.out.println("Sửa hàng hóa thành công.\n");
                return;
            }
        }
        System.out.println("Không tìm thấy hàng hóa với mã này.\n");
    }

    public void delete(String code) {
        boolean removed = items.removeIf(item -> item.getCode().equals(code));
        if (removed) {
            System.out.println("Xóa hàng hóa thành công.\n");
        } else {
            System.out.println("Không tìm thấy hàng hóa với mã này.\n");
        }
    }

    public void display() {
        if (items.isEmpty()) {
            System.out.println("Danh sách hàng hóa trống.\n");
        } else {
            System.out.println("Danh sách hàng hóa:");
            for (Inventory item : items) {
                System.out.println(item);
            }
            System.out.println();
        }
    }
}

