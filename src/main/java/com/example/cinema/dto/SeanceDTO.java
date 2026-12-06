package com.example.cinema.dto;

import com.example.cinema.enums.Equipement;
import com.example.cinema.model.Film;
import com.example.cinema.model.Salle;
import com.example.cinema.model.Seance;

import java.time.LocalDateTime;

public class SeanceDTO {

    private Long id;
    private Long filmId;
    private String filmTitre;
    private Long salleId;
    private String salleNom;
    private LocalDateTime dateHeureDebut;
    private double tarif;
    private Equipement salleEquipement;

    public SeanceDTO() {
    }

    public SeanceDTO(Long id, Long filmId, String filmTitre, Long salleId, String salleNom, LocalDateTime dateHeureDebut, double tarif, Equipement  salleEquipement) {
        this.id = id;
        this.filmId = filmId;
        this.filmTitre = filmTitre;
        this.salleId = salleId;
        this.salleNom = salleNom;
        this.dateHeureDebut = dateHeureDebut;
        this.tarif = tarif;
        this.salleEquipement = salleEquipement;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFilmId() {
        return filmId;
    }

    public void setFilmId(Long filmId) {
        this.filmId = filmId;
    }

    public String getFilmTitre() {
        return filmTitre;
    }

    public void setFilmTitre(String filmTitre) {
        this.filmTitre = filmTitre;
    }

    public Long getSalleId() {
        return salleId;
    }

    public void setSalleId(Long salleId) {
        this.salleId = salleId;
    }

    public String getSalleNom() {
        return salleNom;
    }

    public void setSalleNom(String salleNom) {
        this.salleNom = salleNom;
    }

    public LocalDateTime getDateHeureDebut() {
        return dateHeureDebut;
    }

    public void setDateHeureDebut(LocalDateTime dateHeureDebut) {
        this.dateHeureDebut = dateHeureDebut;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }
    public Equipement getSalleEquipement() {
        return salleEquipement;
    }

    public void setSalleEquipement(Equipement salleEquipement) {
        this.salleEquipement = salleEquipement;
    }


    public static SeanceDTO fromEntity(Seance seance) {
        if (seance == null) {
            return null;
        }
        SeanceDTO dto = new SeanceDTO();
        dto.setId(seance.getId());
        dto.setDateHeureDebut(seance.getDateHeureDebut());
        dto.setTarif(seance.getTarif());

        if (seance.getFilm() != null) {
            dto.setFilmId(seance.getFilm().getId());
            dto.setFilmTitre(seance.getFilm().getTitre());
        }
        if (seance.getSalle() != null) {
            dto.setSalleId(seance.getSalle().getId());
            dto.setSalleNom(seance.getSalle().getNom());
            dto.setSalleEquipement(seance.getSalle().getEquipement());
        }
        return dto;
    }

    public Seance toEntity() {
        Seance seance = new Seance();
        seance.setId(this.id);
        seance.setDateHeureDebut(this.dateHeureDebut);
        seance.setTarif(this.tarif);

        if (this.filmId != null) {
            Film film = new Film();
            film.setId(this.filmId);
            seance.setFilm(film);
        }
        if (this.salleId != null) {
            Salle salle = new Salle();
            salle.setId(this.salleId);
            seance.setSalle(salle);
        }
        return seance;
    }
}
