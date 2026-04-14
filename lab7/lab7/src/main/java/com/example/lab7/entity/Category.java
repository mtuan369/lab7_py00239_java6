package com.example.lab7.entity; // Đổi lại tên package theo máy bạn nếu cần

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Categories")
public class Category {
    @Id
    private String id;
    private String name;
}