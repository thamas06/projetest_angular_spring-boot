package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Contrôleur REST pour les opérations CRUD sur les produits.
 * 
 * Ce contrôleur expose des endpoints HTTP pour gérer les produits.
 * Il communique avec le service ProductService pour la logique métier.
 * 
 * @RestController - Combine @Controller et @ResponseBody
 *                  Chaque méthode retourne directement les données (JSON par défaut)
 * 
 * @RequestMapping - Préfixe commun pour toutes les routes de ce contrôleur
 *                   "/api/products" sera le chemin de base pour tous les endpoints
 * 
 * @CrossOrigin - Autorise les requêtes CORS depuis le frontend Angular
 *               (par défaut, Autorise tous les origins, méthodes et headers)
 * 
 * @RequiredArgsConstructor - Génère le constructeur pour l'injection du service
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Autorise les requêtes depuis n'importe quelle origine (Angular)
@RequiredArgsConstructor
public class ProductController {

    /**
     * Injection du service via le constructeur (généré par Lombok).
     */
    private final ProductService productService;

    /**
     * GET /api/products
     * Récupère tous les produits.
     * 
     * @return Liste de tous les produits avec un statut 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/{id}
     * Récupère un produit par son identifiant.
     * 
     * @param id L'identifiant unique du produit
     * @return Le produit si trouvé (200 OK) ou 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/products/search?name={name}
     * Recherche des produits par nom.
     * 
     * @param name Le nom (ou partie du nom) à rechercher
     * @return Liste des produits correspondant à la recherche
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String name) {
        List<Product> products = productService.searchProductsByName(name);
        return ResponseEntity.ok(products);
    }

    /**
     * POST /api/products
     * Crée un nouveau produit.
     * 
     * @param product Les données du produit à créer (corps de la requête JSON)
     * @return Le produit créé avec un statut 201 Created
     */
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        try {
            Product createdProduct = productService.createProduct(product);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
        } catch (IllegalArgumentException e) {
            // Retourne une erreur 400 Bad Request avec le message d'erreur
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * PUT /api/products/{id}
     * Met à jour un produit existant.
     * 
     * @param id L'identifiant du produit à mettre à jour
     * @param product Les nouvelles données du produit
     * @return Le produit mis à jour (200 OK) ou 404 Not Found
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        try {
            return productService.updateProduct(id, product)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            // Retourne une erreur 400 Bad Request avec le message d'erreur
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * DELETE /api/products/{id}
     * Supprime un produit.
     * 
     * @param id L'identifiant du produit à supprimer
     * @return 204 No Content si supprimé, 404 Not Found si le produit n'existe pas
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
