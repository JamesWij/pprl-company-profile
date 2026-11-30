package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.OperationalFacility;
import com.pprl.companyprofile.repository.OperationalFacilityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OperationalFacilityService {

    private final OperationalFacilityRepository facilityRepository;

    public OperationalFacilityService(OperationalFacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    public List<OperationalFacility> getActiveFacilities() {
        return facilityRepository.findByActiveTrueOrderBySortOrderAsc();
    }

    public List<OperationalFacility> getAllFacilities() {
        return facilityRepository.findAllByOrderBySortOrderAsc();
    }

    public Optional<OperationalFacility> getById(Long id) {
        return facilityRepository.findById(id);
    }

    public Optional<OperationalFacility> getByTabKey(String tabKey) {
        return facilityRepository.findByTabKey(tabKey);
    }

    @Transactional
    public OperationalFacility save(OperationalFacility facility) {
        // Sanitize tabKey to lowercase alphanumeric with dash
        if (facility.getTabKey() == null || facility.getTabKey().isBlank()) {
            facility.setTabKey("tab-" + System.currentTimeMillis());
        } else {
            facility.setTabKey(facility.getTabKey().trim().toLowerCase().replaceAll("[^a-z0-9_-]", "-"));
        }

        // Clean embed URL if user pasted <iframe>
        if (facility.getMapEmbedUrl() != null && !facility.getMapEmbedUrl().isBlank()) {
            facility.setMapEmbedUrl(facility.getCleanMapEmbedUrl());
        }

        return facilityRepository.save(facility);
    }

    @Transactional
    public void delete(Long id) {
        facilityRepository.deleteById(id);
    }

    public long count() {
        return facilityRepository.count();
    }
}
