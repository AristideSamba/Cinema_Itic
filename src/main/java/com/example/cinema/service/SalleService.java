package com.example.cinema.service;

import com.example.cinema.model.Salle;
import com.example.cinema.repository.SalleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalleService {
    private final SalleRepository salleRepository;
    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    public List<Salle> getAllSalles() {
        return salleRepository.findAll();
    }

    public Salle getSalleById(Long id) {
        return salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle introuvable : " + id));
    }

    public Salle creerSalle(Salle salle) {
        return salleRepository.save(salle);
    }


}
