package com.cinefx;

import java.time.LocalDateTime;

import com.cinefx.dao.ReservationDAO;
import com.cinefx.models.Film;
import com.cinefx.models.Salle;
import com.cinefx.models.Seance;
import com.cinefx.models.Tarif;
import com.cinefx.services.GestionFilms;
import com.cinefx.services.GestionRecettes;
import com.cinefx.services.GestionReservations;
import com.cinefx.services.GestionSeances;

public class Main {
    public static void main(String[] args) {
        System.out.println("🎬 === SYSTÈME DE GESTION CINÉMA CineFX ===\n");
        
        // Créer les services
        GestionFilms gestionFilms = new GestionFilms();
        GestionSeances gestionSeances = new GestionSeances();
        GestionReservations gestionReservations = new GestionReservations();
ReservationDAO reservationDAO = new ReservationDAO();
GestionRecettes gestionRecettes = new GestionRecettes(gestionReservations, reservationDAO);
        
        // === ÉTAPE 1 : Ajouter des films ===
        System.out.println("📽️ ÉTAPE 1 : Ajout des films");
        Film avatar = gestionFilms.ajouterFilm("Avatar 2", "Science-Fiction", 192);
        Film parrain = gestionFilms.ajouterFilm("Le Parrain", "Drame", 175);
        Film inception = gestionFilms.ajouterFilm("Inception", "Science-Fiction", 148);
        gestionFilms.afficherTousLesFilms();
        
        // === ÉTAPE 2 : Créer des salles ===
        System.out.println("🏢 ÉTAPE 2 : Création des salles");
        Salle salle1 = new Salle("Salle 1", 100);
        Salle salle2 = new Salle("Salle IMAX", 150);
        System.out.println("✅ " + salle1);
        System.out.println("✅ " + salle2);
        System.out.println();
        
        // === ÉTAPE 3 : Créer des tarifs ===
        System.out.println("💳 ÉTAPE 3 : Création des tarifs");
        Tarif tarifPlein = new Tarif("Plein tarif", 10.50);
        Tarif tarifEtudiant = new Tarif("Étudiant", 7.50);
        System.out.println("✅ " + tarifPlein);
        System.out.println("✅ " + tarifEtudiant);
        System.out.println();
        
        // === ÉTAPE 4 : Programmer des séances ===
        System.out.println("🎬 ÉTAPE 4 : Programmation des séances");
        Seance seance1 = gestionSeances.programmerSeance(
            avatar, salle1, LocalDateTime.of(2025, 1, 15, 20, 0), tarifPlein
        );
        Seance seance2 = gestionSeances.programmerSeance(
            parrain, salle2, LocalDateTime.of(2025, 1, 15, 21, 0), tarifEtudiant
        );
        Seance seance3 = gestionSeances.programmerSeance(
            avatar, salle1, LocalDateTime.of(2025, 1, 15, 23, 30), tarifPlein
        );
        gestionSeances.afficherToutesLesSeances();
        
        // === ÉTAPE 5 : Créer des réservations ===
        System.out.println("🎫 ÉTAPE 5 : Création des réservations");
        gestionReservations.creerReservation(seance1, "Jean Dupont", 3);
        gestionReservations.creerReservation(seance1, "Marie Martin", 2);
        gestionReservations.creerReservation(seance2, "Pierre Durand", 5);
        gestionReservations.afficherToutesLesReservations();
        
        // === ÉTAPE 6 : Tester les règles de gestion ===
        System.out.println("⚠️ ÉTAPE 6 : Test des règles de gestion");
        System.out.println("\nTest 1 : Réserver plus de places que disponible");
        gestionReservations.creerReservation(seance1, "Test Client", 200);
        
        System.out.println("\nTest 2 : Programmer dans une salle occupée");
        gestionSeances.programmerSeance(
            inception, salle1, LocalDateTime.of(2025, 1, 15, 20, 30), tarifPlein
        );
        
        // === ÉTAPE 7 : Calculer les recettes ===
        System.out.println("\n💰 ÉTAPE 7 : Calcul des recettes");
        System.out.printf("Recettes séance 1 : %.2f€%n", gestionRecettes.calculerRecettesSeance(seance1));
        System.out.printf("Recettes totales : %.2f€%n", gestionRecettes.calculerRecettesTotales());
        gestionRecettes.afficherRapportRecettesParFilm(gestionSeances.obtenirToutesLesSeances());
        
        // === ÉTAPE 8 : Recherche ===
        System.out.println("🔍 ÉTAPE 8 : Recherche de films");
        System.out.println("Films de Science-Fiction :");
        for (Film film : gestionFilms.rechercherFilmParGenre("Science-Fiction")) {
            System.out.println("   - " + film.getTitre());
        }
        
        System.out.println("\n✅ Test complet terminé !");
    }
}
