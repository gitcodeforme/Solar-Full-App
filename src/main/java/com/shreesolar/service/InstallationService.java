package com.shreesolar.service;

import com.shreesolar.entity.Installation;
import com.shreesolar.entity.Order;
import com.shreesolar.entity.User;
import com.shreesolar.entity.Installation.InstallationStatus;
import com.shreesolar.repository.InstallationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstallationService {

    @Autowired
    private InstallationRepository installationRepository;

    // Create a new installation
    public Installation createInstallation(Installation installation) {
        if (installation.getStatus() == null) {
            installation.setStatus(InstallationStatus.Pending);
        }
        return installationRepository.save(installation);
    }

    // Get all installations
    public List<Installation> getAllInstallations() {
        return installationRepository.findAll();
    }

    // Get installation by ID
    public Optional<Installation> getInstallationById(Long id) {
        return installationRepository.findById(id);
    }

    // Update installation
    public Installation updateInstallation(Installation installation) {
        return installationRepository.save(installation);
    }

    // Update installation status
    public Installation updateStatus(Long id, String status) {
        Installation installation = installationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Installation not found"));
        installation.setStatus(InstallationStatus.Completed);
        return installationRepository.save(installation);
    }

    // Get installations by order
    public List<Installation> getInstallationsByOrder(Order order) {
        return installationRepository.findByOrder(order);
    }

    // Assign technician
    public Installation assignTechnician(Long id, User technician) {
        Installation installation = installationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Installation not found"));
        installation.setTechnician(technician);
        return installationRepository.save(installation);
    }
}
