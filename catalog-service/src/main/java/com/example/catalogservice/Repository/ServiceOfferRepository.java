package com.example.catalogservice.Repository;

import com.example.catalogservice.Entity.ServiceOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceOfferRepository extends JpaRepository<ServiceOffer, Long> {
    List<ServiceOffer> findByActiveTrue();
    List<ServiceOffer> findByCategory_NameAndActiveTrue(String categoryName);
    List<ServiceOffer> findByProviderId(Long providerId);
}
