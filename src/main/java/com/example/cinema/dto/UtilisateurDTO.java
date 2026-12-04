package com.example.cinema.dto;

import com.example.cinema.model.Utilisateur;

public class UtilisateurDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String mail;
    private String poste;

    public UtilisateurDTO() {
    }

    public UtilisateurDTO(Long id, String nom, String prenom, String mail, String poste) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.mail = mail;
        this.poste = poste;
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public static UtilisateurDTO fromEntity(Utilisateur utilisateur) {
        if (utilisateur == null) {
            return null;
        }
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setPrenom(utilisateur.getPrenom());
        dto.setMail(utilisateur.getMail());
        dto.setPoste(utilisateur.getPoste());
        return dto;
    }

    public Utilisateur toEntity() {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId(this.id);
        utilisateur.setNom(this.nom);
        utilisateur.setPrenom(this.prenom);
        utilisateur.setMail(this.mail);
        utilisateur.setPoste(this.poste);
        return utilisateur;
    }
}