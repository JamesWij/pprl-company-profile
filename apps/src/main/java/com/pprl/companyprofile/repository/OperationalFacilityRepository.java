package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.OperationalFacility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OperationalFacilityRepository extends JpaRepository<OperationalFacility, Long> {
    List<OperationalFacility> findByActiveTrueOrderBySortOrderAsc();
    List<OperationalFacility> findAllByOrderBySortOrderAsc();
    Optional<OperationalFacility> findByTabKey(String tabKey);
}
