package com.autoflex.inventory.service;

import com.autoflex.inventory.domain.Product;
import com.autoflex.inventory.domain.ProductMaterial;
import com.autoflex.inventory.domain.RawMaterial;
import com.autoflex.inventory.dto.ProductionSuggestionResponse;
import com.autoflex.inventory.repository.ProductMaterialRepository;
import com.autoflex.inventory.repository.ProductRepository;
import com.autoflex.inventory.repository.RawMaterialRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ProductionPlanningService {

    private final ProductRepository productRepository;
    private final ProductMaterialRepository productMaterialRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public ProductionPlanningService(ProductRepository productRepository,
                                     ProductMaterialRepository productMaterialRepository,
                                     RawMaterialRepository rawMaterialRepository) {
        this.productRepository = productRepository;
        this.productMaterialRepository = productMaterialRepository;
        this.rawMaterialRepository = rawMaterialRepository;
    }

    public ProductionSuggestionResponse suggestProductionPlan() {
        List<Product> productsByValue = productRepository.findAll().stream()
                .sorted(Comparator.comparing(Product::getValue).reversed())
                .toList();

        Map<Long, Double> availableStock = new HashMap<>();
        for (RawMaterial material : rawMaterialRepository.findAll()) {
            availableStock.put(material.getId(), material.getStockQuantity());
        }

        Map<Long, List<ProductMaterial>> requirementsByProduct = new HashMap<>();
        for (ProductMaterial requirement : productMaterialRepository.findAll()) {
            requirementsByProduct
                    .computeIfAbsent(requirement.getProduct().getId(), k -> new ArrayList<>())
                    .add(requirement);
        }

        List<ProductionSuggestionResponse.SuggestedProduct> suggestions = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Product product : productsByValue) {
            List<ProductMaterial> requirements = requirementsByProduct.getOrDefault(product.getId(), List.of());
            if (requirements.isEmpty()) {
                continue;
            }

            int maxUnits = Integer.MAX_VALUE;
            for (ProductMaterial req : requirements) {
                double available = availableStock.getOrDefault(req.getRawMaterial().getId(), 0.0);
                int possible = (int) Math.floor(available / req.getRequiredQuantity());
                maxUnits = Math.min(maxUnits, possible);
            }

            if (maxUnits <= 0) {
                continue;
            }

            for (ProductMaterial req : requirements) {
                long materialId = req.getRawMaterial().getId();
                double updated = availableStock.getOrDefault(materialId, 0.0)
                        - (maxUnits * req.getRequiredQuantity());
                availableStock.put(materialId, updated);
            }

            BigDecimal subtotal = product.getValue().multiply(BigDecimal.valueOf(maxUnits));
            total = total.add(subtotal);
            suggestions.add(new ProductionSuggestionResponse.SuggestedProduct(
                    product.getId(),
                    product.getCode(),
                    product.getName(),
                    maxUnits,
                    product.getValue(),
                    subtotal
            ));
        }

        return new ProductionSuggestionResponse(suggestions, total);
    }
}
