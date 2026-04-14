package com.example.lab7.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "Products")
public class Product {
    @Id
    private String id;
    private String name;
    private Double price;
    private LocalDate date;
    private String categoryId; // Khóa ngoại liên kết với Category
}