package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service contenant la logique métier pour les opérations sur les produits.
 * 
 * Cette classe fait le lien entre le contrôleur (API REST) et le repository (accès aux données).
 * Elle encapsule la logique métier et les validations.
 * 
 * @Service - Annotation Spring indiquant que cette classe est un service
 * @RequiredArgsConstructor - Lombok: Génère un constructeur avec tous les champs "final"
 *                           permet l'injection automatique des dépendances
 * 
 * @Transactional - Toutes les méthodes de ce service sont transactionnelles par défaut.
 *                 Cela garantit l'intégrité des données (rollback automatique en cas d'erreur)
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    /**
     * Injection du repository via le constructeur (généré par Lombok).
     * Le repository est "final" donc @RequiredArgsConstructor le inclut automatiquement.
     */
    private final ProductRepository productRepository;

    /**
     * Récupère tous les produits de la base de données.
     * 
     * @return Liste de tous les produits
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Récupère un produit par son identifiant.
     * 
     * @param id L'identifiant unique du produit
     * @return Optional contenant le produit si trouvé, vide sinon
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Crée un nouveau produit.
     * 
     * @param product Le produit à créer (sans ID, l'ID sera généré automatiquement)
     * @return Le produit créé avec son ID
     * @throws IllegalArgumentException si un produit avec le même nom existe déjà
     */
    public Product createProduct(Product product) {
        // Validation: vérifier si un produit avec le même nom existe déjà
        if (productRepository.existsByName(product.getName())) {
            throw new IllegalArgumentException("Un produit avec le nom '" + product.getName() + "' existe déjà.");
        }
        
        // Validation: le prix doit être positif
        if (product.getPrice() != null && product.getPrice() < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
        }
        
        // Validation: la quantité doit être positive ou nulle
        if (product.getQuantity() != null && product.getQuantity() < 0) {
            throw new IllegalArgumentException("La quantité ne peut pas être négative.");
        }
        
        // Sauvegarder et retourner le produit
        return productRepository.save(product);
    }

    /**
     * Met à jour un produit existant.
     * 
     * @param id L'identifiant du produit à mettre à jour
     * @param productDetails Les nouvelles informations du produit
     * @return Optional contenant le produit mis à jour si trouvé
     * @throws IllegalArgumentException si le produit n'existe pas ou si le nom est déjà utilisé
     */
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    // Vérifier si le nouveau nom n'est pas déjà utilisé par un autre produit
                    if (!existingProduct.getName().equals(productDetails.getName()) 
                            && productRepository.existsByName(productDetails.getName())) {
                        throw new IllegalArgumentException("Un produit avec le nom '" + productDetails.getName() + "' existe déjà.");
                    }
                    
                    // Validation du prix
                    if (productDetails.getPrice() != null && productDetails.getPrice() < 0) {
                        throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
                    }
                    
                    // Validation de la quantité
                    if (productDetails.getQuantity() != null && productDetails.getQuantity() < 0) {
                        throw new IllegalArgumentException("La quantité ne peut pas être négative.");
                    }
                    
                    // Mettre à jour les champs
                    existingProduct.setName(productDetails.getName());
                    existingProduct.setDescription(productDetails.getDescription());
                    existingProduct.setPrice(productDetails.getPrice());
                    existingProduct.setQuantity(productDetails.getQuantity());
                    
                    // Sauvegarder et retourner
                    return productRepository.save(existingProduct);
                });
    }

    /**
     * Supprime un produit par son identifiant.
     * 
     * @param id L'identifiant du produit à supprimer
     * @return true si le produit a été supprimé, false s'il n'existait pas
     */
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Recherche des produits par nom (recherche partielle, insensible à la casse).
     * 
     * @param name Le nom (ou partie du nom) à rechercher
     * @return Liste des produits correspondant à la recherche
     */
    public List<Product> searchProductsByName(String name) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}
