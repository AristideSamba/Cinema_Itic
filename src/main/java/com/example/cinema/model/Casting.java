package com.example.cinema.model;

import com.example.cinema.enums.RoleCasting;
import jakarta.persistence.*;

@Entity
@Table(name="casting")
public class Casting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Film film;
    private String nomPersonnage;
    private RoleCasting role;

    public Casting() {}
    public Casting(Long filmId, Film film, String nomPersonnage, RoleCasting role) {
        this.id = filmId;
        this.nomPersonnage = nomPersonnage;
        this.role = role;
        this.film = film;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Film getFilm(){return film;}
    public void setFilm(){this.film = film;}
    public String getNomPersonnage(){return nomPersonnage;}
    public void setNomPersonnage(){this.nomPersonnage = nomPersonnage;}
    public RoleCasting getRole(){return role;}
    public void setRole(){this.role = role;}

}
