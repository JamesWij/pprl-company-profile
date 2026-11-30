package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.dto.ContactFormDto;
import com.pprl.companyprofile.model.ContactInquiry;
import com.pprl.companyprofile.model.NewsArticle;
import com.pprl.companyprofile.service.CompanyAboutService;
import com.pprl.companyprofile.service.CompanyMetricService;
import com.pprl.companyprofile.service.CompanyVisionMissionService;
import com.pprl.companyprofile.service.ContactInquiryService;
import com.pprl.companyprofile.service.HsePillarService;
import com.pprl.companyprofile.service.LeadershipService;
import com.pprl.companyprofile.service.NewsArticleService;
import com.pprl.companyprofile.service.OperationalFacilityService;
import jakarta.validation.Valid;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;

@Controller
public class WebController {

    private final NewsArticleService newsService;
    private final CompanyMetricService metricService;
    private final ContactInquiryService inquiryService;
    private final LeadershipService leadershipService;
    private final HsePillarService hsePillarService;
    private final OperationalFacilityService facilityService;
    private final CompanyAboutService aboutService;
    private final CompanyVisionMissionService visionMissionService;

    public WebController(NewsArticleService newsService,
                         CompanyMetricService metricService,
                         ContactInquiryService inquiryService,
                         LeadershipService leadershipService,
                         HsePillarService hsePillarService,
                         OperationalFacilityService facilityService,
                         CompanyAboutService aboutService,
                         CompanyVisionMissionService visionMissionService) {
        this.newsService = newsService;
        this.metricService = metricService;
        this.inquiryService = inquiryService;
        this.leadershipService = leadershipService;
        this.hsePillarService = hsePillarService;
        this.facilityService = facilityService;
        this.aboutService = aboutService;
        this.visionMissionService = visionMissionService;
    }

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        Locale currentLocale = LocaleContextHolder.getLocale();
        model.addAttribute("currentLang", currentLocale.getLanguage());
        model.addAttribute("about", aboutService.getOrCreate());
        model.addAttribute("visionMission", visionMissionService.getOrCreate());
        model.addAttribute("metrics", metricService.getAllMetrics());
        model.addAttribute("latestNews", newsService.getTop3PublishedNews());
        model.addAttribute("leaders", leadershipService.getActiveLeaders());
        model.addAttribute("hsePillars", hsePillarService.getActivePillars());
        model.addAttribute("facilities", facilityService.getActiveFacilities());
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactFormDto());
        }
        return "index";
    }

    @GetMapping("/news/{id}")
    public String newsDetail(@PathVariable Long id, Model model) {
        NewsArticle article = newsService.getById(id)
                .orElse(null);
        if (article == null || !article.isPublished()) {
            return "redirect:/#news";
        }
        Locale currentLocale = LocaleContextHolder.getLocale();
        model.addAttribute("currentLang", currentLocale.getLanguage());
        model.addAttribute("article", article);
        model.addAttribute("recentNews", newsService.getTop3PublishedNews());
        return "news-detail";
    }

    @PostMapping("/contact")
    public String submitContact(@Valid @ModelAttribute("contactForm") ContactFormDto form,
                                BindingResult result,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.contactForm", result);
            redirectAttributes.addFlashAttribute("contactForm", form);
            redirectAttributes.addFlashAttribute("errorMessage", "Mohon periksa kembali isian formulir kontak Anda.");
            return "redirect:/#contact";
        }

        ContactInquiry inquiry = new ContactInquiry(
                form.getFullName(),
                form.getEmail(),
                form.getPhone(),
                form.getSubject(),
                form.getMessage()
        );
        inquiryService.save(inquiry);

        redirectAttributes.addFlashAttribute("successMessage", 
                "Terima kasih atas pesan Anda. Tim komunikasi korporat PPRL akan segera menghubungi Anda.");
        return "redirect:/#contact";
    }
}
