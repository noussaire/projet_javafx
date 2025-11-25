package com.cinefx.dao;

import com.cinefx.models.Reservation;
import com.cinefx.models.Seance;
import com.cinefx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour gérer les opérations CRUD sur Reservation
 */
public class ReservationDAO {
    public Reservation creer(Reservation reservation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(reservation);
            transaction.commit();
            System.out.println("✅ Réservation créée : " + reservation.getClientNom());
            return reservation;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la création de la réservation : " + e.getMessage());
            return null;
        }
    }

    public Reservation lire(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Reservation.class, id);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture de la réservation : " + e.getMessage());
            return null;
        }
    }

    public List<Reservation> lireTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Reservation> query = session.createQuery("FROM Reservation", Reservation.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture des réservations : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void mettreAJour(Reservation reservation) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(reservation);
            transaction.commit();
            System.out.println("✅ Réservation mise à jour : " + reservation.getClientNom());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la mise à jour de la réservation : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Reservation reservation = session.get(Reservation.class, id);
            if (reservation != null) {
                session.remove(reservation);
                System.out.println("✅ Réservation supprimée : " + reservation.getClientNom());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la suppression de la réservation : " + e.getMessage());
        }
    }

    public List<Reservation> rechercherParClient(String clientNom) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Reservation> query = session.createQuery("FROM Reservation WHERE clientNom LIKE :nom", Reservation.class);
            query.setParameter("nom", "%" + clientNom + "%");
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Reservation> rechercherParSeance(Seance seance) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Reservation> query = session.createQuery("FROM Reservation WHERE seance.id = :seanceId", Reservation.class);
            query.setParameter("seanceId", seance.getId());
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la recherche : " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
