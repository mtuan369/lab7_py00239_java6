package com.example.lab7.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Users")
public class UserApp {
    @Id
    private String username;
    private String password;
    private String fullname;
    private Boolean enabled;
    private String role; // Chỉ nhận giá trị "USER" hoặc "ADMIN"
}