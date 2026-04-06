package com.homeservice.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "provider_service_pricing")
public class ProviderServicePricing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long providerUserId;
    private Long serviceId;
    private Double price;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getProviderUserId() { return providerUserId; }
    public void setProviderUserId(Long providerUserId) { this.providerUserId = providerUserId; }
    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
