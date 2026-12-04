package com.example.cinema.controller;

import com.example.cinema.dto.SalleDTO;
import com.example.cinema.service.SalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
public class SalleController {

    private final SalleService salleService;

    public SalleController(SalleService salleService) {
        this.salleService = salleService;
    }

    @GetMapping
    public ResponseEntity<List<SalleDTO>> getAllSalles() {
        return ResponseEntity.ok(salleService.getAllSalles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalleDTO> getSalleById(@PathVariable Long id) {
        return ResponseEntity.ok(salleService.getSalleById(id));
    }

    @PostMapping
    public ResponseEntity<SalleDTO> creerSalle(@RequestBody SalleDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salleService.creerSalle(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalleDTO> modifierSalle(@PathVariable Long id, @RequestBody SalleDTO dto) {
        return ResponseEntity.ok(salleService.modifierSalle(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerSalle(@PathVariable Long id) {
        salleService.supprimerSalle(id);
        return ResponseEntity.noContent().build();
    }
}