package com.autoflex.inventory.dto;

public record ProductMaterialResponse(
        Long id,
        Long productId,
        String productName,
        Long rawMaterialId,
        String rawMaterialName,
        Double requiredQuantity
) {
}
