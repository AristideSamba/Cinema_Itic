package com.example.cinema.repository;

import com.example.cinema.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByMail(String email);
    boolean existsByMail(String mail);
}
