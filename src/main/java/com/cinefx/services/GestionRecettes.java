package com.cinefx.services;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.cinefx.dao.ReservationDAO;
import com.cinefx.models.Film;
import com.cinefx.models.Reservation;
import com.cinefx.models.Seance;

/**
 * Service pour calculer les recettes
 */
public class GestionRecettes {
    private GestionReservations gestionReservations;
    private ReservationDAO reservationDAO;
    
    public GestionRecettes(GestionReservations gestionReservations, ReservationDAO reservationDAO) {
        this.gestionReservations = gestionReservations;
        this.reservationDAO = reservationDAO;
    }
    
    /**
     * Calculer les recettes pour une séance
     */
    public double calculerRecettesSeance(Seance seance) {
        double total = 0.0;
        // Utiliser le DAO pour récupérer toutes les réservations de cette séance depuis la base
        List<Reservation> reservations = reservationDAO.rechercherParSeance(seance);
        
        for (Reservation reservation : reservations) {
            total += reservation.getPrixTotal();
        }
        
        return total;
    }
    
    /**
     * Calculer les recettes pour un film (toutes séances confondues)
     */
    public double calculerRecettesFilm(Film film, List<Seance> seances) {
        double total = 0.0;
        
        for (Seance seance : seances) {
            if (seance.getFilm().getId() == film.getId()) {
                total += calculerRecettesSeance(seance);
            }
        }
        
        return total;
    }
    
    /**
     * Calculer les recettes totales
     */
    public double calculerRecettesTotales() {
        double total = 0.0;
        // Toutes les réservations existantes (base de données)
        List<Reservation> reservations = reservationDAO.lireTous();
        
        for (Reservation reservation : reservations) {
            total += reservation.getPrixTotal();
        }
        
        return total;
    }
    
    /**
     * Calculer les recettes par période
     */
    public double calculerRecettesPeriode(LocalDateTime debut, LocalDateTime fin) {
        double total = 0.0;
        List<Reservation> reservations = reservationDAO.lireTous();
        
        for (Reservation reservation : reservations) {
            LocalDateTime dateSeance = reservation.getSeance().getDateHeure();
            if (dateSeance.isAfter(debut) && dateSeance.isBefore(fin)) {
                total += reservation.getPrixTotal();
            }
        }
        
        return total;
    }
    
    /**
     * Générer un rapport des recettes par film
     */
    public void afficherRapportRecettesParFilm(List<Seance> seances) {
        Map<String, Double> recettesParFilm = new HashMap<>();
        
        for (Seance seance : seances) {
            String titreFilm = seance.getFilm().getTitre();
            double recettes = calculerRecettesSeance(seance);
            
            recettesParFilm.put(titreFilm, recettesParFilm.getOrDefault(titreFilm, 0.0) + recettes);
        }
        
        System.out.println("\n💰 === RAPPORT DES RECETTES PAR FILM ===");
        for (Map.Entry<String, Double> entry : recettesParFilm.entrySet()) {
            System.out.printf("   %s : %.2f€%n", entry.getKey(), entry.getValue());
        }
        System.out.printf("\n   TOTAL : %.2f€%n", calculerRecettesTotales());
        System.out.println();
    }
}
