package repository;

import java.util.List;
import model.Student;

public class StudentRepository implements Repository<Student> {
    private List<Student> students;

    public StudentRepository(List<Student> students) {
        this.students = students;
    }

    @Override
    public void add(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> getAll() {
        return students;
    }

    @Override
    public void delete(int id) {
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            System.out.println("Mahasiswa dengan id " + id + " berhasil dihapus.");
        } else {
            System.out.println("Mahasiswa dengan id " + id + " tidak ditemukan.");
        }
    }
}
