package com.example.cinema.service;

import com.example.cinema.dto.SalleDTO;
import com.example.cinema.model.Salle;
import com.example.cinema.repository.SalleRepository;
import com.example.cinema.repository.SeanceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SalleService {

    private final SalleRepository salleRepository;
    private final SeanceRepository seanceRepository;

    public SalleService(SalleRepository salleRepository, SeanceRepository seanceRepository) {
        this.salleRepository = salleRepository;
        this.seanceRepository = seanceRepository;
    }

    public List<SalleDTO> getAllSalles() {
        return salleRepository.findAll()
                .stream()
                .map(SalleDTO::fromEntity)
                .toList();
    }

    public SalleDTO getSalleById(Long id) {
        Salle salle = salleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle introuvable : " + id));
        return SalleDTO.fromEntity(salle);
    }

    public SalleDTO creerSalle(SalleDTO dto) {
        validerDonneesSalle(dto);

        Salle salle = dto.toEntity();
        salle.setId(null);
        salle.setNom(dto.getNom().trim());

        Salle saved = salleRepository.save(salle);
        return SalleDTO.fromEntity(saved);
    }

    public SalleDTO modifierSalle(Long id, SalleDTO dto) {
        Salle existing = salleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle introuvable : " + id));

        validerDonneesSalle(dto);

        existing.setNom(dto.getNom().trim());
        existing.setNumeroSalle(dto.getNumeroSalle());
        existing.setEquipement(dto.getEquipement());

        Salle updated = salleRepository.save(existing);
        return SalleDTO.fromEntity(updated);
    }

    public void supprimerSalle(Long id) {
        Salle existing = salleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salle introuvable : " + id));

        if (!seanceRepository.findBySalleId(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Impossible de supprimer cette salle : des séances y sont déjà programmées");
        }

        salleRepository.delete(existing);
    }

    private void validerDonneesSalle(SalleDTO dto) {
        if (dto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Les données de la salle sont obligatoires");
        }
        if (dto.getNom() == null || dto.getNom().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le nom de la salle est obligatoire");
        }
        if (dto.getNumeroSalle() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le numéro de salle doit être supérieur à 0");
        }
    }
}