package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.HsePillar;
import com.pprl.companyprofile.repository.HsePillarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HsePillarService {

    private final HsePillarRepository hsePillarRepository;

    public HsePillarService(HsePillarRepository hsePillarRepository) {
        this.hsePillarRepository = hsePillarRepository;
    }

    @Transactional(readOnly = true)
    public List<HsePillar> getActivePillars() {
        return hsePillarRepository.findByActiveTrueOrderBySortOrderAsc();
    }

    @Transactional(readOnly = true)
    public List<HsePillar> getAllPillars() {
        return hsePillarRepository.findAllByOrderBySortOrderAsc();
    }

    @Transactional(readOnly = true)
    public Optional<HsePillar> getById(Long id) {
        return hsePillarRepository.findById(id);
    }

    public HsePillar save(HsePillar pillar) {
        return hsePillarRepository.save(pillar);
    }

    public void delete(Long id) {
        hsePillarRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long count() {
        return hsePillarRepository.count();
    }
}
