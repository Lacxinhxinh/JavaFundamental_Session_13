package Session13.Ex06.Ex01;

class Person {
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Tên: " + name + ", Email: " + email + ", SĐT: " + phone;
    }
}


