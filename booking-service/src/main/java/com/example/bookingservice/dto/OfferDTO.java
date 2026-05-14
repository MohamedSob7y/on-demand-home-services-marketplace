package com.example.bookingservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OfferDTO {

    private Long id;
    private Long providerId;
    private String providerName;
    private String profession;
    private BigDecimal price;
    private LocalDate availableDate;
    private boolean active;
    private CategoryDTO category;

    public Long getId() {
        return id;
    }

    public Long getProviderId() {
        return providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getProfession() {
        return profession;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDate getAvailableDate() {
        return availableDate;
    }

    public boolean isActive() {
        return active;
    }

    public CategoryDTO getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setAvailableDate(LocalDate availableDate) {
        this.availableDate = availableDate;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public CategoryDTO getCategoryDTO() {
        return category;
    }

    public void setCategory(CategoryDTO category) {
        this.category = category;
    }
}
