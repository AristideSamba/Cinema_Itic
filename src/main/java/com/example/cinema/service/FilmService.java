package com.example.cinema.service;

import com.example.cinema.dto.FilmDTO;
import com.example.cinema.model.Film;
import com.example.cinema.repository.FilmRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public List<FilmDTO> getAllFilms() {
        return filmRepository.findAll()
                .stream()
                .map(FilmDTO::fromEntity)
                .toList();
    }

    public FilmDTO getFilmById(Long id) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film introuvable : " + id));
        return FilmDTO.fromEntity(film);
    }

    public FilmDTO creer(FilmDTO dto) {
        if (dto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Les données du film sont obligatoires");
        }
        if (dto.getTitre() == null || dto.getTitre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le titre du film est obligatoire");
        }
        if (dto.getDuree() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La durée du film doit être supérieure à 0 minute");
        }

        Film film = dto.toEntity();
        film.setId(null);
        film.setTitre(dto.getTitre().trim());

        Film saved = filmRepository.save(film);
        return FilmDTO.fromEntity(saved);
    }
    public List<FilmDTO> rechercherParTitre(String titre) {
        if (titre == null || titre.isBlank()) {
            return getAllFilms();
        }
        return filmRepository.findByTitreContainingIgnoreCase(titre.trim())
                .stream()
                .map(FilmDTO::fromEntity)
                .toList();
    }

    public FilmDTO modifier(Long id, FilmDTO dto) {
        if (dto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Les données du film sont obligatoires");
        }
        if (dto.getTitre() == null || dto.getTitre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le titre du film est obligatoire");
        }
        if (dto.getDuree() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La durée du film doit être supérieure à 0 minute");
        }

        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film introuvable : " + id));

        film.setTitre(dto.getTitre().trim());
        film.setDuree(dto.getDuree());
        film.setGenre(dto.getGenre());
        film.setDateDeSortie(dto.getDateDeSortie());

        Film updated = filmRepository.save(film);
        return FilmDTO.fromEntity(updated);
    }

    public void supprimer(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Film introuvable : " + id);
        }
        filmRepository.deleteById(id);
    }

}