package com.example.cinema.model;


import com.example.cinema.enums.Equipement;
import jakarta.persistence.*;

@Entity
@Table(name = "Salles")
public class Salle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private int numeroSalle;
    @Enumerated(EnumType.STRING)
    private Equipement equipement;

    public Salle() {

    }

    public Salle(String nom, int numeroSalle, Equipement equipement) {
        this.nom = nom;
        this.numeroSalle = numeroSalle;
        this.equipement = equipement;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String toString() {
        return "Salle " + nom + " N" + numeroSalle + " Equipement" + equipement;
    }
}