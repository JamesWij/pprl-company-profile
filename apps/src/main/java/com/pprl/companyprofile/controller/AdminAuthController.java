package com.pprl.companyprofile.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminAuthController {

    @GetMapping("/admin/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
            return "redirect:/admin/dashboard";
        }

        if (error != null) {
            model.addAttribute("errorMessage", "Username atau password salah. Silakan coba lagi.");
        }
        if (logout != null) {
            model.addAttribute("successMessage", "Anda telah berhasil logout dari sesi CMS.");
        }
        return "admin/login";
    }
}
