package com.pprl.companyprofile.repository;

import com.pprl.companyprofile.model.LeadershipMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeadershipRepository extends JpaRepository<LeadershipMember, Long> {
    List<LeadershipMember> findByActiveTrueOrderBySortOrderAsc();
    List<LeadershipMember> findAllByOrderBySortOrderAsc();
}
