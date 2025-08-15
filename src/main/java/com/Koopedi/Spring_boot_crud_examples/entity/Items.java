package com.Koopedi.Spring_boot_crud_examples.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table( name = "Items")
@Setter
@Getter

public class Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String brand;
    private String category;
    private int price;
    private String description;
    private Date createdAt;
}
