package com.shreesolar.controller;

import com.shreesolar.entity.Lead;
import com.shreesolar.entity.Lead.LeadSource;
import com.shreesolar.service.LeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    @Autowired
    private LeadService leadService;

    @PostMapping("/create")
    public Lead createLead(@RequestParam(required = false) String name,
                           @RequestParam(required = false) String phone,
                           @RequestParam(required = false) String email,
                           @RequestParam LeadSource source) {
        return leadService.saveLead(name, phone, email, source);
    }

    @GetMapping
    public List<Lead> getAllLeads() {
        return leadService.getAllLeads();
    }

    @GetMapping("/{id}")
    public Optional<Lead> getLeadById(@PathVariable Long id) {
        return leadService.getLeadById(id);
    }

    @GetMapping("/source")
    public List<Lead> getLeadsBySource(@RequestParam LeadSource source) {
        return leadService.getLeadsBySource(source);
    }

    @DeleteMapping("/{id}")
    public void deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
    }
}
