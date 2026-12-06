package com.example.cinema.controller;

import com.example.cinema.dto.CastingRequest;
import com.example.cinema.model.Casting;
import com.example.cinema.service.CastingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Casting> create(@RequestBody CastingRequest request) {
        Casting created = castingService.createFromRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Casting> update(@PathVariable Long id, @RequestBody Casting casting) {
        return ResponseEntity.ok(castingService.update(id, casting));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        castingService.delete(id);
        return ResponseEntity.noContent().build();
    }

}