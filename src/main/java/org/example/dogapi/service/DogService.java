package org.example.dogapi.service;

import org.example.dogapi.model.Dog;
import org.example.dogapi.repository.DogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DogService {
    private final DogRepository repo;

    public DogService(DogRepository repo) {
        this.repo = repo;
    }

    public List<Dog> getAll() {
        return repo.findAll();
    }

    public Optional<Dog> getById(Long id) {
        return repo.findById(id);
    }

    public Dog create(Dog dog) {
        return repo.save(dog);
    }

    public Optional<Dog> update(Long id, Dog newDog) {
        return repo.findById(id).map(dog -> {
            dog.setName(newDog.getName());
            dog.setBreed(newDog.getBreed());
            dog.setAge(newDog.getAge());
            return repo.save(dog);
        });
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}