package main;

import model.Student;
import service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();

        // Menambahkan mahasiswa
        studentService.addStudent(new Student(1, "Alice", "Computer Science"));
        studentService.addStudent(new Student(2, "Bob", "Mathematics"));
        studentService.addStudent(new Student(3, "Charlie", "Physics"));

        // Menampilkan daftar mahasiswa
        System.out.println("Daftar Mahasiswa:");
        for (Student student : studentService.getStudents()) {
            System.out.println(student);
        }

        // Menghapus mahasiswa dengan id 2
        System.out.println("\nMenghapus mahasiswa dengan id 2...");
        studentService.deleteStudent(2);

        // Menampilkan daftar mahasiswa setelah penghapusan
        System.out.println("\nDaftar Mahasiswa setelah penghapusan:");
        for (Student student : studentService.getStudents()) {
            System.out.println(student);
        }
    }    
}
