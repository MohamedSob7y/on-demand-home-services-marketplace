package com.example.catalogservice.controller;

import com.example.catalogservice.Entity.Category;
import com.example.catalogservice.Entity.ServiceOffer;
import com.example.catalogservice.Repository.CategoryRepository;
import com.example.catalogservice.Repository.ServiceOfferRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final CategoryRepository categoryRepository;
    private final ServiceOfferRepository offerRepository;

    public CatalogController(CategoryRepository categoryRepository,
                             ServiceOfferRepository offerRepository) {
        this.categoryRepository = categoryRepository;
        this.offerRepository = offerRepository;
    }

    @PostMapping("/categories")
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        if (categoryRepository.findByName(category.getName()).isPresent()) {
            return ResponseEntity.badRequest().body("Category already exists");
        }

        Category savedCategory = categoryRepository.save(category);
        return ResponseEntity.ok(savedCategory);
    }

    @GetMapping("/categories")
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @PostMapping("/offers")
    public ResponseEntity<?> createOffer(@RequestBody ServiceOffer offer,
                                         @RequestParam Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElse(null);

        if (category == null) {
            return ResponseEntity.badRequest().body("Category not found");
        }

        offer.setCategory(category);
        offer.setActive(true);

        ServiceOffer savedOffer = offerRepository.save(offer);
        return ResponseEntity.ok(savedOffer);
    }

    @GetMapping("/offers")
    public List<ServiceOffer> getActiveOffers() {
        return offerRepository.findByActiveTrue();
    }

    @GetMapping("/offers/category/{categoryName}")
    public List<ServiceOffer> getOffersByCategory(@PathVariable String categoryName) {
        return offerRepository.findByCategory_NameAndActiveTrue(categoryName);
    }

    @GetMapping("/offers/provider/{providerId}")
    public List<ServiceOffer> getOffersByProvider(@PathVariable Long providerId) {
        return offerRepository.findByProviderId(providerId);
    }

    @PutMapping("/offers/{offerId}")
    public ResponseEntity<?> updateOffer(@PathVariable Long offerId,
                                         @RequestBody ServiceOffer updatedOffer) {
        ServiceOffer offer = offerRepository.findById(offerId)
                .orElse(null);

        if (offer == null) {
            return ResponseEntity.notFound().build();
        }

        offer.setPrice(updatedOffer.getPrice());
        offer.setAvailableDate(updatedOffer.getAvailableDate());
        offer.setActive(updatedOffer.isActive());

        ServiceOffer savedOffer = offerRepository.save(offer);
        return ResponseEntity.ok(savedOffer);
    }

    @GetMapping("/offers/{offerId}")
    public ResponseEntity<?> getOfferById(@PathVariable Long offerId) {
        return offerRepository.findById(offerId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}