package com.example.cinema.mapper;

import com.example.cinema.dto.CastingDTO;
import com.example.cinema.model.Casting;
import org.springframework.stereotype.Component;

@Component
public class CastingMapper {

    public CastingDTO toDTO(Casting casting) {
        if (casting == null) return null;
        CastingDTO dto = new CastingDTO();
        dto.setId(casting.getId());
        dto.setNomPersonnage(casting.getNomPersonnage());
        dto.setRole(casting.getRole());
        if (casting.getFilm() != null) {
            dto.setFilmId(casting.getFilm().getId());
            dto.setFilmTitre(casting.getFilm().getTitre());
        }
        return dto;
    }

    public Casting toEntity(CastingDTO dto) {
        if (dto == null) return null;
        Casting casting = new Casting();
        casting.setId(dto.getId());
        casting.setNomPersonnage(dto.getNomPersonnage());
        casting.setRole(dto.getRole());
        return casting;
    }
}