package com.example.cinema.service;

import com.example.cinema.dto.CastingRequest;
import com.example.cinema.model.Casting;
import com.example.cinema.model.Film;
import com.example.cinema.repository.CastingRepository;
import com.example.cinema.repository.FilmRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CastingService {

    private final CastingRepository castingRepository;
    private final FilmRepository filmRepository;

    public CastingService(CastingRepository castingRepository, FilmRepository filmRepository) {
        this.castingRepository = castingRepository;
        this.filmRepository = filmRepository;
    }

    public List<Casting> findAll() {
        return castingRepository.findAll();
    }

    public List<Casting> findAllByFilmId(Long filmId) {
        return castingRepository.findByFilmId(filmId);
    }

    public Casting getCastingById(Long id) {
        return castingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Casting non trouvé"));
    }

    public Casting create(Casting casting) {
        casting.setId(null);
        if (casting.getFilm() != null && casting.getFilm().getId() != null) {
            Film film = filmRepository.findById(casting.getFilm().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Film non trouvé"));
            casting.setFilm(film);
        }
        return castingRepository.save(casting);
    }

    public Casting createFromRequest(CastingRequest request) {
        Film film = filmRepository.findById(request.getFilmId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film non trouvé"));

        Casting casting = new Casting();
        casting.setFilm(film);
        casting.setNomPersonnage(request.getNomPersonnage());
        casting.setRole(request.getRole());

        return castingRepository.save(casting);
    }

    public Casting update(Long id, Casting casting) {
        Casting existant = castingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Casting non trouvé"));

        if (casting.getFilm() != null && casting.getFilm().getId() != null) {
            Film film = filmRepository.findById(casting.getFilm().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Film non trouvé"));
            existant.setFilm(film);
        }
        existant.setNomPersonnage(casting.getNomPersonnage());
        existant.setRole(casting.getRole());

        return castingRepository.save(existant);
    }

    public void delete(Long id) {
        if (!castingRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Casting non trouvé");
        }
        castingRepository.deleteById(id);
    }
}