package com.cinefx.dao;

import com.cinefx.models.Film;
import com.cinefx.models.Seance;
import com.cinefx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour gérer les opérations CRUD sur Seance
 */
public class SeanceDAO {
    public Seance creer(Seance seance) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(seance);
            transaction.commit();
            System.out.println("✅ Séance créée : " + seance.getFilm().getTitre());
            return seance;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la création de la séance : " + e.getMessage());
            return null;
        }
    }

    public Seance lire(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Seance.class, id);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture de la séance : " + e.getMessage());
            return null;
        }
    }

    public List<Seance> lireTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Seance> query = session.createQuery("FROM Seance", Seance.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture des séances : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void mettreAJour(Seance seance) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(seance);
            transaction.commit();
            System.out.println("✅ Séance mise à jour");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la mise à jour de la séance : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Seance seance = session.get(Seance.class, id);
            if (seance != null) {
                session.remove(seance);
                System.out.println("✅ Séance supprimée");
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la suppression de la séance : " + e.getMessage());
        }
    }

    public List<Seance> rechercherParFilm(Film film) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Seance> query = session.createQuery("FROM Seance WHERE film.id = :filmId", Seance.class);
            query.setParameter("filmId", film.getId());
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Seance> rechercherParDate(LocalDateTime date) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Seance> query = session.createQuery("FROM Seance WHERE DATE(dateHeure) = DATE(:date)", Seance.class);
            query.setParameter("date", date);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
