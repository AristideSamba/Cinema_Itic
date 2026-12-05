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
    public Utilisateur modifierUtilisateur(Long id, Utilisateur utilisateur) {
        Utilisateur existant = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur non trouvé, id: " + id));

        if (utilisateur.getMail() != null
                && !utilisateur.getMail().equals(existant.getMail())
                && utilisateurRepository.existsByMail(utilisateur.getMail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Un utilisateur avec cet email existe deja"
            );
        }

        existant.setMail(utilisateur.getMail());

        return utilisateurRepository.save(existant);
    }

    public void supprimerUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Utilisateur non trouvé");
        }
        utilisateurRepository.deleteById(id);
    }
}
