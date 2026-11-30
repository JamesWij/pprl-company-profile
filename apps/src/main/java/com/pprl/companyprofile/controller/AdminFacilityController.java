package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.OperationalFacility;
import com.pprl.companyprofile.service.OperationalFacilityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/facilities")
public class AdminFacilityController {

    private final OperationalFacilityService facilityService;

    public AdminFacilityController(OperationalFacilityService facilityService) {
        this.facilityService = facilityService;
    }

    @GetMapping
    public String listFacilities(Model model) {
        model.addAttribute("facilities", facilityService.getAllFacilities());
        model.addAttribute("newFacility", new OperationalFacility());
        return "admin/facilities-list";
    }

    @PostMapping("/save")
    public String saveFacility(@ModelAttribute OperationalFacility facility, RedirectAttributes redirectAttributes) {
        facilityService.save(facility);
        redirectAttributes.addFlashAttribute("successMessage", "Data fasilitas & pin point peta berhasil disimpan.");
        return "redirect:/admin/facilities";
    }

    @PostMapping("/delete/{id}")
    public String deleteFacility(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facilityService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Fasilitas berhasil dihapus.");
        return "redirect:/admin/facilities";
    }

    @PostMapping("/toggle/{id}")
    public String toggleFacility(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facilityService.getById(id).ifPresent(f -> {
            f.setActive(!f.isActive());
            facilityService.save(f);
        });
        redirectAttributes.addFlashAttribute("successMessage", "Status visibilitas fasilitas berhasil diperbarui.");
        return "redirect:/admin/facilities";
    }
}
