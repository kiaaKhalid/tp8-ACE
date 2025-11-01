package com.backend.tp8.repositories;

import ma.rest.spring.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Étape 5: Création du dépôt JPA
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}