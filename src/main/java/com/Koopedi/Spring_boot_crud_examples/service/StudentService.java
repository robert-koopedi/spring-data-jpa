package com.Koopedi.Spring_boot_crud_examples.service;

import com.Koopedi.Spring_boot_crud_examples.entity.Student;
import com.Koopedi.Spring_boot_crud_examples.repository.StudentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentsRepository repository;

    // Save single student
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // Save multiple students
    public List<Student> saveStudents(List<Student> students) {
        return repository.saveAll(students);
    }

    // Get all students
    public List<Student> findAll() {
        return repository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(int id) {
        return repository.findById(id);
    }

    // Get students by name
    public List<Student> getStudentByName(String name) {
        return repository.findAllByName(name);
    }

//     Update student
//    public Student updateStudent(Student student) {
//        Optional<Student> existingStudent = repository.findById(student.getId());
//        if (existingStudent.isPresent()) {
//            Student updated = existingStudent.get();
//            updated.setName(student.getName());
//            updated.setEmail(student.getEmail());
//            updated.setCourse(student.getCourse());
//            return repository.save(updated);
//        }
//        return null; // or throw exception if not found
//    }

    // Delete student by ID
    public String deleteStudent(int id) {
        repository.deleteById(id);
        return "Student removed !! ID: " + id;
    }
}
