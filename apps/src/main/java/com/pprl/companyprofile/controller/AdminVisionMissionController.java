package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.CompanyVisionMission;
import com.pprl.companyprofile.service.CompanyVisionMissionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/vision-mission")
public class AdminVisionMissionController {

    private final CompanyVisionMissionService visionMissionService;

    public AdminVisionMissionController(CompanyVisionMissionService visionMissionService) {
        this.visionMissionService = visionMissionService;
    }

    @GetMapping
    public String showVisionMissionForm(Model model) {
        model.addAttribute("visionMission", visionMissionService.getOrCreate());
        model.addAttribute("activeMenu", "vision-mission");
        return "admin/vision-mission-form";
    }

    @PostMapping
    public String updateVisionMission(@ModelAttribute("visionMission") CompanyVisionMission visionMission,
                                      RedirectAttributes redirectAttributes) {
        try {
            visionMissionService.update(visionMission);
            redirectAttributes.addFlashAttribute("successMessage", "Data 'Visi, Misi & Nilai Inti' berhasil diperbarui dan telah diterapkan ke halaman depan!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal memperbarui data: " + e.getMessage());
        }
        return "redirect:/admin/vision-mission";
    }
}
