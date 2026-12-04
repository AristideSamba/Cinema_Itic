package com.example.cinema.controller;

import com.example.cinema.model.Salle;
import com.example.cinema.service.SalleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
public class SalleController {
    private final SalleService salleService;

    public SalleController(SalleService salleService){
        this.salleService = salleService;
    }

    @GetMapping
    public ResponseEntity<List<Salle>> getAllSalles() {
        return ResponseEntity.ok(salleService.getAllSalles());
    }

    @PostMapping
    public ResponseEntity<Salle> creerSalle(@RequestBody Salle salle) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salleService.creerSalle(salle));
    }





}
