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

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SeanceService {

    private static final long BATTEMENT_NETTOYAGE_MINUTES = 15L;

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

    public List<SeanceDTO> findByFilmId(Long filmId) {
        return seanceRepository.findByFilmId(filmId)
                .stream()
                .map(SeanceDTO::fromEntity)
                .toList();
    }

    public List<SeanceDTO> findBySalleId(Long salleId) {
        return seanceRepository.findBySalleId(salleId)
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
        validerDonneesSeance(dto, true);

        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film introuvable"));

        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle introuvable"));

        verifierAbsenceChevauchement(null, salle, film, dto.getDateHeureDebut());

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

        validerDonneesSeance(dto, false);

        Film film = filmRepository.findById(dto.getFilmId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Film introuvable"));

        Salle salle = salleRepository.findById(dto.getSalleId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle introuvable"));

        verifierAbsenceChevauchement(existing.getId(), salle, film, dto.getDateHeureDebut());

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

    private void validerDonneesSeance(SeanceDTO dto, boolean verifierDatePassee) {
        if (dto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Les données de la séance sont obligatoires");
        }
        if (dto.getFilmId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le film est obligatoire pour programmer une séance");
        }
        if (dto.getSalleId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La salle est obligatoire pour programmer une séance");
        }
        if (dto.getDateHeureDebut() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La date et l'heure de début sont obligatoires");
        }
        if (dto.getTarif() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le tarif doit être supérieur à 0");
        }
        if (verifierDatePassee && dto.getDateHeureDebut().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Impossible de programmer une séance dans le passé");
        }
    }

    private void verifierAbsenceChevauchement(
            Long seanceIdAExclure,
            Salle salle,
            Film nouveauFilm,
            LocalDateTime nouveauDebut
    ) {
        int dureeNouveauFilm = nouveauFilm.getDuree() > 0 ? nouveauFilm.getDuree() : 90;
        LocalDateTime nouvelleFin = nouveauDebut.plusMinutes(dureeNouveauFilm + BATTEMENT_NETTOYAGE_MINUTES);

        List<Seance> seancesSalle = seanceRepository.findBySalleId(salle.getId());
        for (Seance autre : seancesSalle) {
            if (seanceIdAExclure != null && seanceIdAExclure.equals(autre.getId())) {
                continue;
            }
            if (autre.getDateHeureDebut() == null || autre.getFilm() == null) {
                continue;
            }

            int dureeAutreFilm = autre.getFilm().getDuree() > 0 ? autre.getFilm().getDuree() : 90;
            LocalDateTime debutAutre = autre.getDateHeureDebut();
            LocalDateTime finAutre = debutAutre.plusMinutes(dureeAutreFilm + BATTEMENT_NETTOYAGE_MINUTES);

            boolean chevauche = nouveauDebut.isBefore(finAutre) && nouvelleFin.isAfter(debutAutre);
            if (chevauche) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Conflit d'horaire : la salle est déjà occupée sur ce créneau."
                );
            }
        }
    }
}