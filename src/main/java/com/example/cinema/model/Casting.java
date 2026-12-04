package com.example.cinema.model;

import com.example.cinema.enums.RoleCasting;
import jakarta.persistence.*;

@Entity
@Table(name="casting")
public class Casting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "film_id")
    private Film film;
    private String nomPersonnage;
    @Enumerated(EnumType.STRING)
    private RoleCasting role;

    public void setFilm(Film film) {
        this.film = film;
    }

    public Casting() {}
    public Casting(Long Id, Film film, String nomPersonnage, RoleCasting role) {
        this.id = Id;
        this.nomPersonnage = nomPersonnage;
        this.role = role;
        this.film = film;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Film getFilm(){return film;}
    public String getNomPersonnage(){return nomPersonnage;}
    public void setNomPersonnage(String nomPersonnage){this.nomPersonnage = nomPersonnage;}
    public RoleCasting getRole(){return role;}
    public void setRole(RoleCasting role){this.role = role;}

}
