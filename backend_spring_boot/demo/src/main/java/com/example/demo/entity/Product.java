package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un produit dans la base de données.
 * Cette classe est mappée à la table "products" via JPA/Hibernate.
 * 
 * @Data - Lombok: Génère automatiquement getters, setters, toString, equals et hashCode
 * @NoArgsConstructor - Lombok: Génère un constructeur sans arguments
 * @AllArgsConstructor - Lombok: Génère un constructeur avec tous les arguments
 * @Entity - Indique que cette classe est une entité JPA
 * @Table - Spécifie le nom de la table dans la base de données
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    /**
     * Identifiant unique du produit.
     * @Id indique que ce champ est la clé primaire
     * @GeneratedValue avec IDENTITY permet à la base de données de générer automatiquement l'ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du produit.
     * Ex: "Ordinateur portable", "Smartphone", etc.
     */
    private String name;

    /**
     * Description détaillée du produit.
     * Peut contenir des informations sur les caractéristiques, spécifications, etc.
     */
    private String description;

    /**
     * Prix du produit en euros (ou dans la devise utilisée).
     * Utilisation de Double pour la simplicité (pour la précision, utiliser BigDecimal en production)
     */
    private Double price;

    /**
     * Quantité disponible en stock.
     * Doit être >= 0
     */
    private Integer quantity;
}
