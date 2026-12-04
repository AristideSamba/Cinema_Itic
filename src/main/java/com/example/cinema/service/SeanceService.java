package com.example.cinema.service;

import com.example.cinema.dto.SeanceDTO;
import com.example.cinema.model.Film;
import com.example.cinema.model.Salle;
import com.example.cinema.model.Seance;
import com.example.cinema.repository.FilmRepository;
import com.example.cinema.repository.SalleRepository;
import com.example.cinema.repository.SeanceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final FilmRepository filmRepository;
    private final SalleRepository salleRepository;

    public SeanceService(
            SeanceRepository seanceRepository,
            FilmRepository filmRepository,
            SalleRepository salleRepository
    ) {
        this.seanceRepository = seanceRepository;
        this.filmRepository = filmRepository;
        this.salleRepository = salleRepository;
    }

    public List<SeanceDTO> findAll() {
        return seanceRepository.findAll()
                .stream()
                .map(SeanceDTO::fromEntity)
                .toList();
    }

    public SeanceDTO getById(Long id) {
        Seance seance = seanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Séance non trouvée"));
        return SeanceDTO.fromEntity(seance);
    }

    public SeanceDTO create(SeanceDTO dto) {
        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film non trouvé"));

        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle non trouvée"));

        Seance seance = new Seance();
        seance.setFilm(film);
        seance.setSalle(salle);
        seance.setDateHeureDebut(dto.getDateHeureDebut());
        seance.setTarif(dto.getTarif());

        Seance saved = seanceRepository.save(seance);
        return SeanceDTO.fromEntity(saved);
    }

    public SeanceDTO update(Long id, SeanceDTO dto) {
        Seance existing = seanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Séance non trouvée"));

        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film non trouvé"));

        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle non trouvée"));

        existing.setFilm(film);
        existing.setSalle(salle);
        existing.setDateHeureDebut(dto.getDateHeureDebut());
        existing.setTarif(dto.getTarif());

        Seance updated = seanceRepository.save(existing);
        return SeanceDTO.fromEntity(updated);
    }

    public void delete(Long id) {
        Seance existing = seanceRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Séance non trouvée"));
        seanceRepository.delete(existing);
    }
}