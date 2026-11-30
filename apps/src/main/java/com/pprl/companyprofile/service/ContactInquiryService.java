package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.ContactInquiry;
import com.pprl.companyprofile.repository.ContactInquiryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ContactInquiryService {

    private final ContactInquiryRepository contactInquiryRepository;

    public ContactInquiryService(ContactInquiryRepository contactInquiryRepository) {
        this.contactInquiryRepository = contactInquiryRepository;
    }

    public List<ContactInquiry> getAllInquiries() {
        return contactInquiryRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<ContactInquiry> getById(Long id) {
        return contactInquiryRepository.findById(id);
    }

    @Transactional
    public ContactInquiry save(ContactInquiry inquiry) {
        if (inquiry.getId() == null) {
            inquiry.setCreatedAt(LocalDateTime.now());
            if (inquiry.getStatus() == null) {
                inquiry.setStatus("UNREAD");
            }
        }
        return contactInquiryRepository.save(inquiry);
    }

    @Transactional
    public void markAsStatus(Long id, String status) {
        contactInquiryRepository.findById(id).ifPresent(inquiry -> {
            inquiry.setStatus(status);
            contactInquiryRepository.save(inquiry);
        });
    }

    @Transactional
    public void delete(Long id) {
        contactInquiryRepository.deleteById(id);
    }

    public long countUnread() {
        return contactInquiryRepository.countByStatus("UNREAD");
    }

    public long countTotal() {
        return contactInquiryRepository.count();
    }
}
