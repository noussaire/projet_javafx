package com.cinefx.dao;

import com.cinefx.models.Film;
import com.cinefx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour gérer les opérations CRUD sur Film
 */
public class FilmDAO {
    public Film creer(Film film) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(film);
            transaction.commit();
            System.out.println("✅ Film créé : " + film.getTitre());
            return film;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la création du film : " + e.getMessage());
            return null;
        }
    }

    public Film lire(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Film.class, id);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture du film : " + e.getMessage());
            return null;
        }
    }

    public List<Film> lireTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Film> query = session.createQuery("FROM Film", Film.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture des films : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void mettreAJour(Film film) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(film);
            transaction.commit();
            System.out.println("✅ Film mis à jour : " + film.getTitre());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la mise à jour du film : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Film film = session.get(Film.class, id);
            if (film != null) {
                session.remove(film);
                System.out.println("✅ Film supprimé : " + film.getTitre());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la suppression du film : " + e.getMessage());
        }
    }

    public List<Film> rechercherParTitre(String titre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Film> query = session.createQuery("FROM Film WHERE titre LIKE :titre", Film.class);
            query.setParameter("titre", "%" + titre + "%");
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Film> rechercherParGenre(String genre) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Film> query = session.createQuery("FROM Film WHERE genre = :genre", Film.class);
            query.setParameter("genre", genre);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
