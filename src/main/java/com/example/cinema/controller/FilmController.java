package com.example.cinema.controller;

import com.example.cinema.model.Film;
import com.example.cinema.model.Utilisateur;
import com.example.cinema.service.FilmService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
public class FilmController {
    private final FilmService filmService;

    public FilmController(FilmService filmService){
        this.filmService = filmService;
    }
    @GetMapping
    public List<Film> getFilms(){
        return filmService.getAllFilms();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        return ResponseEntity.ok(filmService.getFilmById(id));
    }

    @PostMapping
    public ResponseEntity<Film> creer(@RequestBody Film film) {
        Film cree = filmService.creerFilm(film);
        return ResponseEntity.status(HttpStatus.CREATED).body(cree);
    }

}
