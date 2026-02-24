package com.autoflex.inventory.controller;

import com.autoflex.inventory.dto.ProductionSuggestionResponse;
import com.autoflex.inventory.service.ProductionPlanningService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/production")
public class ProductionController {

    private final ProductionPlanningService productionPlanningService;

    public ProductionController(ProductionPlanningService productionPlanningService) {
        this.productionPlanningService = productionPlanningService;
    }

    @GetMapping("/suggestions")
    public ProductionSuggestionResponse suggestions() {
        return productionPlanningService.suggestProductionPlan();
    }
}
