package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.LeadershipMember;
import com.pprl.companyprofile.service.LeadershipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.pprl.companyprofile.service.FileStorageService;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/leadership")
public class AdminLeadershipController {

    private final LeadershipService leadershipService;
    private final FileStorageService fileStorageService;

    public AdminLeadershipController(LeadershipService leadershipService, FileStorageService fileStorageService) {
        this.leadershipService = leadershipService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public String listLeaders(Model model) {
        model.addAttribute("leaders", leadershipService.getAllLeaders());
        model.addAttribute("newLeader", new LeadershipMember());
        return "admin/leadership-list";
    }

    @PostMapping("/save")
    public String saveLeader(@ModelAttribute LeadershipMember leader,
                             @RequestParam(value = "photoFile", required = false) MultipartFile photoFile,
                             RedirectAttributes redirectAttributes) {
        // Handle photo file upload if provided
        if (photoFile != null && !photoFile.isEmpty()) {
            try {
                String uploadedUrl = fileStorageService.storeFile(photoFile, "leadership");
                // Remove old uploaded file if replacing
                if (leader.getId() != null) {
                    leadershipService.getById(leader.getId()).ifPresent(old -> {
                        if (old.getPhotoUrl() != null && old.getPhotoUrl().startsWith("/uploads/")) {
                            fileStorageService.deleteFile(old.getPhotoUrl());
                        }
                    });
                }
                leader.setPhotoUrl(uploadedUrl);
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("errorMessage", "Gagal mengunggah foto: " + e.getMessage());
                return "redirect:/admin/leadership";
            }
        } else if (leader.getPhotoUrl() != null && !leader.getPhotoUrl().isBlank()) {
            leader.setPhotoUrl(leader.getPhotoUrl().trim());
        } else {
            // Clear photo if left blank or removed
            if (leader.getId() != null) {
                leadershipService.getById(leader.getId()).ifPresent(old -> {
                    if (old.getPhotoUrl() != null && old.getPhotoUrl().startsWith("/uploads/")) {
                        fileStorageService.deleteFile(old.getPhotoUrl());
                    }
                });
            }
            leader.setPhotoUrl(null);
        }

        leadershipService.save(leader);
        redirectAttributes.addFlashAttribute("successMessage", "Data Dewan Direksi / Manajemen berhasil disimpan.");
        return "redirect:/admin/leadership";
    }

    @PostMapping("/delete/{id}")
    public String deleteLeader(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        leadershipService.getById(id).ifPresent(l -> {
            if (l.getPhotoUrl() != null && l.getPhotoUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(l.getPhotoUrl());
            }
        });
        leadershipService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Data Dewan Direksi berhasil dihapus.");
        return "redirect:/admin/leadership";
    }

    @PostMapping("/toggle/{id}")
    public String toggleLeader(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        leadershipService.getById(id).ifPresent(l -> {
            l.setActive(!l.isActive());
            leadershipService.save(l);
        });
        redirectAttributes.addFlashAttribute("successMessage", "Status visibilitas berhasil diperbarui.");
        return "redirect:/admin/leadership";
    }
}
