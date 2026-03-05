package com.example.demo.controller;

import com.example.demo.model.SuperPoder;
import com.example.demo.repository.SuperPoderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/poderes")
@CrossOrigin(origins = "http://localhost:4200")
public class SuperPoderController {

    private final SuperPoderRepository repository;

    public SuperPoderController(SuperPoderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<SuperPoder> listar() {
        return repository.findAll();
    }
}