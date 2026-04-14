package com.example.lab7.controller;

import com.example.lab7.dao.ProductDAO;
import com.example.lab7.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/products")
public class ProductRestController {
    @Autowired
    ProductDAO dao;

    @GetMapping
    public List<Product> getAll() { return dao.findAll(); }

    @PostMapping
    public Product create(@RequestBody Product item) { return dao.save(item); }

    @PutMapping("/{id}")
    public Product update(@PathVariable("id") String id, @RequestBody Product item) {
        return dao.save(item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id) { dao.deleteById(id); }
}