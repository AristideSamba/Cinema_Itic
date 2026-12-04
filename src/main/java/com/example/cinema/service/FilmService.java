package com.example.cinema.service;

import com.example.cinema.model.Film;
import com.example.cinema.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {
    private final FilmRepository filmRepository;
    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }


    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    public Film getFilmById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Film introuvable : " + id));
    }
    public Film creerFilm(Film film) {
        return filmRepository.save(film);
    }
}
