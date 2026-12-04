package com.example.cinema.model;
import com.example.cinema.enums.Genre;
import com.example.cinema.enums.StatutFilm;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Films")
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String courtSynopsis;
    private int duree;
    @Enumerated(EnumType.STRING)
    private Genre genre;
    private Date dateDeSortie;
    private String image;
    private StatutFilm statut;


    public Film(){

    }
    public Film(Long id ,String titre, String courtSynopsis, int duree,  Genre genre, Date dateDeSortie, String image, StatutFilm statut) {
        this.titre = titre;
        this.courtSynopsis = courtSynopsis;
        this.duree = duree;
        this.genre = genre;
        this.dateDeSortie = dateDeSortie;
        this.image = image;
        this.statut = statut;

    }

    public  Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public String getCourtSynopsis() {
        return courtSynopsis;
    }
    public void setCourtSynopsis(String courtSynopsis) {
        this.courtSynopsis = courtSynopsis;
    }
    public  int getDuree() {
        return duree;
    }
    public void setDuree(int duree) {
        this.duree = duree;
    }
    public Genre getGenre() {
        return genre;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    public Date getDateDeSortie() {
        return dateDeSortie;
    }
    public void setDateDeSortie(Date dateDeSortie) {
        this.dateDeSortie = dateDeSortie;
    }
    public  String getImage() {
        return image;
    }
    public  void setImage(String image) {
        this.image = image;
    }

    public StatutFilm getStatut() {
        return statut;
    }
    public void setStatut(StatutFilm statut){
        this.statut=statut;
    }

    @Override
    public String toString() {
        return "Film \n" +
                "titre= " + titre +
                ", courtSynopsis= " + courtSynopsis +
                ", dateSortie= " + dateDeSortie +
                ", genre= " + genre +
                ", duree=" + duree ;
    }

}
