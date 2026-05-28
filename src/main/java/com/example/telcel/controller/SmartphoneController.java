package com.example.telcel.controller;

import com.example.telcel.model.Smartphone;
import com.example.telcel.repository.SmartphoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/smartphones")
@CrossOrigin(origins = "*")
public class SmartphoneController {

    @Autowired
    private SmartphoneRepository smartphoneRepository;

    @GetMapping
    public List<Smartphone> getAll() {
        return smartphoneRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Smartphone> getById(@PathVariable Integer id) {
        return smartphoneRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Smartphone create(@RequestBody Smartphone smartphone) {
        return smartphoneRepository.save(smartphone);
    }
}