package com.cinefx.dao;

import com.cinefx.models.Salle;
import com.cinefx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour gérer les opérations CRUD sur Salle
 */
public class SalleDAO {
    public Salle creer(Salle salle) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(salle);
            transaction.commit();
            System.out.println("✅ Salle créée : " + salle.getNom());
            return salle;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la création de la salle : " + e.getMessage());
            return null;
        }
    }

    public Salle lire(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Salle.class, id);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture de la salle : " + e.getMessage());
            return null;
        }
    }

    public List<Salle> lireTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Salle> query = session.createQuery("FROM Salle", Salle.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture des salles : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void mettreAJour(Salle salle) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(salle);
            transaction.commit();
            System.out.println("✅ Salle mise à jour : " + salle.getNom());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la mise à jour de la salle : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Salle salle = session.get(Salle.class, id);
            if (salle != null) {
                session.remove(salle);
                System.out.println("✅ Salle supprimée : " + salle.getNom());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la suppression de la salle : " + e.getMessage());
        }
    }
}
