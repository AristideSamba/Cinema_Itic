package com.example.cinema.mapper;

import com.example.cinema.dto.FilmDTO;
import com.example.cinema.model.Film;
import org.springframework.stereotype.Component;

@Component
public class FilmMapper {

    public FilmDTO toDTO(Film film) {
        if (film == null) return null;
        FilmDTO dto = new FilmDTO();
        dto.setId(film.getId());
        dto.setTitre(film.getTitre());
        dto.setCourtSynopsis(film.getCourtSynopsis());
        dto.setDuree(film.getDuree());
        dto.setGenre(film.getGenre());
        dto.setDateDeSortie(film.getDateDeSortie());
        dto.setImage(film.getImage());
        dto.setStatut(film.getStatut());
        return dto;
    }

    public Film toEntity(FilmDTO dto) {
        if (dto == null) return null;
        Film film = new Film();
        film.setId(dto.getId());
        film.setTitre(dto.getTitre());
        film.setCourtSynopsis(dto.getCourtSynopsis());
        film.setDuree(dto.getDuree());
        film.setGenre(dto.getGenre());
        film.setDateDeSortie(dto.getDateDeSortie());
        film.setImage(dto.getImage());
        film.setStatut(dto.getStatut());
        return film;
    }
}