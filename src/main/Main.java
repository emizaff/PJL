package main;

import java.util.List;
import java.util.stream.Collectors;

import model.Student;
import service.StudentService;
import repository.StudentRepository;

public class Main {
    public static void main(String[] args) {
        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);

        service.addStudent(new Student("15", "Andi", 85));
        service.addStudent(new Student("25", "Andi", 70));
        service.addStudent(new Student("3", "Budi", 90));
        service.addStudent(new Student("4", "Diana", 60));
        service.addStudent(new Student("5", "Eno", 80));
        service.addStudent(new Student("5", "Faiq", 60));



        System.out.println("=== Daftar Mahasiswa: LIST ===");
        service.getAllStudents().forEach(System.out::println);

        System.out.println("\n=== Nama Mahasiswa Unik: SET ===");
        service.getUniqueNames().forEach(System.out::println);

        System.out.println("\n=== Peta NIM ke Nama: MAP ===");
        service.getNimToNameMap().forEach((nim, name) -> System.out.println(nim + " -> " + name));

        System.out.println("\n=== Mahasiswa yang Lulus (>= 75): STREAM ===");
        service.getPassedStudents().forEach(System.out::println);

        System.out.println("\n=== Menghapus mahasiswa dengan nim 2... ===");
        service.deleteStudent("2");   

        System.out.println("\n=== Nama Mahasiswa BESAR ===");
        service.getUniqueNames().forEach(name -> System.out.println(name.toUpperCase()));

       System.out.println("\n=== MAHASISWA DIURUTKAN BERDASARKAN NIM (KECIL KE BESAR) ===");
        List<Student> sortStudents = service.getAllStudents().stream()

                .sorted((s1, s2) -> Integer.compare(Integer.parseInt(s1.getNim()), Integer.parseInt(s2.getNim())))
                .collect(Collectors.toList());
        
        sortStudents.forEach(s -> System.out.println(s));

    }
}