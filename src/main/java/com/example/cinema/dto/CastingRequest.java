package com.example.cinema.dto;

import com.example.cinema.enums.RoleCasting;

public class CastingRequest {
    private Long filmId;
    private String nomPersonnage;
    private RoleCasting role;

    public Long getFilmId() {
        return filmId;
    }

    public void setFilmId(Long filmId) {
        this.filmId = filmId;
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
}
