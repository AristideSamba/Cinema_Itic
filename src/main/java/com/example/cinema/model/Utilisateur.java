package com.example.cinema.model;

import jakarta.persistence.*;

@Entity
@Table(name="utilisateurs")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String mail;
    private String poste;

    public Utilisateur(){}
    public Utilisateur(String nom, String prenom, String mail, String poste) {
        this.nom = nom;
        this.prenom = prenom;
        this.mail = mail;
        this.poste = poste;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getNom() {return nom;}
    public void setNom(String nom) {this.nom = nom;}
    public String getPrenom() {return prenom;}
    public void setPrenom(String prenom) {this.prenom = prenom;}
    public String getMail() {return mail;}
    public void setMail(String mail) {this.mail = mail;}
    public String getPoste() {return poste;}
    public void setPoste(String poste) {this.poste = poste;}

}
