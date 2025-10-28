package com.shreesolar.service;

import com.shreesolar.entity.Lead;
import com.shreesolar.entity.Lead.LeadSource;
import com.shreesolar.repository.LeadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeadService {

    @Autowired
    private LeadRepository leadRepository;

    // Save a new lead
    public Lead saveLead(String name, String phone, String email, LeadSource source) {
        Lead lead = Lead.builder()
                .name(name != null ? name : "Anonymous")
                .phone(phone != null ? phone : "")
                .email(email != null ? email : "")
                .source(source)
                .build();
        return leadRepository.save(lead);
    }

    // Get all leads
    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }

    // Get lead by ID
    public Optional<Lead> getLeadById(Long id) {
        return leadRepository.findById(id);
    }

    // Get leads by source
    public List<Lead> getLeadsBySource(LeadSource source) {
        return leadRepository.findAll()
                .stream()
                .filter(lead -> lead.getSource() == source)
                .toList();
    }

    // Delete lead by ID
    public void deleteLead(Long id) {
        leadRepository.deleteById(id);
    }

    // Update lead (if needed)
    public Lead updateLead(Long id, String name, String phone, String email) {
        return leadRepository.findById(id)
                .map(lead -> {
                    lead.setName(name != null ? name : lead.getName());
                    lead.setPhone(phone != null ? phone : lead.getPhone());
                    lead.setEmail(email != null ? email : lead.getEmail());
                    return leadRepository.save(lead);
                }).orElse(null);
    }
}
