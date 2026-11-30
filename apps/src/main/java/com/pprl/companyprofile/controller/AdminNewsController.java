package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.dto.NewsFormDto;
import com.pprl.companyprofile.model.NewsArticle;
import com.pprl.companyprofile.service.NewsArticleService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.pprl.companyprofile.service.FileStorageService;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/news")
public class AdminNewsController {

    private final NewsArticleService newsService;
    private final FileStorageService fileStorageService;

    public AdminNewsController(NewsArticleService newsService, FileStorageService fileStorageService) {
        this.newsService = newsService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping
    public String listNews(Model model) {
        model.addAttribute("articles", newsService.getAllNewsForAdmin());
        return "admin/news-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        if (!model.containsAttribute("newsForm")) {
            model.addAttribute("newsForm", new NewsFormDto());
        }
        model.addAttribute("isNew", true);
        return "admin/news-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        NewsArticle article = newsService.getById(id).orElse(null);
        if (article == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Artikel berita tidak ditemukan.");
            return "redirect:/admin/news";
        }

        NewsFormDto dto = new NewsFormDto();
        dto.setId(article.getId());
        dto.setTitleId(article.getTitleId());
        dto.setTitleEn(article.getTitleEn());
        dto.setSummaryId(article.getSummaryId());
        dto.setSummaryEn(article.getSummaryEn());
        dto.setContentId(article.getContentId());
        dto.setContentEn(article.getContentEn());
        dto.setCategory(article.getCategory());
        dto.setImageUrl(article.getImageUrl());
        dto.setPublishedDate(article.getPublishedDate());
        dto.setPublished(article.isPublished());

        model.addAttribute("newsForm", dto);
        model.addAttribute("isNew", false);
        return "admin/news-form";
    }

    @PostMapping("/save")
    public String saveNews(@Valid @ModelAttribute("newsForm") NewsFormDto form,
                           BindingResult result,
                           @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                           RedirectAttributes redirectAttributes,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isNew", form.getId() == null);
            return "admin/news-form";
        }

        NewsArticle article = (form.getId() != null) 
                ? newsService.getById(form.getId()).orElse(new NewsArticle())
                : new NewsArticle();

        // Handle File Upload if provided
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String uploadedUrl = fileStorageService.storeFile(imageFile, "news");
                // If replacing an old uploaded image, optionally delete old one
                if (article.getImageUrl() != null && article.getImageUrl().startsWith("/uploads/")) {
                    fileStorageService.deleteFile(article.getImageUrl());
                }
                article.setImageUrl(uploadedUrl);
            } catch (Exception e) {
                model.addAttribute("errorMessage", "Gagal mengunggah gambar: " + e.getMessage());
                model.addAttribute("isNew", form.getId() == null);
                return "admin/news-form";
            }
        } else if (form.getImageUrl() != null && !form.getImageUrl().isBlank()) {
            article.setImageUrl(form.getImageUrl().trim());
        } else if (article.getImageUrl() == null || article.getImageUrl().isBlank()) {
            article.setImageUrl("/assets/hero_facility.jpg");
        }

        article.setTitleId(form.getTitleId());
        article.setTitleEn(form.getTitleEn());
        article.setSummaryId(form.getSummaryId());
        article.setSummaryEn(form.getSummaryEn());
        article.setContentId(form.getContentId());
        article.setContentEn(form.getContentEn());
        article.setCategory(form.getCategory());
        article.setPublishedDate(form.getPublishedDate());
        article.setPublished(form.isPublished());

        newsService.save(article);
        redirectAttributes.addFlashAttribute("successMessage", "Artikel berita berhasil disimpan.");
        return "redirect:/admin/news";
    }

    @PostMapping("/delete/{id}")
    public String deleteNews(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        newsService.getById(id).ifPresent(article -> {
            if (article.getImageUrl() != null && article.getImageUrl().startsWith("/uploads/")) {
                fileStorageService.deleteFile(article.getImageUrl());
            }
        });
        newsService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Artikel berita berhasil dihapus.");
        return "redirect:/admin/news";
    }
}
