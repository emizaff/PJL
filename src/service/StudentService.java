package service;

import model.Student;
import java.util.ArrayList;
import java.util.List; 

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void deleteStudent(int id) {
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            System.out.println("Mahasiswa dengan id " + id + " berhasil; dihapus.");
        } else {
            System.out.println("Mahasiswa dengan id " + id + " tidak ditemukan.");
        }

    }
}
