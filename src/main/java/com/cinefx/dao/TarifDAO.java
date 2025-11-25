package com.cinefx.dao;

import com.cinefx.models.Tarif;
import com.cinefx.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour gérer les opérations CRUD sur Tarif
 */
public class TarifDAO {
    public Tarif creer(Tarif tarif) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(tarif);
            transaction.commit();
            System.out.println("✅ Tarif créé : " + tarif.getLibelle());
            return tarif;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la création du tarif : " + e.getMessage());
            return null;
        }
    }

    public Tarif lire(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Tarif.class, id);
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture du tarif : " + e.getMessage());
            return null;
        }
    }

    public List<Tarif> lireTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Tarif> query = session.createQuery("FROM Tarif", Tarif.class);
            return query.list();
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la lecture des tarifs : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void mettreAJour(Tarif tarif) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(tarif);
            transaction.commit();
            System.out.println("✅ Tarif mis à jour : " + tarif.getLibelle());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la mise à jour du tarif : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Tarif tarif = session.get(Tarif.class, id);
            if (tarif != null) {
                session.remove(tarif);
                System.out.println("✅ Tarif supprimé : " + tarif.getLibelle());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("❌ Erreur lors de la suppression du tarif : " + e.getMessage());
        }
    }
}
