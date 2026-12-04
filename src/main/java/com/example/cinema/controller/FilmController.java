package com.example.cinema.controller;

import com.example.cinema.dto.FilmDTO;
import com.example.cinema.service.FilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public List<FilmDTO> getFilms() {
        return filmService.getAllFilms();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FilmDTO> getFilmById(@PathVariable Long id) {
        return ResponseEntity.ok(filmService.getFilmById(id));
    }

    @PostMapping
    public ResponseEntity<FilmDTO> creer(@RequestBody FilmDTO dto) {
        FilmDTO cree = filmService.creer(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }
    @GetMapping("/recherche")
    public List<FilmDTO> rechercher(@RequestParam(required = false) String titre) {
        return filmService.rechercherParTitre(titre);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FilmDTO> modifier(@PathVariable Long id, @RequestBody FilmDTO dto) {
        return ResponseEntity.ok(filmService.modifier(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        filmService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

}