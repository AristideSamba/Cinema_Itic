package com.example.cinema.service;

import com.example.cinema.dto.SalleDTO;
import com.example.cinema.model.Salle;
import com.example.cinema.repository.SalleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SalleService {

    private final SalleRepository salleRepository;

    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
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

        Salle salle = dto.toEntity();
        salle.setId(null);
        salle.setNom(dto.getNom().trim());

        Salle saved = salleRepository.save(salle);
        return SalleDTO.fromEntity(saved);
    }
}