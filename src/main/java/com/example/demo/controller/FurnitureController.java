package com.example.demo.controller;

import com.example.demo.model.Furniture;
import com.example.demo.repository.FurnitureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/furniture")
@RequiredArgsConstructor
public class FurnitureController {

    private final FurnitureRepository furnitureRepository;

    @GetMapping
    public List<Furniture> getAll(@RequestParam(required = false) String category) {
        if (category != null) {
            return furnitureRepository.findByCategory(category);
        }
        return furnitureRepository.findAll();
    }

    @GetMapping("/{id}")
    public Furniture getById(@PathVariable Long id) {
        return furnitureRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Furniture not found"
                        ));
    }
}

