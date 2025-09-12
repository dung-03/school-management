using System;
using System.Collections.Generic;
//comments mới
public class Student {
    public string Id { get; set; }
    public string Name { get; set; }
    public int Age { get; set; }
    public double GPA { get; set; }

    public override string ToString() =>
        $"ID:{Id} | Name:{Name} | Age:{Age} | GPA:{GPA}";
}

public class CleanSchoolProgram {
    static List<Student> students = new();

    public static void Main() {
        int menu = 0;
        while (menu != 99) {
            Console.WriteLine("\n===== MENU =====");
            Console.WriteLine("1. Thêm SV");
            Console.WriteLine("2. Xóa SV");
            Console.WriteLine("3. Hiển thị SV");
            Console.WriteLine("99. Thoát");
            Console.Write("Chọn: ");

            if (!int.TryParse(Console.ReadLine(), out menu)) {
                Console.WriteLine("❌ Nhập số hợp lệ!");
                continue;
            }

            switch (menu) {
                case 1: AddStudent(); break;
                case 2: RemoveStudent(); break;
                case 3: ShowStudents(); break;
                case 99: Console.WriteLine("Thoát chương trình..."); break;
                default: Console.WriteLine("❌ Lựa chọn không hợp lệ!"); break;
            }
        }
    }

    static void AddStudent() {
        Console.Write("Nhập id: ");
        string id = Console.ReadLine();

        if (students.Exists(s => s.Id == id)) {
            Console.WriteLine("❌ ID đã tồn tại!");
            return;
        }

        Console.Write("Nhập tên: ");
        string name = Console.ReadLine();

        Console.Write("Nhập tuổi: ");
        if (!int.TryParse(Console.ReadLine(), out int age)) {
            Console.WriteLine("❌ Tuổi không hợp lệ!");
            return;
        }

        Console.Write("Nhập GPA: ");
        if (!double.TryParse(Console.ReadLine(), out double gpa)) {
            Console.WriteLine("❌ GPA không hợp lệ!");
            return;
        }

        students.Add(new Student { Id = id, Name = name, Age = age, GPA = gpa });
        Console.WriteLine("✅ Thêm SV thành công!");
    }

    static void RemoveStudent() {
        Console.Write("Nhập id cần xóa: ");
        string id = Console.ReadLine();
        int removed = students.RemoveAll(s => s.Id == id);

        if (removed > 0)
            Console.WriteLine("✅ Xóa SV thành công!");
        else
            Console.WriteLine("❌ Không tìm thấy SV với ID này!");
    }

    static void ShowStudents() {
        if (students.Count == 0) {
            Console.WriteLine("📌 Danh sách SV trống!");
            return;
        }

        Console.WriteLine("\n===== DANH SÁCH SINH VIÊN =====");
        foreach (var s in students) Console.WriteLine(s);
    }
}
