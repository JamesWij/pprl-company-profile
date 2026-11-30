package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.CompanyVisionMission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyVisionMissionRepository extends JpaRepository<CompanyVisionMission, Long> {
}
