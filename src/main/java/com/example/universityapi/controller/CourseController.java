package com.example.universityapi.controller;

import com.example.universityapi.model.Course;
import com.example.universityapi.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository repo;

    public CourseController(CourseRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Course> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Course getById(@PathVariable int id) {
        return repo.findById(id);
    }

    @PostMapping
    public String create(@RequestBody Course c) {
        repo.insert(c);
        return "Inserted";
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        repo.delete(id);
        return "Deleted";
    }
    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody Course c) {
        repo.update(id, c);
        return "Updated";
    }

}
