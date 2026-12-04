package com.example.cinema.controller;

import com.example.cinema.dto.SeanceDTO;
import com.example.cinema.service.SeanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seances")
public class SeanceController {

    private final SeanceService seanceService;

    public SeanceController(SeanceService seanceService) {
        this.seanceService = seanceService;
    }

    @GetMapping
    public List<SeanceDTO> getAll() {
        return seanceService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeanceDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(seanceService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SeanceDTO> create(@RequestBody SeanceDTO dto) {
        SeanceDTO created = seanceService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeanceDTO> update(@PathVariable Long id, @RequestBody SeanceDTO dto) {
        return ResponseEntity.ok(seanceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        seanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}