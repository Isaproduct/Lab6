package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:3000}")
public class CoursesController {
    private final CourseService service;
    public CoursesController(CourseService service) { this.service = service; }
    @GetMapping
    public List<Course> getAll() { return service.findAll(); }
    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course body) {
        Course saved = service.create(body);
        return ResponseEntity.created(URI.create("/api/courses/" + saved.getId())).body(saved);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().body(java.util.Map.of("message", "Course deleted"));
    }
}
