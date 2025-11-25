package com.cinefx.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.cinefx.models.Reservation;
import com.cinefx.models.Seance;

/**
 * Service pour gérer les réservations
 */
public class GestionReservations {
    private List<Reservation> reservations;
    private int prochainId;
    
    public GestionReservations() {
        this.reservations = new ArrayList<>();
        this.prochainId = 1;
    }
    
    /**
     * Créer une nouvelle réservation
     */
    public Reservation creerReservation(Seance seance, String clientNom, int nbPlaces) {
        // Règle 1 : Vérifier que la séance existe
        if (seance == null) {
            System.out.println("❌ Séance invalide");
            return null;
        }
        
        // Règle 2 : Vérifier qu'il y a assez de places disponibles
        if (seance.getPlacesDisponibles() < nbPlaces) {
            System.out.println("❌ Pas assez de places disponibles !");
            System.out.println("   Places demandées : " + nbPlaces);
            System.out.println("   Places disponibles : " + seance.getPlacesDisponibles());
            return null;
        }
        
        // Règle 3 : Vérifier que nbPlaces > 0
        if (nbPlaces <= 0) {
            System.out.println("❌ Nombre de places invalide");
            return null;
        }
        
        // Créer la réservation
        Reservation reservation = new Reservation(seance, clientNom, nbPlaces);
        reservations.add(reservation);
        
        // Mettre à jour le nombre de places réservées dans la séance
        seance.ajouterReservations(nbPlaces);
        
        System.out.println("✅ Réservation créée pour " + clientNom);
        System.out.println("   " + nbPlaces + " place(s) - Total : " + reservation.getPrixTotal() + "€");
        
        return reservation;
    }
    
    /**
     * Annuler une réservation
     */
    public boolean annulerReservation(int id) {
        Reservation reservation = rechercherReservationParId(id);
        
        if (reservation == null) {
            System.out.println("❌ Réservation non trouvée");
            return false;
        }
        
        // Règle 4 : Vérifier que la séance n'a pas encore commencé
        if (LocalDateTime.now().isAfter(reservation.getSeance().getDateHeure())) {
            System.out.println("❌ Impossible d'annuler : la séance a déjà commencé !");
            return false;
        }
        
        // Libérer les places dans la séance
        Seance seance = reservation.getSeance();
        seance.ajouterReservations(-reservation.getNbPlaces());
        
        // Supprimer la réservation
        reservations.remove(reservation);
        
        System.out.println("✅ Réservation annulée pour " + reservation.getClientNom());
        System.out.println("   " + reservation.getNbPlaces() + " place(s) libérée(s)");
        
        return true;
    }
    
    /**
     * Rechercher une réservation par ID
     */
    public Reservation rechercherReservationParId(int id) {
        for (Reservation reservation : reservations) {
            if (reservation.getId() == id) {
                return reservation;
            }
        }
        return null;
    }
    
    /**
     * Rechercher les réservations d'un client
     */
    public List<Reservation> rechercherReservationsParClient(String clientNom) {
        List<Reservation> resultats = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getClientNom().equalsIgnoreCase(clientNom)) {
                resultats.add(reservation);
            }
        }
        return resultats;
    }
    
    /**
     * Rechercher les réservations pour une séance
     */
    public List<Reservation> rechercherReservationsParSeance(Seance seance) {
        List<Reservation> resultats = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getSeance().getId() == seance.getId()) {
                resultats.add(reservation);
            }
        }
        return resultats;
    }
    
    /**
     * Obtenir toutes les réservations
     */
    public List<Reservation> obtenirToutesLesReservations() {
        return new ArrayList<>(reservations);
    }
    
    /**
     * Afficher toutes les réservations
     */
    public void afficherToutesLesReservations() {
        if (reservations.isEmpty()) {
            System.out.println("🎫 Aucune réservation.");
            return;
        }
        
        System.out.println("\n🎫 === RÉSERVATIONS ===");
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
        System.out.println();
    }
}
