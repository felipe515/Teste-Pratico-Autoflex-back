package com.autoflex.inventory.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductionSuggestionResponse(
        List<SuggestedProduct> products,
        BigDecimal totalValue
) {
    public record SuggestedProduct(
            Long productId,
            String code,
            String name,
            Integer quantity,
            BigDecimal unitValue,
            BigDecimal subtotal
    ) {
    }
}
