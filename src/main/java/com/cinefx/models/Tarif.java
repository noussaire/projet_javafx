package com.cinefx.models;

import jakarta.persistence.*;

@Entity
@Table(name = "tarifs")
public class Tarif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(nullable = false, length = 100)
    private String libelle;
    
    @Column(nullable = false)
    private double prix;
    
    public Tarif() {}
    
    public Tarif(String libelle, double prix) {
        this.libelle = libelle;
        this.prix = prix;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getLibelle() {
        return libelle;
    }
    
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    public double getPrix() {
        return prix;
    }
    
    public void setPrix(double prix) {
        this.prix = prix;
    }
    
    @Override
    public String toString() {
        return "Tarif{" +
                "id=" + id +
                ", libelle='" + libelle + '\'' +
                ", prix=" + prix + "€" +
                '}';
    }
}
