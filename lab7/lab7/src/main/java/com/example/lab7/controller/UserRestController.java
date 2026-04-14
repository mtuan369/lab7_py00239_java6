package com.example.lab7.controller;

import com.example.lab7.dao.UserDAO;
import com.example.lab7.entity.UserApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    @Autowired
    UserDAO dao;

    @GetMapping
    public List<UserApp> getAll() { return dao.findAll(); }

    @PostMapping
    public UserApp create(@RequestBody UserApp item) { return dao.save(item); }

    @PutMapping("/{username}")
    public UserApp update(@PathVariable("username") String username, @RequestBody UserApp item) {
        return dao.save(item);
    }

    @DeleteMapping("/{username}")
    public void delete(@PathVariable("username") String username) { dao.deleteById(username); }
}