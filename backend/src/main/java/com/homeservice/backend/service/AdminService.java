package com.homeservice.backend.service;

import com.homeservice.backend.dto.BlockUserRequest;
import com.homeservice.backend.dto.CommissionRequest;
import com.homeservice.backend.dto.ProviderApprovalRequest;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.ServiceEntity;
import com.homeservice.backend.model.User;
import com.homeservice.backend.repository.ProviderProfileRepository;
import com.homeservice.backend.repository.ServiceRepository;
import com.homeservice.backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    private final ProviderProfileRepository providerProfileRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;

    public AdminService(
            ProviderProfileRepository providerProfileRepository,
            UserRepository userRepository,
            ServiceRepository serviceRepository
    ) {
        this.providerProfileRepository = providerProfileRepository;
        this.userRepository = userRepository;
        this.serviceRepository = serviceRepository;
    }

    public ProviderProfile approveProvider(ProviderApprovalRequest request) {
        ProviderProfile profile = providerProfileRepository.findByUserId(request.providerUserId())
                .orElseThrow(() -> new IllegalArgumentException("Provider profile not found"));
        profile.setApproved(request.approved());
        return providerProfileRepository.save(profile);
    }

    public ProviderProfile setCommission(CommissionRequest request) {
        ProviderProfile profile = providerProfileRepository.findByUserId(request.providerUserId())
                .orElseThrow(() -> new IllegalArgumentException("Provider profile not found"));
        profile.setCommissionPercent(request.commissionPercent());
        return providerProfileRepository.save(profile);
    }

    public User blockUser(BlockUserRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setBlocked(request.blocked());
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<ProviderProfile> pendingProviders() {
        return providerProfileRepository.findByApproved(false);
    }

    public ServiceEntity saveService(ServiceEntity serviceEntity) {
        return serviceRepository.save(serviceEntity);
    }

    public List<ServiceEntity> getServices() {
        return serviceRepository.findAll();
    }
}
