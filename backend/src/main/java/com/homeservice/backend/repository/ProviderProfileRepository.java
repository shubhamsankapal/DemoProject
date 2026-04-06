package com.homeservice.backend.repository;

import com.homeservice.backend.model.ProviderProfile;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderProfileRepository extends JpaRepository<ProviderProfile, Long> {
    Optional<ProviderProfile> findByUserId(Long userId);
    List<ProviderProfile> findByApproved(Boolean approved);
}
