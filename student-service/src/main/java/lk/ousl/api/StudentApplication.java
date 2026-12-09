package lk.ousl.api;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/students")
public class StudentApplication {

    private final StudentRepository repository;

    public StudentApplication(StudentRepository repository) {
        this.repository = repository;
    }

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }

    // Read - Get all students
    @GetMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // Create - Add a student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // Update - Update an existing student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        Student existing = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        existing.setName(student.getName());
        existing.setCourse(student.getCourse());

        return repository.save(existing);
    }

    // Delete - Delete a student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

    // Student entity mapped to the database table
    @Entity
    @Table(name = "students")
    class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String course;

    public Student() {}

    // Constructor to initialize student details
    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}

// Provides database operations for student records
interface StudentRepository
        extends JpaRepository<Student, Long> {
}
