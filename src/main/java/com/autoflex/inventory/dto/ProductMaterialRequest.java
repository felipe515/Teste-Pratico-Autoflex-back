package com.autoflex.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record ProductMaterialRequest(
        @NotNull Long productId,
        @NotNull Long rawMaterialId,
        @NotNull @DecimalMin("0.0001") Double requiredQuantity
) {
}
