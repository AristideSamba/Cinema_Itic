package com.example.cinema.repository;

import com.example.cinema.enums.RoleCasting;
import com.example.cinema.model.Casting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CastingRepository extends JpaRepository<Casting, Long> {
    List<Casting> findByFilmId(Long filmId);
    List<Casting> findByRole(RoleCasting role);
    List<Casting> findByFilmIdAndRole(Long filmId, RoleCasting role);
}
