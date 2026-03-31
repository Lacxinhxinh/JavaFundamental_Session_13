package Session13.Ex06.Ex03;

class Inventory {
    private String code;
    private String name;
    private String unit;
    private int quantity;
    private double price;

    public Inventory(String code, String name, String unit, int quantity, double price) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.quantity = quantity;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Mã hàng hóa: " + code + ", Tên hàng hóa: " + name +
                ", Đơn vị tính: " + unit + ", Số lượng: " + quantity +
                ", Đơn giá: " + price;
    }
}

