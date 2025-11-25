package com.cinefx.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "seances")
public class Seance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;
    
    @ManyToOne
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;
    
    @Column(nullable = false)
    private LocalDateTime dateHeure;
    
    @ManyToOne
    @JoinColumn(name = "tarif_id", nullable = false)
    private Tarif tarif;
    
    @Column
    private int nbPlacesReservees;
    
    public Seance() {}
    
    public Seance(Film film, Salle salle, LocalDateTime dateHeure, Tarif tarif) {
        this.film = film;
        this.salle = salle;
        this.dateHeure = dateHeure;
        this.tarif = tarif;
        this.nbPlacesReservees = 0;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Film getFilm() {
        return film;
    }
    
    public void setFilm(Film film) {
        this.film = film;
    }
    
    public Salle getSalle() {
        return salle;
    }
    
    public void setSalle(Salle salle) {
        this.salle = salle;
    }
    
    public LocalDateTime getDateHeure() {
        return dateHeure;
    }
    
    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }
    
    public Tarif getTarif() {
        return tarif;
    }
    
    public void setTarif(Tarif tarif) {
        this.tarif = tarif;
    }
    
    public int getNbPlacesReservees() {
        return nbPlacesReservees;
    }
    
    public void setNbPlacesReservees(int nbPlacesReservees) {
        this.nbPlacesReservees = nbPlacesReservees;
    }
    
    public int getPlacesDisponibles() {
        return salle.getCapacite() - nbPlacesReservees;
    }
    
    public void ajouterReservations(int nbPlaces) {
        this.nbPlacesReservees += nbPlaces;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Seance{" +
                "id=" + id +
                ", film=" + film.getTitre() +
                ", salle=" + salle.getNom() +
                ", dateHeure=" + dateHeure.format(formatter) +
                ", tarif=" + tarif.getLibelle() +
                ", places=" + nbPlacesReservees + "/" + salle.getCapacite() +
                '}';
    }
}
