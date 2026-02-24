package com.autoflex.inventory.controller;

import com.autoflex.inventory.domain.ProductMaterial;
import com.autoflex.inventory.dto.ProductMaterialRequest;
import com.autoflex.inventory.dto.ProductMaterialResponse;
import com.autoflex.inventory.service.ProductMaterialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/product-materials")
public class ProductMaterialController {

    private final ProductMaterialService productMaterialService;

    public ProductMaterialController(ProductMaterialService productMaterialService) {
        this.productMaterialService = productMaterialService;
    }

    @GetMapping
    public List<ProductMaterialResponse> findAll() {
        return productMaterialService.findAll().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ProductMaterialResponse findById(@PathVariable Long id) {
        return toResponse(productMaterialService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductMaterialResponse create(@RequestBody @Valid ProductMaterialRequest request) {
        return toResponse(productMaterialService.create(request));
    }

    @PutMapping("/{id}")
    public ProductMaterialResponse update(@PathVariable Long id, @RequestBody @Valid ProductMaterialRequest request) {
        return toResponse(productMaterialService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productMaterialService.delete(id);
    }

    private ProductMaterialResponse toResponse(ProductMaterial model) {
        return new ProductMaterialResponse(
                model.getId(),
                model.getProduct().getId(),
                model.getProduct().getName(),
                model.getRawMaterial().getId(),
                model.getRawMaterial().getName(),
                model.getRequiredQuantity()
        );
    }
}
