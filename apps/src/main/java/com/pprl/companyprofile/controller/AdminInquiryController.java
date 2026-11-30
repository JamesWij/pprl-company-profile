package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.ContactInquiry;
import com.pprl.companyprofile.service.ContactInquiryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/inquiries")
public class AdminInquiryController {

    private final ContactInquiryService inquiryService;

    public AdminInquiryController(ContactInquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @GetMapping
    public String listInquiries(Model model) {
        model.addAttribute("inquiries", inquiryService.getAllInquiries());
        model.addAttribute("unreadCount", inquiryService.countUnread());
        return "admin/inquiries-list";
    }

    @GetMapping("/{id}")
    public String viewInquiryDetail(@PathVariable Long id, Model model) {
        ContactInquiry inquiry = inquiryService.getById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pesan tidak ditemukan dengan ID: " + id));
        
        // Auto-mark as READ if currently UNREAD
        if ("UNREAD".equalsIgnoreCase(inquiry.getStatus())) {
            inquiryService.markAsStatus(id, "READ");
            inquiry.setStatus("READ");
        }
        
        model.addAttribute("inquiry", inquiry);
        return "admin/inquiry-detail";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, 
                               @RequestParam String status,
                               @RequestParam(required = false, defaultValue = "/admin/inquiries") String redirectUrl,
                               RedirectAttributes redirectAttributes) {
        inquiryService.markAsStatus(id, status);
        redirectAttributes.addFlashAttribute("successMessage", "Status pesan berhasil diperbarui.");
        return "redirect:" + (redirectUrl.startsWith("/admin") ? redirectUrl : "/admin/inquiries");
    }

    @PostMapping("/{id}/delete")
    public String deleteInquiry(@PathVariable Long id, 
                                @RequestParam(required = false, defaultValue = "/admin/inquiries") String redirectUrl,
                                RedirectAttributes redirectAttributes) {
        inquiryService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Pesan berhasil dihapus.");
        return "redirect:" + (redirectUrl.startsWith("/admin") ? redirectUrl : "/admin/inquiries");
    }
}
