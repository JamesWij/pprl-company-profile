package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.LeadershipMember;
import com.pprl.companyprofile.repository.LeadershipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LeadershipService {

    private final LeadershipRepository leadershipRepository;

    public LeadershipService(LeadershipRepository leadershipRepository) {
        this.leadershipRepository = leadershipRepository;
    }

    @Transactional(readOnly = true)
    public List<LeadershipMember> getActiveLeaders() {
        return leadershipRepository.findByActiveTrueOrderBySortOrderAsc();
    }

    @Transactional(readOnly = true)
    public List<LeadershipMember> getAllLeaders() {
        return leadershipRepository.findAllByOrderBySortOrderAsc();
    }

    @Transactional(readOnly = true)
    public Optional<LeadershipMember> getById(Long id) {
        return leadershipRepository.findById(id);
    }

    public LeadershipMember save(LeadershipMember member) {
        return leadershipRepository.save(member);
    }

    public void delete(Long id) {
        leadershipRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long count() {
        return leadershipRepository.count();
    }
}
