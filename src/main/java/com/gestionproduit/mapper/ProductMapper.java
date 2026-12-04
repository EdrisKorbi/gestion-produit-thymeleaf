package com.gestionproduit.mapper;

import com.gestionproduit.dto.ProductRequest;
import com.gestionproduit.dto.ProductResponse;
import com.gestionproduit.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        Product product = new Product();
        product.setNom(request.nom());
        product.setPrix(request.prix());
        product.setQuantite(request.quantite());
        product.setUrlImg(request.urlImg());
        product.setEnPromo(request.enPromo());
        return product;
    }

    public void updateEntity(Product existing, ProductRequest request) {
        existing.setNom(request.nom());
        existing.setPrix(request.prix());
        existing.setQuantite(request.quantite());
        existing.setUrlImg(request.urlImg());
        existing.setEnPromo(request.enPromo());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getNom(),
                product.getPrix(),
                product.getQuantite(),
                product.getUrlImg(),
                product.isEnPromo()
        );
    }
}