package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Operator;
import com.example.demo.service.OperatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/operators")
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:3000}")
public class OperatorsController {
    private final OperatorService service;
    public OperatorsController(OperatorService service) { this.service = service; }
    @GetMapping
    public List<Operator> getAll() { return service.findAll(); }
    @PostMapping
    public ResponseEntity<Operator> create(@RequestBody Operator body) {
        Operator saved = service.create(body);
        return ResponseEntity.created(URI.create("/api/operators/" + saved.getId())).body(saved);
    }
    @PutMapping("/{id}/assign/{requestId}")
    public ApplicationRequest assign(@PathVariable Long id, @PathVariable Long requestId) { return service.assignToRequest(id, requestId); }
}
