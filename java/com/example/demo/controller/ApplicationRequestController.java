package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.service.ApplicationRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:3000}")
public class ApplicationRequestController {
    private final ApplicationRequestService service;
    public ApplicationRequestController(ApplicationRequestService service) { this.service = service; }
    @GetMapping
    public List<ApplicationRequest> getAll() { return service.findAll(); }
    @GetMapping("/{id}")
    public ApplicationRequest getById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping
    public ResponseEntity<ApplicationRequest> create(@RequestBody ApplicationRequest body) {
        ApplicationRequest saved = service.create(body);
        return ResponseEntity.created(URI.create("/api/requests/" + saved.getId())).body(saved);
    }
    @PutMapping("/{id}")
    public ApplicationRequest update(@PathVariable Long id, @RequestBody ApplicationRequest body) { return service.update(id, body); }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().body(java.util.Map.of("message", "Request deleted"));
    }
}
