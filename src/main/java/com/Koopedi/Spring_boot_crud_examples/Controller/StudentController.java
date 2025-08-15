package com.Koopedi.Spring_boot_crud_examples.Controller;

import com.Koopedi.Spring_boot_crud_examples.entity.Student;
import com.Koopedi.Spring_boot_crud_examples.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Get all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.findAll();
    }

    // Add a single student
    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // Add multiple students
    @PostMapping("/addStudents")
    public List<Student> addStudents(@RequestBody List<Student> students) {
        return studentService.saveStudents(students);
    }

    // Find student by ID
    @GetMapping("/student/id/{id}")
    public Optional<Student> findStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    // Find students by name
    @GetMapping("/student/name/{name}")
    public List<Student> findStudentByName(@PathVariable String name) {
        return studentService.getStudentByName(name);
    }

//    // Update student by ID
//    @PutMapping("/updateStudent/{id}")
//    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
//        student.setId(id);
//        return studentService.updateStudent(student);
//    }

    // Delete student by ID
    @DeleteMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }
}
