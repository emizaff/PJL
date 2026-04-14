package repository;

import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentRepository implements Repository<Student> {

    private List<Student> students = new ArrayList<>();

    @Override
    public void add(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> getAll() {
        return students;
    }

    @Override
    public boolean delete(int id) {

        return false;
    }

    public boolean deleteByNim(String nim) {
        return students.removeIf(student -> String.valueOf(student.getNim()).equals(nim));
    }
}