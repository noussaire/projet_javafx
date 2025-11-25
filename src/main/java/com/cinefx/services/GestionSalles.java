package com.cinefx.services;

import java.util.ArrayList;
import java.util.List;

import com.cinefx.models.Salle;

/**
 * Service pour gérer les salles
 */
public class GestionSalles {
    private List<Salle> salles;
    private int prochainId;
    
    public GestionSalles() {
        this.salles = new ArrayList<>();
        this.prochainId = 1;
    }
    
    /**
     * Ajouter une nouvelle salle
     */
    public Salle ajouterSalle(String nom, int capacite) {
        Salle salle = new Salle(nom, capacite);
        salles.add(salle);
        System.out.println("✅ Salle ajoutée : " + nom);
        return salle;
    }
    
    /**
     * Supprimer une salle
     */
    public boolean supprimerSalle(int id) {
        Salle salle = rechercherSalleParId(id);
        if (salle != null) {
            salles.remove(salle);
            System.out.println("✅ Salle supprimée : " + salle.getNom());
            return true;
        }
        return false;
    }
    
    /**
     * Rechercher une salle par ID
     */
    public Salle rechercherSalleParId(int id) {
        for (Salle salle : salles) {
            if (salle.getId() == id) {
                return salle;
            }
        }
        return null;
    }
    
    /**
     * Obtenir toutes les salles
     */
    public List<Salle> obtenirToutesLesSalles() {
        return new ArrayList<>(salles);
    }
    
    /**
     * Afficher toutes les salles
     */
    public void afficherToutesLesSalles() {
        if (salles.isEmpty()) {
            System.out.println("🏢 Aucune salle disponible.");
            return;
        }
        
        System.out.println("\n🏢 === LISTE DES SALLES ===");
        for (Salle salle : salles) {
            System.out.println(salle);
        }
        System.out.println();
    }
}
