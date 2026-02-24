package com.autoflex.inventory.service;

import com.autoflex.inventory.domain.RawMaterial;
import com.autoflex.inventory.exception.ResourceNotFoundException;
import com.autoflex.inventory.repository.RawMaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RawMaterialService {

    private final RawMaterialRepository rawMaterialRepository;

    public RawMaterialService(RawMaterialRepository rawMaterialRepository) {
        this.rawMaterialRepository = rawMaterialRepository;
    }

    public List<RawMaterial> findAll() {
        return rawMaterialRepository.findAll();
    }

    public RawMaterial findById(Long id) {
        return rawMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Raw material not found with id " + id));
    }

    public RawMaterial create(RawMaterial rawMaterial) {
        rawMaterial.setId(null);
        return rawMaterialRepository.save(rawMaterial);
    }

    public RawMaterial update(Long id, RawMaterial input) {
        RawMaterial existing = findById(id);
        existing.setCode(input.getCode());
        existing.setName(input.getName());
        existing.setStockQuantity(input.getStockQuantity());
        return rawMaterialRepository.save(existing);
    }

    public void delete(Long id) {
        RawMaterial existing = findById(id);
        rawMaterialRepository.delete(existing);
    }
}
