package service;

import model.Student;
import repository.StudentRepository;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {
        repository.add(student);
    }

    public List<Student> getAllStudents() {
        return repository.getAll();
    }

    public Set<String> getUniqueNames() {
        Set<String> uniqueNames = new HashSet<>();
        for (Student student : repository.getAll()) {
            uniqueNames.add(student.getName());
        }
        return uniqueNames;
    }

    // Nama fungsi diubah agar cocok dengan Main.java kamu
    public Map<String, String> getNimToNameMap() {
        Map<String, String> nimNameMap = new HashMap<>();
        for (Student student : repository.getAll()) {
            nimNameMap.put(String.valueOf(student.getNim()), student.getName());
        }
        return nimNameMap;
    }

    public List<Student> getPassedStudents() {
        return repository.getAll().stream()
                .filter(student -> Integer.valueOf(student.getScore()) >= 75)
                .collect(Collectors.toList());
    }

    // Menambahkan fungsi delete untuk mengatasi error di Main.java
    public void deleteStudent(String nim) {
        boolean removed = repository.deleteByNim(nim);
        if (removed) {
            System.out.println("Mahasiswa dengan NIM " + nim + " berhasil dihapus.");
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        }
    }
}