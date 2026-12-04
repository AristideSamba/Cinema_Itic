package com.example.cinema.repository;

import com.example.cinema.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitreContainingIgnoreCase(String titre);
}
