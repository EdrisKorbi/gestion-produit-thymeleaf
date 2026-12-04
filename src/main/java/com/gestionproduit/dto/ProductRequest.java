package com.gestionproduit.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductRequest(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,

        @NotNull(message = "Le prix est obligatoire")
        @PositiveOrZero(message = "Le prix doit être supérieur ou égal à 0")
        Double prix,

        @NotNull(message = "La quantité est obligatoire")
        @Min(value = 0, message = "La quantité ne peut pas être négative")
        Integer quantite,

        String urlImg,

        boolean enPromo
) {}