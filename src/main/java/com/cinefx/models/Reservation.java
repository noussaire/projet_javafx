package com.cinefx.models;

import jakarta.persistence.*;

@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "seance_id", nullable = false)
    private Seance seance;
    
    @Column(nullable = false, length = 200)
    private String clientNom;
    
    @Column(nullable = false)
    private int nbPlaces;
    
    public Reservation() {}
    
    public Reservation(Seance seance, String clientNom, int nbPlaces) {
        this.seance = seance;
        this.clientNom = clientNom;
        this.nbPlaces = nbPlaces;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Seance getSeance() {
        return seance;
    }
    
    public void setSeance(Seance seance) {
        this.seance = seance;
    }
    
    public String getClientNom() {
        return clientNom;
    }
    
    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }
    
    public int getNbPlaces() {
        return nbPlaces;
    }
    
    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }
    
    public double getPrixTotal() {
        return seance.getTarif().getPrix() * nbPlaces;
    }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", client='" + clientNom + '\'' +
                ", seance=" + seance.getFilm().getTitre() +
                ", nbPlaces=" + nbPlaces +
                ", prixTotal=" + getPrixTotal() + "€" +
                '}';
    }
}
