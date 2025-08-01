package org.example.dogapi.controller;

import org.example.dogapi.model.Dog;
import org.example.dogapi.service.DogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dogs")
public class DogController {
    private final DogService service;

    public DogController(DogService service) {
        this.service = service;
    }

    @GetMapping
    public List<Dog> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dog> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Dog create(@RequestBody Dog dog) {
        return service.create(dog);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dog> update(@PathVariable Long id, @RequestBody Dog dog) {
        return service.update(id, dog)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
