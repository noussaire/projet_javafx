package com.cinefx.services;

import java.util.ArrayList;
import java.util.List;

import com.cinefx.models.Tarif;

/**
 * Service pour gérer les tarifs
 */
public class GestionTarifs {
    private List<Tarif> tarifs;
    private int prochainId;
    
    public GestionTarifs() {
        this.tarifs = new ArrayList<>();
        this.prochainId = 1;
    }
    
    /**
     * Ajouter un nouveau tarif
     */
    public Tarif ajouterTarif(String libelle, double prix) {
        Tarif tarif = new Tarif(libelle, prix);
        tarifs.add(tarif);
        System.out.println("✅ Tarif ajouté : " + libelle);
        return tarif;
    }
    
    /**
     * Supprimer un tarif
     */
    public boolean supprimerTarif(int id) {
        Tarif tarif = rechercherTarifParId(id);
        if (tarif != null) {
            tarifs.remove(tarif);
            System.out.println("✅ Tarif supprimé : " + tarif.getLibelle());
            return true;
        }
        return false;
    }
    
    /**
     * Rechercher un tarif par ID
     */
    public Tarif rechercherTarifParId(int id) {
        for (Tarif tarif : tarifs) {
            if (tarif.getId() == id) {
                return tarif;
            }
        }
        return null;
    }
    
    /**
     * Obtenir tous les tarifs
     */
    public List<Tarif> obtenirTousLesTarifs() {
        return new ArrayList<>(tarifs);
    }
    
    /**
     * Afficher tous les tarifs
     */
    public void afficherTousLesTarifs() {
        if (tarifs.isEmpty()) {
            System.out.println("💳 Aucun tarif disponible.");
            return;
        }
        
        System.out.println("\n💳 === LISTE DES TARIFS ===");
        for (Tarif tarif : tarifs) {
            System.out.println(tarif);
        }
        System.out.println();
    }
}
