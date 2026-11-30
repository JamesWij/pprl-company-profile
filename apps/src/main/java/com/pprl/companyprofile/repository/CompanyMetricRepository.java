package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.CompanyMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyMetricRepository extends JpaRepository<CompanyMetric, Long> {
    List<CompanyMetric> findAllByOrderBySortOrderAsc();
    Optional<CompanyMetric> findByMetricKey(String metricKey);
}
