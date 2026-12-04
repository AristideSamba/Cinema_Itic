package com.example.cinema.dto;

import com.example.cinema.enums.Equipement;
import com.example.cinema.model.Salle;

public class SalleDTO {

    private Long id;
    private String nom;
    private int numeroSalle;
    private Equipement equipement;

    public SalleDTO() {
    }

    public SalleDTO(Long id, String nom, int numeroSalle, Equipement equipement) {
        this.id = id;
        this.nom = nom;
        this.numeroSalle = numeroSalle;
        this.equipement = equipement;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNumeroSalle() {
        return numeroSalle;
    }

    public void setNumeroSalle(int numeroSalle) {
        this.numeroSalle = numeroSalle;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    public static SalleDTO fromEntity(Salle salle) {
        if (salle == null) {
            return null;
        }
        SalleDTO dto = new SalleDTO();
        dto.setId(salle.getId());
        dto.setNom(salle.getNom());
        dto.setNumeroSalle(salle.getNumeroSalle());
        dto.setEquipement(salle.getEquipement());
        return dto;
    }

    public Salle toEntity() {
        Salle salle = new Salle();
        salle.setId(this.id);
        salle.setNom(this.nom);
        salle.setNumeroSalle(this.numeroSalle);
        salle.setEquipement(this.equipement);
        return salle;
    }
}
