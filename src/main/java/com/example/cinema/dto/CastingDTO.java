package com.example.cinema.dto;

import com.example.cinema.enums.RoleCasting;
import com.example.cinema.model.Casting;
import com.example.cinema.model.Film;

public class CastingDTO {

    private Long id;
    private Long filmId;
    private String filmTitre;
    private String nomPersonnage;
    private RoleCasting role;

    public CastingDTO() {
    }

    public CastingDTO(Long id, Long filmId, String filmTitre, String nomPersonnage, RoleCasting role) {
        this.id = id;
        this.filmId = filmId;
        this.filmTitre = filmTitre;
        this.nomPersonnage = nomPersonnage;
        this.role = role;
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

    public String getNomPersonnage() {
        return nomPersonnage;
    }

    public void setNomPersonnage(String nomPersonnage) {
        this.nomPersonnage = nomPersonnage;
    }

    public RoleCasting getRole() {
        return role;
    }

    public void setRole(RoleCasting role) {
        this.role = role;
    }

    public static CastingDTO fromEntity(Casting casting) {
        if (casting == null) {
            return null;
        }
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

    public Casting toEntity() {
        Casting casting = new Casting();
        casting.setId(this.id);
        casting.setNomPersonnage(this.nomPersonnage);
        casting.setRole(this.role);

        if (this.filmId != null) {
            Film film = new Film();
            film.setId(this.filmId);
            casting.setFilm(film);
        }
        return casting;
    }
}