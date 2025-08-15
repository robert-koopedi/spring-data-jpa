package com.Koopedi.Spring_boot_crud_examples.repository;

import com.Koopedi.Spring_boot_crud_examples.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
