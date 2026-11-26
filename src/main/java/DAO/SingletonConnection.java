package DAO;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Singleton qui crée et fournit l'EntityManagerFactory JPA.
 *
 * L'EntityManagerFactory est créé une seule fois (coûteux à créer)
 * puis réutilisé pour tout le cycle de vie de l'application.
 *
 * "cataloguePU" correspond au nom défini dans persistence.xml
 */
public class SingletonConnection {

    // ✅ Instance unique de l'EntityManagerFactory
    private static EntityManagerFactory emf;

    // Constructeur privé : personne ne peut instancier cette classe
    private SingletonConnection() {}

    /**
     * Retourne l'EntityManagerFactory (en le créant si nécessaire).
     */
    public static EntityManagerFactory getInstance() {
        if (emf == null || !emf.isOpen()) {
            // ✅ "cataloguePU" = nom de l'unité dans persistence.xml
            emf = Persistence.createEntityManagerFactory("cataloguePU");
            System.out.println("✅ EntityManagerFactory créé !");
        }
        return emf;
    }

    /**
     * À appeler à l'arrêt de l'application pour libérer les ressources.
     */
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("🔒 EntityManagerFactory fermé.");
        }
    }
}