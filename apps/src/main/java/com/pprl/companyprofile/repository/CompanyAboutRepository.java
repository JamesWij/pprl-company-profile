package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.CompanyAbout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyAboutRepository extends JpaRepository<CompanyAbout, Long> {
}
