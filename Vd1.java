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
        return "ID:" + id + " Name:" + name + " Age:" + age + " GPA:" + gpa;
    }
}

public class CleanSchoolProgramJava {
    private static List<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int menu = 0;
        while (menu != 99) {
            System.out.println("1. Them SV");
            System.out.println("2. Xoa SV");
            System.out.println("3. Hien thi tat ca SV");
            System.out.println("4. Cap nhat SV");
            System.out.println("99. Thoat");
            System.out.print("Chon: ");
            menu = Integer.parseInt(sc.nextLine());

            switch (menu) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> showStudents();
                case 4 -> updateStudent();
            }
        }
    }

    private static void addStudent() {
        System.out.print("Nhap id: "); String id = sc.nextLine();
        System.out.print("Nhap ten: "); String name = sc.nextLine();
        System.out.print("Nhap tuoi: "); int age = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap GPA: "); double gpa = Double.parseDouble(sc.nextLine());
        students.add(new Student(id, name, age, gpa));
    }

    private static void removeStudent() {
        System.out.print("Nhap id can xoa: "); String id = sc.nextLine();
        students.removeIf(s -> s.getId().equals(id));
    }

    private static void showStudents() {
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Nhap id can cap nhat: "); String id = sc.nextLine();
        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.print("Nhap ten moi: "); s.setName(sc.nextLine());
                System.out.print("Nhap tuoi moi: "); s.setAge(Integer.parseInt(sc.nextLine()));
                System.out.print("Nhap GPA moi: "); s.setGpa(Double.parseDouble(sc.nextLine()));
                break;
            }
        }
    }
}
// comment đã sửa