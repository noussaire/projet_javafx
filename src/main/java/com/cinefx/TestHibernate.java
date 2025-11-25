package com.cinefx;

import com.cinefx.dao.*;
import com.cinefx.models.*;
import com.cinefx.util.HibernateUtil;

import java.time.LocalDateTime;

public class TestHibernate {
    public static void main(String[] args) {
        System.out.println("🔄 Test de Hibernate avec MySQL...\n");
        
        try {
            FilmDAO filmDAO = new FilmDAO();
            SalleDAO salleDAO = new SalleDAO();
            TarifDAO tarifDAO = new TarifDAO();
            SeanceDAO seanceDAO = new SeanceDAO();
            ReservationDAO reservationDAO = new ReservationDAO();
            
            System.out.println("=== TEST 1 : Créer des films ===");
            Film film1 = new Film("Avatar 2", "Science-Fiction", 192);
            Film film2 = new Film("Le Parrain", "Drame", 175);
            filmDAO.creer(film1);
            filmDAO.creer(film2);
            System.out.println();
            
            System.out.println("=== TEST 2 : Lire tous les films ===");
            for (Film film : filmDAO.lireTous()) {
                System.out.println(film);
            }
            System.out.println();
            
            System.out.println("=== TEST 3 : Créer des salles ===");
            Salle salle1 = new Salle("Salle 1", 100);
            Salle salle2 = new Salle("Salle IMAX", 150);
            salleDAO.creer(salle1);
            salleDAO.creer(salle2);
            System.out.println();
            
            System.out.println("=== TEST 4 : Créer des tarifs ===");
            Tarif tarif1 = new Tarif("Plein tarif", 10.50);
            Tarif tarif2 = new Tarif("Étudiant", 7.50);
            tarifDAO.creer(tarif1);
            tarifDAO.creer(tarif2);
            System.out.println();
            
            System.out.println("=== TEST 5 : Créer une séance ===");
            Seance seance1 = new Seance(
                film1,
                salle1,
                LocalDateTime.of(2025, 1, 15, 20, 0),
                tarif1
            );
            seanceDAO.creer(seance1);
            System.out.println();
            
            System.out.println("=== TEST 6 : Créer une réservation ===");
            Reservation reservation1 = new Reservation(seance1, "Jean Dupont", 3);
            reservationDAO.creer(reservation1);
            
            seance1.ajouterReservations(3);
            seanceDAO.mettreAJour(seance1);
            System.out.println();
            
            System.out.println("=== TEST 7 : Toutes les réservations ===");
            for (Reservation reservation : reservationDAO.lireTous()) {
                System.out.println(reservation);
            }
            System.out.println();
            
            System.out.println("🎉 Tous les tests réussis !");
        } catch (Exception e) {
            System.err.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
