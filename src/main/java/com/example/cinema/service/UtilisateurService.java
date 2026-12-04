package com.example.cinema.service;

import com.example.cinema.model.Utilisateur;
import com.example.cinema.repository.UtilisateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UtilisateurService {

    private UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    public Utilisateur getUtilisateurById(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Utilisateur non trouvé, id: " + id));
    }

    public Utilisateur createUtilisateur(Utilisateur utilisateur) {
        if(utilisateurRepository.existsByMail(utilisateur.getMail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Un utilisateur avec cet email existe deja"
            );
        }
        utilisateur.setId(null);
        return utilisateurRepository.save(utilisateur);
    }
}
