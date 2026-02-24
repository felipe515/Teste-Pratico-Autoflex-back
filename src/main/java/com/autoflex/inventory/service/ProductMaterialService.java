package com.autoflex.inventory.service;

import com.autoflex.inventory.domain.Product;
import com.autoflex.inventory.domain.ProductMaterial;
import com.autoflex.inventory.domain.RawMaterial;
import com.autoflex.inventory.dto.ProductMaterialRequest;
import com.autoflex.inventory.exception.ResourceNotFoundException;
import com.autoflex.inventory.repository.ProductMaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductMaterialService {

    private final ProductMaterialRepository productMaterialRepository;
    private final ProductService productService;
    private final RawMaterialService rawMaterialService;

    public ProductMaterialService(ProductMaterialRepository productMaterialRepository,
                                  ProductService productService,
                                  RawMaterialService rawMaterialService) {
        this.productMaterialRepository = productMaterialRepository;
        this.productService = productService;
        this.rawMaterialService = rawMaterialService;
    }

    public List<ProductMaterial> findAll() {
        return productMaterialRepository.findAll();
    }

    public ProductMaterial findById(Long id) {
        return productMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product-material association not found with id " + id));
    }

    public ProductMaterial create(ProductMaterialRequest request) {
        Product product = productService.findById(request.productId());
        RawMaterial rawMaterial = rawMaterialService.findById(request.rawMaterialId());

        ProductMaterial association = new ProductMaterial();
        association.setProduct(product);
        association.setRawMaterial(rawMaterial);
        association.setRequiredQuantity(request.requiredQuantity());
        return productMaterialRepository.save(association);
    }

    public ProductMaterial update(Long id, ProductMaterialRequest request) {
        ProductMaterial existing = findById(id);
        Product product = productService.findById(request.productId());
        RawMaterial rawMaterial = rawMaterialService.findById(request.rawMaterialId());

        existing.setProduct(product);
        existing.setRawMaterial(rawMaterial);
        existing.setRequiredQuantity(request.requiredQuantity());
        return productMaterialRepository.save(existing);
    }

    public void delete(Long id) {
        ProductMaterial existing = findById(id);
        productMaterialRepository.delete(existing);
    }
}
