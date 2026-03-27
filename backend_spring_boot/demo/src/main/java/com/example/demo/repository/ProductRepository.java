package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Interface Repository pour l'entité Product.
 * 
 * Spring Data JPA fournit automatiquement une implémentation de cette interface
 * avec les méthodes CRUD de base (save, findById, findAll, deleteById, etc.)
 * 
 * JpaRepository<Product, Long> fournit:
 * - Opérations CRUD complètes
 * - Pagination et tri
 * - Méthodes de requête personnalisées par nom de méthode
 * 
 * @Repository - Annotation optionnelle mais recommandée pour la clarté
 *               Indique que cette interface est un composant Spring de type Repository
 * 
 * @param <Product>  Le type d'entité géré par ce repository
 * @param <Long>     Le type de la clé primaire de l'entité
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Méthode de requête personnalisée par nom (Spring Data JPA).
     * Trouve un produit par son nom exact.
     * 
     * Spring génère automatiquement la requête SQL correspondante:
     * SELECT * FROM products WHERE name = ?1
     * 
     * @param name Le nom du produit à rechercher
     * @return Optional contenant le produit si trouvé, vide sinon
     */
    Optional<Product> findByName(String name);

    /**
     * Vérifie si un produit avec le nom donné existe dans la base de données.
     * 
     * @param name Le nom du produit à vérifier
     * @return true si un produit avec ce nom existe, false sinon
     */
    boolean existsByName(String name);
}
