package com.example.cinema.controller;

import com.example.cinema.model.Casting;
import com.example.cinema.service.CastingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/castings")
public class CastingController {

    private final CastingService castingService;

    public CastingController(CastingService castingService) {
        this.castingService = castingService;
    }

    @GetMapping
    public List<Casting> getAll(@RequestParam(required = false) Long filmId) {
        if (filmId != null) {
            return castingService.findAllByFilmId(filmId);
        }
        return castingService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Casting> getById(@PathVariable Long id) {
        return ResponseEntity.ok(castingService.getCastingById(id));
    }

    @PostMapping
    public ResponseEntity<Casting> create(@RequestBody Casting casting) {
        Casting created = castingService.create(casting);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}