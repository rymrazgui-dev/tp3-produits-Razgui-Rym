package com.sesame.produits;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ProduitRepository extends JpaRepository<Produit, Long> {


    List<Produit> findByNomContainingIgnoreCase(String nom);
}
