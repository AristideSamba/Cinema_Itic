package com.example.cinema.controller;

import com.example.cinema.model.Utilisateur;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateursService utilisateursService;

    @GetMapping
    public List<Utilisateur> getUtilisateurs() {
        return utilisateursService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getUtilisateurById(@PathVariable Long id) {
        return utilisateurService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Utilisateur> createUtilisateur(@RequestBody Utilisateur utilisateur) {
        Utilisateur  sauvegarde = utilisateurService.save(utilisateur);
        return ResponseEntity.status(201).body(sauvegarde);
    }
}
