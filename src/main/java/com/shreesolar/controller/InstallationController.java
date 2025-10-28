package com.shreesolar.controller;

import com.shreesolar.entity.Installation;
import com.shreesolar.service.InstallationService;
// import com.shreesolar.util.ApiEndpoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/installations")
public class InstallationController {

    @Autowired
    private InstallationService installationService;

    @PostMapping("/create")
    public ResponseEntity<Installation> createInstallation(@RequestBody Installation installation) {
        return ResponseEntity.ok(installationService.createInstallation(installation));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Installation>> getAllInstallations() {
        return ResponseEntity.ok(installationService.getAllInstallations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Installation> getInstallationById(@PathVariable Long id) {
        return ResponseEntity.of(installationService.getInstallationById(id));
    }

    @PatchMapping("/update-status/{id}")
    public ResponseEntity<Installation> updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(installationService.updateStatus(id, status));
    }
}
