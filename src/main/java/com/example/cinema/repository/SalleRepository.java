package com.example.cinema.repository;

import com.example.cinema.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    Optional<Salle> findByNomContainingIgnoreCase(String nom);
}
