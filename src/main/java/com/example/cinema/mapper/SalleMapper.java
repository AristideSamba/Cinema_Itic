package com.example.cinema.mapper;

import com.example.cinema.dto.SalleDTO;
import com.example.cinema.model.Salle;
import org.springframework.stereotype.Component;

@Component
public class SalleMapper {

    public SalleDTO toDTO(Salle salle) {
        if (salle == null) return null;
        SalleDTO dto = new SalleDTO();
        dto.setId(salle.getId());
        dto.setNom(salle.getNom());
        dto.setNumeroSalle(salle.getNumeroSalle());
        dto.setEquipement(salle.getEquipement());
        return dto;
    }

    public Salle toEntity(SalleDTO dto) {
        if (dto == null) return null;
        Salle salle = new Salle();
        salle.setId(dto.getId());
        salle.setNom(dto.getNom());
        salle.setNumeroSalle(dto.getNumeroSalle());
        salle.setEquipement(dto.getEquipement());
        return salle;
    }
}