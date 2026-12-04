package com.gestionproduit.dto;

public record ProductResponse(
        Long id,
        String nom,
        Double prix,
        Integer quantite,
        String urlImg,
        boolean enPromo
) {}