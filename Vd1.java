import java.util.*;

class Student {
    private String id;
    private String name;
    private int age;
    private double gpa;

    public Student(String id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGpa() { return gpa; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return "ID:" + id + " | Name:" + name + " | Age:" + age + " | GPA:" + gpa;
    }
}

public class CleanSchoolProgramJava {
    private static List<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int menu = 0;
        while (menu != 99) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm SV");
            System.out.println("2. Xóa SV");
            System.out.println("3. Hiển thị tất cả SV");
            System.out.println("4. Cập nhật SV");
            System.out.println("99. Thoát");
            System.out.print("Chọn: ");

            try {
                menu = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (menu) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> showStudents();
                case 4 -> updateStudent();
                case 99 -> System.out.println("Thoát chương trình...");
                default -> System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Nhập id: ");
        String id = sc.nextLine();

        // kiểm tra trùng id
        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.println("❌ ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age;
        try {
            age = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Tuổi không hợp lệ!");
            return;
        }

        System.out.print("Nhập GPA: ");
        double gpa;
        try {
            gpa = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ GPA không hợp lệ!");
            return;
        }

        students.add(new Student(id, name, age, gpa));
        System.out.println("✅ Thêm SV thành công!");
    }

    private static void removeStudent() {
        System.out.print("Nhập id cần xóa: ");
        String id = sc.nextLine();
        boolean removed = students.removeIf(s -> s.getId().equals(id));

        if (removed) {
            System.out.println("✅ Xóa SV thành công!");
        } else {
            System.out.println("❌ Không tìm thấy SV với ID này!");
        }
    }

    private static void showStudents() {
        if (students.isEmpty()) {
            System.out.println("📌 Danh sách SV trống!");
            return;
        }

        System.out.println("\n===== DANH SÁCH SINH VIÊN =====");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Nhập id cần cập nhật: ");
        String id = sc.nextLine();
        boolean found = false;

        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.print("Nhập tên mới: ");
                s.setName(sc.nextLine());

                System.out.print("Nhập tuổi mới: ");
                try {
                    s.setAge(Integer.parseInt(sc.nextLine()));
                } catch (NumberFormatException e) {
                    System.out.println("❌ Tuổi không hợp lệ, giữ nguyên giá trị cũ.");
                }

                System.out.print("Nhập GPA mới: ");
                try {
                    s.setGpa(Double.parseDouble(sc.nextLine()));
                } catch (NumberFormatException e) {
                    System.out.println("❌ GPA không hợp lệ, giữ nguyên giá trị cũ.");
                }

                System.out.println("✅ Cập nhật SV thành công!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Không tìm thấy SV với ID này!");
        }
    }
}
