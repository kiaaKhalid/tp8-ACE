package com.backend.tp8.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*; // Utilise javax.persistence (pour Spring Boot 2.x)
import java.util.Date;

// Étape 3: Définition de l’entité JPA
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double solde;
    
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    
    // Étape 4: Utilisation de EnumType.STRING (plus robuste)
    @Enumerated(EnumType.STRING) 
    private TypeCompte type;
}