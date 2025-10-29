package net.codejava;

import jakarta.persistence.*;
import java.util.List;

public class BooksManager {
    public static void main(String[] args) {

        // Crée la connexion à la base via l’unité de persistance
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BookPU");
        EntityManager em = emf.createEntityManager();

        try {
            // --- CREATE (ajouter les livres) ---
            em.getTransaction().begin();

            Book book1 = new Book("Java 17", "Majda Hakim", 70.0);
            Book book2 = new Book("Spring Boot Guide", "Fatime Ezzahra Khalil", 85.0);
            Book book3 = new Book("React for Beginners", "Imane Marzouke", 60.0);
            Book book4 = new Book("Machine Learning Basics", "Rania Saadani", 90.0);

            em.persist(book1);
            em.persist(book2);
            em.persist(book3);
            em.persist(book4);

            em.getTransaction().commit();
            System.out.println("✅ Livres ajoutés avec succès !");

            // --- UPDATE (ajouter 5 % aux livres dont le prix > 50) ---
            em.getTransaction().begin();
            Query qUpdate = em.createQuery(
                    "UPDATE Book b SET b.price = b.price * 1.05 WHERE b.price > :threshold"
            );
            qUpdate.setParameter("threshold", 50.0);
            int updated = qUpdate.executeUpdate();
            em.getTransaction().commit();

            System.out.println("✅ Prix mis à jour pour " + updated + " livre(s) (hausse de 5 %).");

            // --- READ ALL (Lister tous les livres) ---
            System.out.println("\n📚 Liste des livres dans la base :");
            List<Book> books = em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
            for (Book b : books) {
                System.out.println(b);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}
