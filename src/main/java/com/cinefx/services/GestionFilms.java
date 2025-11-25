package com.cinefx.services;

import java.util.ArrayList;
import java.util.List;

import com.cinefx.models.Film;

/**
 * Service pour gérer les films du cinéma
 */
public class GestionFilms {
    // Liste qui contient tous les films
    private List<Film> films;
    private int prochainId;  // Pour générer des IDs automatiquement
    
    public GestionFilms() {
        this.films = new ArrayList<>();
        this.prochainId = 1;
    }
    
    /**
     * Ajouter un nouveau film
     */
    public Film ajouterFilm(String titre, String genre, int duree) {
        Film film = new Film(titre, genre, duree);
        films.add(film);
        System.out.println("✅ Film ajouté : " + titre);
        return film;
    }
    
    /**
     * Supprimer un film par son ID
     */
    public boolean supprimerFilm(int id) {
        Film film = rechercherFilmParId(id);
        if (film != null) {
            films.remove(film);
            System.out.println("✅ Film supprimé : " + film.getTitre());
            return true;
        }
        System.out.println("❌ Film non trouvé (ID: " + id + ")");
        return false;
    }
    
    /**
     * Rechercher un film par son ID
     */
    public Film rechercherFilmParId(int id) {
        for (Film film : films) {
            if (film.getId() == id) {
                return film;
            }
        }
        return null;
    }
    
    /**
     * Rechercher des films par titre (recherche partielle)
     */
    public List<Film> rechercherFilmParTitre(String titre) {
        List<Film> resultats = new ArrayList<>();
        for (Film film : films) {
            if (film.getTitre().toLowerCase().contains(titre.toLowerCase())) {
                resultats.add(film);
            }
        }
        return resultats;
    }
    
    /**
     * Rechercher des films par genre
     */
    public List<Film> rechercherFilmParGenre(String genre) {
        List<Film> resultats = new ArrayList<>();
        for (Film film : films) {
            if (film.getGenre().equalsIgnoreCase(genre)) {
                resultats.add(film);
            }
        }
        return resultats;
    }
    
    /**
     * Obtenir tous les films
     */
    public List<Film> obtenirTousLesFilms() {
        return new ArrayList<>(films);  // Retourne une copie
    }
    
    /**
     * Afficher tous les films
     */
    public void afficherTousLesFilms() {
        if (films.isEmpty()) {
            System.out.println("📽️ Aucun film disponible.");
            return;
        }
        
        System.out.println("\n📽️ === LISTE DES FILMS ===");
        for (Film film : films) {
            System.out.println(film);
        }
        System.out.println();
    }
}
