package com.homeservice.backend.controller;

import com.homeservice.backend.dto.BlockUserRequest;
import com.homeservice.backend.dto.CommissionRequest;
import com.homeservice.backend.dto.ProviderApprovalRequest;
import com.homeservice.backend.model.ProviderProfile;
import com.homeservice.backend.model.ServiceEntity;
import com.homeservice.backend.model.User;
import com.homeservice.backend.service.AdminService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PatchMapping("/providers/approval")
    public ProviderProfile approveProvider(@Valid @RequestBody ProviderApprovalRequest request) {
        return adminService.approveProvider(request);
    }

    @PatchMapping("/providers/commission")
    public ProviderProfile updateCommission(@Valid @RequestBody CommissionRequest request) {
        return adminService.setCommission(request);
    }

    @PatchMapping("/users/block")
    public User blockUser(@Valid @RequestBody BlockUserRequest request) {
        return adminService.blockUser(request);
    }

    @GetMapping("/users")
    public List<User> allUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/providers/pending")
    public List<ProviderProfile> pendingProviders() {
        return adminService.pendingProviders();
    }

    @PostMapping("/services")
    public ServiceEntity upsertService(@RequestBody ServiceEntity serviceEntity) {
        return adminService.saveService(serviceEntity);
    }

    @GetMapping("/services")
    public List<ServiceEntity> services() {
        return adminService.getServices();
    }
}
