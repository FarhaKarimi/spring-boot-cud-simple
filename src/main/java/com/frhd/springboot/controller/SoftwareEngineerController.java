package com.frhd.springboot.controller;

import com.frhd.springboot.model.SoftwareEngineer;
import com.frhd.springboot.service.SoftwareEngineerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/software-engineers")
public class SoftwareEngineerController {

    private final SoftwareEngineerService service;

    public SoftwareEngineerController(SoftwareEngineerService service) {
        this.service = service;
    }

    @GetMapping
    public List<SoftwareEngineer> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoftwareEngineer> getById(@PathVariable Integer id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public SoftwareEngineer create(@RequestBody SoftwareEngineer engineer) {
        return service.save(engineer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SoftwareEngineer> update(@PathVariable Integer id, @RequestBody SoftwareEngineer engineer) {
        return service.findById(id)
                .map(existing -> {
                    existing.setName(engineer.getName());
                    existing.setTechStack(engineer.getTechStack());
                    SoftwareEngineer updated = service.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (service.findById(id).isPresent()) {
            service.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
