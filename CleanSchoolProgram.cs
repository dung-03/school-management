using System;
using System.Collections.Generic;

public class Student {
    public string Id { get; set; }
    public string Name { get; set; }
    public int Age { get; set; }
    public double GPA { get; set; }

    public override string ToString() =>
        $"ID:{Id} Name:{Name} Age:{Age} GPA:{GPA}";
}

public class CleanSchoolProgram {
    static List<Student> students = new();

    public static void Main() {
        int menu = 0;
        while (menu != 99) {
            Console.WriteLine("1. Them SV\n2. Xoa SV\n3. Hien thi SV\n99. Thoat");
            menu = int.Parse(Console.ReadLine() ?? "0");
            switch (menu) {
                case 1: AddStudent(); break;
                case 2: RemoveStudent(); break;
                case 3: ShowStudents(); break;
            }
        }
    }

    static void AddStudent() {
        Console.Write("Nhap id: "); string id = Console.ReadLine();
        Console.Write("Nhap ten: "); string name = Console.ReadLine();
        Console.Write("Nhap tuoi: "); int age = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Nhap GPA: "); double gpa = double.Parse(Console.ReadLine() ?? "0");
        students.Add(new Student { Id = id, Name = name, Age = age, GPA = gpa });
    }

    static void RemoveStudent() {
        Console.Write("Nhap id can xoa: "); string id = Console.ReadLine();
        students.RemoveAll(s => s.Id == id);
    }

    static void ShowStudents() {
        foreach (var s in students) Console.WriteLine(s);
    }
}
// comment mới