package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.HsePillar;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HsePillarRepository extends JpaRepository<HsePillar, Long> {
    List<HsePillar> findByActiveTrueOrderBySortOrderAsc();
    List<HsePillar> findAllByOrderBySortOrderAsc();
}
