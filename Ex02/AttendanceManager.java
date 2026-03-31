package Session13.Ex06.Ex02;

import java.util.ArrayList;

class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> students = new ArrayList<>();

    @Override
    public void add(Student student) {
        students.add(student);
        System.out.println("Sinh viên đã được thêm thành công.");
    }

    @Override
    public void update(int id, Student newStudent) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newStudent.toString().split(": ")[2]); // hoặc s.setName(newStudent.getName())
                System.out.println("Sinh viên đã được sửa thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên với ID này.");
    }

    @Override
    public void delete(int id) {
        students.removeIf(s -> s.getId() == id);
        System.out.println("Đã xóa thành công sinh viên!");
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }
}

