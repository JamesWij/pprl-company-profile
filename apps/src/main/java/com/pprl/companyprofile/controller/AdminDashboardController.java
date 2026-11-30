package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.service.CompanyMetricService;
import com.pprl.companyprofile.service.ContactInquiryService;
import com.pprl.companyprofile.service.HsePillarService;
import com.pprl.companyprofile.service.LeadershipService;
import com.pprl.companyprofile.service.NewsArticleService;
import com.pprl.companyprofile.service.OperationalFacilityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    private final NewsArticleService newsService;
    private final ContactInquiryService inquiryService;
    private final CompanyMetricService metricService;
    private final LeadershipService leadershipService;
    private final HsePillarService hsePillarService;
    private final OperationalFacilityService facilityService;

    public AdminDashboardController(NewsArticleService newsService,
                                    ContactInquiryService inquiryService,
                                    CompanyMetricService metricService,
                                    LeadershipService leadershipService,
                                    HsePillarService hsePillarService,
                                    OperationalFacilityService facilityService) {
        this.newsService = newsService;
        this.inquiryService = inquiryService;
        this.metricService = metricService;
        this.leadershipService = leadershipService;
        this.hsePillarService = hsePillarService;
        this.facilityService = facilityService;
    }

    @GetMapping({"/admin", "/admin/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalNews", newsService.countPublished());
        model.addAttribute("totalInquiries", inquiryService.countTotal());
        model.addAttribute("unreadInquiries", inquiryService.countUnread());
        model.addAttribute("recentInquiries", inquiryService.getAllInquiries().stream().limit(5).toList());
        model.addAttribute("metrics", metricService.getAllMetrics());
        model.addAttribute("totalLeaders", leadershipService.getAllLeaders().size());
        model.addAttribute("totalHse", hsePillarService.getAllPillars().size());
        model.addAttribute("totalFacilities", facilityService.getAllFacilities().size());
        return "admin/dashboard";
    }
}
