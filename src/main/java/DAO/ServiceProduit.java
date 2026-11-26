package DAO;

import java.util.List;
import entities.Categorie;
import jakarta.persistence.TypedQuery;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import entities.Produit;

/**
 * Implémentation JPA de IServiceProduit.
 *
 * Chaque méthode crée un EntityManager, fait son opération,
 * puis ferme l'EntityManager.
 *
 * AVANT (JDBC) :  PreparedStatement ps = cnx.prepareStatement("SELECT ...");
 * MAINTENANT (JPA) : em.find(Produit.class, id)  ou  JPQL query
 */
public class ServiceProduit implements IServiceProduit {

    // ✅ Factory partagée (singleton)
    private EntityManagerFactory emf;

    public ServiceProduit() {
        emf = SingletonConnection.getInstance();
    }

    // ─────────────────────────────────────────────────────────
    //  AJOUTER un produit
    // ─────────────────────────────────────────────────────────
    @Override
    public void addProduct(Produit p) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (p.getCategorie() != null) {
                p.setCategorie(em.find(Categorie.class, p.getCategorie().getId()));
            }
            em.persist(p);              // ✅ persist() = INSERT en JPA
            em.getTransaction().commit();
            System.out.println("✅ Produit ajouté : " + p);
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    //  SUPPRIMER un produit par id
    // ─────────────────────────────────────────────────────────
    @Override
    public void deleteProduct(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Produit p = em.find(Produit.class, id);  // ✅ find() = SELECT par clé primaire
            if (p != null) {
                em.remove(p);                         // ✅ remove() = DELETE
            }
            em.getTransaction().commit();
            System.out.println("✅ Produit supprimé (id=" + id + ")");
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    //  MODIFIER un produit
    // ─────────────────────────────────────────────────────────
    @Override
    public void updateProduct(int id, Produit p) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // ✅ On récupère le produit existant depuis la base
            Produit existing = em.find(Produit.class, id);
            if (existing != null) {
                // ✅ On modifie ses champs — JPA détecte les changements (dirty checking)
                existing.setNom(p.getNom());
                existing.setPrix(p.getPrix());
                existing.setQuantite(p.getQuantite());
                if (p.getCategorie() != null) {
                    existing.setCategorie(em.find(Categorie.class, p.getCategorie().getId()));
                } else {
                    existing.setCategorie(null);
                }
                // Pas besoin d'appeler merge() ou update() explicitement !
            }
            em.getTransaction().commit();
            System.out.println("✅ Produit modifié (id=" + id + ")");
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    //  TROUVER un produit par id
    // ─────────────────────────────────────────────────────────
    @Override
    public Produit getProduct(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            // ✅ find() retourne null si l'id n'existe pas
            return em.find(Produit.class, id);
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    //  LISTER tous les produits
    // ─────────────────────────────────────────────────────────
    @Override
    public List<Produit> getAllProducts() {
        EntityManager em = emf.createEntityManager();
        try {
            // ✅ JPQL : "Produit" = nom de la classe Java (pas de la table SQL)
            return em.createQuery("SELECT p FROM Produit p", Produit.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    //  RECHERCHER par mot-clé (sur le nom)
    // ─────────────────────────────────────────────────────────
    @Override
    public List<Produit> getProductsByMC(String mc) {
        EntityManager em = emf.createEntityManager();
        try {
            // ✅ JPQL avec paramètre nommé :mc
            return em.createQuery(
                    "SELECT p FROM Produit p WHERE p.nom LIKE :mc", Produit.class)
                    .setParameter("mc", "%" + mc + "%")  // ✅ Équivalent du LIKE %mc%
                    .getResultList();
        } finally {
            em.close();
        }
    }
   
    @Override
    public List<Categorie> getAllCategories() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c ORDER BY c.nom", Categorie.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }
    @Override
    public List<Produit> searchProducts(String mc, Integer idCategorie) {
        EntityManager em = emf.createEntityManager();
        try {
            StringBuilder jpql = new StringBuilder("SELECT p FROM Produit p WHERE 1=1");
            if (mc != null && !mc.trim().isEmpty()) {
                jpql.append(" AND p.nom LIKE :mc");
            }
            if (idCategorie != null) {
                jpql.append(" AND p.categorie.id = :idCat");
            }

            TypedQuery<Produit> q = em.createQuery(jpql.toString(), Produit.class);
            if (mc != null && !mc.trim().isEmpty()) {
                q.setParameter("mc", "%" + mc.trim() + "%");
            }
            if (idCategorie != null) {
                q.setParameter("idCat", idCategorie);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }
    @Override
    public Categorie getCategorie(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Categorie.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public void addCategorie(Categorie c) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void updateCategorie(int id, String nom) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Categorie c = em.find(Categorie.class, id);
            if (c != null) {
                c.setNom(nom);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteCategorie(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Les produits de cette catégorie deviennent "sans catégorie"
            em.createQuery("UPDATE Produit p SET p.categorie = null WHERE p.categorie.id = :id")
              .setParameter("id", id)
              .executeUpdate();
            Categorie c = em.find(Categorie.class, id);
            if (c != null) {
                em.remove(c);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}