package com.example.cinema.dto;

import com.example.cinema.enums.Genre;
import com.example.cinema.enums.StatutFilm;
import com.example.cinema.model.Film;

import java.util.Date;

public class FilmDTO {

    private Long id;
    private String titre;
    private String courtSynopsis;
    private int duree;
    private Genre genre;
    private Date dateDeSortie;
    private String image;
    private StatutFilm statut;

    public FilmDTO() {
    }

    public FilmDTO(Long id, String titre, String courtSynopsis, int duree, Genre genre, Date dateDeSortie, String image, StatutFilm statut) {
        this.id = id;
        this.titre = titre;
        this.courtSynopsis = courtSynopsis;
        this.duree = duree;
        this.genre = genre;
        this.dateDeSortie = dateDeSortie;
        this.image = image;
        this.statut = statut;
    }

    public Long getId() {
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

    public int getDuree() {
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public StatutFilm getStatut() {
        return statut;
    }

    public void setStatut(StatutFilm statut) {
        this.statut = statut;
    }

    public static FilmDTO fromEntity(Film film) {
        if (film == null) {
            return null;
        }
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

    public Film toEntity() {
        Film film = new Film();
        film.setId(this.id);
        film.setTitre(this.titre);
        film.setCourtSynopsis(this.courtSynopsis);
        film.setDuree(this.duree);
        film.setGenre(this.genre);
        film.setDateDeSortie(this.dateDeSortie);
        film.setImage(this.image);
        film.setStatut(this.statut);
        return film;
    }
}