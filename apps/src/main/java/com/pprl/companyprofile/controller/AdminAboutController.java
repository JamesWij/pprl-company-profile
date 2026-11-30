package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.CompanyAbout;
import com.pprl.companyprofile.service.CompanyAboutService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/about")
public class AdminAboutController {

    private final CompanyAboutService aboutService;

    public AdminAboutController(CompanyAboutService aboutService) {
        this.aboutService = aboutService;
    }

    @GetMapping
    public String showAboutForm(Model model) {
        model.addAttribute("about", aboutService.getOrCreate());
        model.addAttribute("activeMenu", "about");
        return "admin/about-form";
    }

    @PostMapping
    public String updateAbout(@ModelAttribute("about") CompanyAbout about,
                              @RequestParam(value = "bannerFile", required = false) MultipartFile bannerFile,
                              RedirectAttributes redirectAttributes) {
        try {
            aboutService.update(about, bannerFile);
            redirectAttributes.addFlashAttribute("successMessage", "Data 'Siapa Kami' berhasil diperbarui dan telah diterapkan ke halaman depan!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal memperbarui data: " + e.getMessage());
        }
        return "redirect:/admin/about";
    }
}
