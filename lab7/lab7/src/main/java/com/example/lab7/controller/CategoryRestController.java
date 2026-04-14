package com.example.lab7.controller; // Đổi lại package tương ứng với máy bạn

import com.example.lab7.dao.CategoryDAO;
import com.example.lab7.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/categories")
public class CategoryRestController {
    @Autowired
    CategoryDAO dao;

    @GetMapping
    public List<Category> getAll() { return dao.findAll(); }

    @PostMapping
    public Category create(@RequestBody Category item) { return dao.save(item); }

    @PutMapping("/{id}")
    public Category update(@PathVariable("id") String id, @RequestBody Category item) {
        return dao.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id) { dao.deleteById(id); }
}