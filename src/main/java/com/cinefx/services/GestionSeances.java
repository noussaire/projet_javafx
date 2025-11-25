package com.cinefx.services;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.cinefx.models.Film;
import com.cinefx.models.Salle;
import com.cinefx.models.Seance;
import com.cinefx.models.Tarif;

/**
 * Service pour gérer les séances du cinéma
 */
public class GestionSeances {
    private List<Seance> seances;
    private int prochainId;
    
    public GestionSeances() {
        this.seances = new ArrayList<>();
        this.prochainId = 1;
    }
    
    /**
     * Programmer une nouvelle séance
     */
    public Seance programmerSeance(Film film, Salle salle, LocalDateTime dateHeure, Tarif tarif) {
        // Vérifier si la salle est libre à cette heure
        if (!verifierDisponibiliteSalle(salle, dateHeure, film.getDuree())) {
            System.out.println("❌ La salle " + salle.getNom() + " n'est pas disponible à cette heure !");
            return null;
        }
        
        Seance seance = new Seance(film, salle, dateHeure, tarif);
        seances.add(seance);
        System.out.println("✅ Séance programmée : " + film.getTitre() + " - " + dateHeure);
        return seance;
    }
    
    /**
     * Vérifier si une salle est libre à une heure donnée
     */
    private boolean verifierDisponibiliteSalle(Salle salle, LocalDateTime dateHeure, int dureeFilm) {
        LocalDateTime finFilm = dateHeure.plusMinutes(dureeFilm);
        
        for (Seance seance : seances) {
            if (seance.getSalle().getId() == salle.getId()) {
                LocalDateTime debutSeanceExistante = seance.getDateHeure();
                LocalDateTime finSeanceExistante = debutSeanceExistante.plusMinutes(seance.getFilm().getDuree());
                
                // Vérifier s'il y a chevauchement
                if (dateHeure.isBefore(finSeanceExistante) && finFilm.isAfter(debutSeanceExistante)) {
                    return false;  // Chevauchement détecté
                }
            }
        }
        return true;  // Salle disponible
    }
    
    /**
     * Annuler une séance
     */
    public boolean annulerSeance(int id) {
        Seance seance = rechercherSeanceParId(id);
        if (seance != null) {
            seances.remove(seance);
            System.out.println("✅ Séance annulée");
            return true;
        }
        System.out.println("❌ Séance non trouvée");
        return false;
    }
    
    /**
     * Rechercher une séance par ID
     */
    public Seance rechercherSeanceParId(int id) {
        for (Seance seance : seances) {
            if (seance.getId() == id) {
                return seance;
            }
        }
        return null;
    }
    
    /**
     * Rechercher des séances par film
     */
    public List<Seance> rechercherSeancesParFilm(Film film) {
        List<Seance> resultats = new ArrayList<>();
        for (Seance seance : seances) {
            if (seance.getFilm().getId() == film.getId()) {
                resultats.add(seance);
            }
        }
        return resultats;
    }
    
    /**
     * Rechercher des séances par date
     */
    public List<Seance> rechercherSeancesParDate(LocalDateTime date) {
        List<Seance> resultats = new ArrayList<>();
        for (Seance seance : seances) {
            if (seance.getDateHeure().toLocalDate().equals(date.toLocalDate())) {
                resultats.add(seance);
            }
        }
        return resultats;
    }
    
    /**
     * Obtenir toutes les séances
     */
    public List<Seance> obtenirToutesLesSeances() {
        return new ArrayList<>(seances);
    }
    
    /**
     * Afficher toutes les séances
     */
    public void afficherToutesLesSeances() {
        if (seances.isEmpty()) {
            System.out.println("🎬 Aucune séance programmée.");
            return;
        }
        
        System.out.println("\n🎬 === PLANNING DES SÉANCES ===");
        for (Seance seance : seances) {
            System.out.println(seance);
        }
        System.out.println();
    }
}
