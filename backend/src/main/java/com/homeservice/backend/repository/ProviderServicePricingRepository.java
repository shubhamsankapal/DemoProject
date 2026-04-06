package com.homeservice.backend.repository;

import com.homeservice.backend.model.ProviderServicePricing;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderServicePricingRepository extends JpaRepository<ProviderServicePricing, Long> {
    List<ProviderServicePricing> findByProviderUserId(Long providerUserId);
    List<ProviderServicePricing> findByServiceId(Long serviceId);
}
