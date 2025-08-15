package com.Koopedi.Spring_boot_crud_examples;

import com.Koopedi.Spring_boot_crud_examples.entity.Employee;
import com.Koopedi.Spring_boot_crud_examples.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootCrudExamplesApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootCrudExamplesApplication.class, args);

	}
	@Bean
	CommandLineRunner commandLineRunner(EmployeeRepository employeeRepository) {
		return args -> {
			Employee ben = new Employee("Ben","Lamola","Lamolantwa10@gmail.com",25);
			employeeRepository.save(ben);
		};
	}

}
