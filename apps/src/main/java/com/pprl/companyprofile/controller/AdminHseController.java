package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.HsePillar;
import com.pprl.companyprofile.service.HsePillarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/hse")
public class AdminHseController {

    private final HsePillarService hsePillarService;

    public AdminHseController(HsePillarService hsePillarService) {
        this.hsePillarService = hsePillarService;
    }

    @GetMapping
    public String listPillars(Model model) {
        model.addAttribute("pillars", hsePillarService.getAllPillars());
        model.addAttribute("newPillar", new HsePillar());
        return "admin/hse-list";
    }

    @PostMapping("/save")
    public String savePillar(@ModelAttribute HsePillar pillar, RedirectAttributes redirectAttributes) {
        hsePillarService.save(pillar);
        redirectAttributes.addFlashAttribute("successMessage", "Data Keselamatan Kerja & Keberlanjutan (HSE) berhasil disimpan.");
        return "redirect:/admin/hse";
    }

    @PostMapping("/delete/{id}")
    public String deletePillar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        hsePillarService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Data pilar HSE berhasil dihapus.");
        return "redirect:/admin/hse";
    }

    @PostMapping("/toggle/{id}")
    public String togglePillar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        hsePillarService.getById(id).ifPresent(p -> {
            p.setActive(!p.isActive());
            hsePillarService.save(p);
        });
        redirectAttributes.addFlashAttribute("successMessage", "Status visibilitas pilar HSE berhasil diperbarui.");
        return "redirect:/admin/hse";
    }
}
