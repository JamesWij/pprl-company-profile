package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.CompanyMetric;
import com.pprl.companyprofile.repository.CompanyMetricRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyMetricService {

    private final CompanyMetricRepository companyMetricRepository;

    public CompanyMetricService(CompanyMetricRepository companyMetricRepository) {
        this.companyMetricRepository = companyMetricRepository;
    }

    public List<CompanyMetric> getAllMetrics() {
        return companyMetricRepository.findAllByOrderBySortOrderAsc();
    }

    public Optional<CompanyMetric> getById(Long id) {
        return companyMetricRepository.findById(id);
    }

    @Transactional
    public CompanyMetric save(CompanyMetric metric) {
        return companyMetricRepository.save(metric);
    }

    @Transactional
    public void delete(Long id) {
        companyMetricRepository.deleteById(id);
    }
}

