package com.Koopedi.Spring_boot_crud_examples.repository;

import com.Koopedi.Spring_boot_crud_examples.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
//import java.util.List;

public interface StudentsRepository extends JpaRepository<Student, Integer> {
    List<Student> findAllByName(String name);
}
