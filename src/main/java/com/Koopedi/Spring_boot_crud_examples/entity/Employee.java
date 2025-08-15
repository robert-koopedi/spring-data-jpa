package com.Koopedi.Spring_boot_crud_examples.entity;

import jakarta.persistence.*;
import lombok.*;



import static jakarta.persistence.GenerationType.SEQUENCE;

@Data
@Entity
@Table( name = "employee",

uniqueConstraints = {
        @UniqueConstraint(name = "employee_email_unique", columnNames = "email")
}
)

public class Employee {
    @Id
    @SequenceGenerator(
            name = "employee_sequence",
            sequenceName =  "employee_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy =  SEQUENCE,
            generator = "employee_sequence"
    )
    @Column(
            name = "id",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private Long id;
    @Column(
            name = "first_name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String first_name;
    @Column(
            name = "last_name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String last_name;

    @Column(
            name = "email",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String email;
    @Column(
            name = "age",
            nullable = false

    )
    private int age;

    public Employee(String first_name, String last_name, String email, int age) {

        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

}
