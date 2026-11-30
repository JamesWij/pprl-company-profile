package com.pprl.companyprofile.controller;

import com.pprl.companyprofile.model.CompanyMetric;
import com.pprl.companyprofile.service.CompanyMetricService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/metrics")
public class AdminMetricController {

    private final CompanyMetricService metricService;

    public AdminMetricController(CompanyMetricService metricService) {
        this.metricService = metricService;
    }

    @GetMapping
    public String listMetrics(Model model) {
        model.addAttribute("metrics", metricService.getAllMetrics());
        return "admin/metrics-form";
    }

    @PostMapping("/update/{id}")
    public String updateMetric(@PathVariable Long id,
                               @RequestParam String value,
                               @RequestParam String unitId,
                               @RequestParam String unitEn,
                               @RequestParam String labelId,
                               @RequestParam String labelEn,
                               RedirectAttributes redirectAttributes) {
        metricService.getById(id).ifPresent(metric -> {
            metric.setValue(value);
            metric.setUnitId(unitId);
            metric.setUnitEn(unitEn);
            metric.setLabelId(labelId);
            metric.setLabelEn(labelEn);
            metricService.save(metric);
        });
        redirectAttributes.addFlashAttribute("successMessage", "Metriks operasional berhasil diperbarui.");
        return "redirect:/admin/metrics";
    }

    @PostMapping("/add")
    public String addMetric(@RequestParam String metricKey,
                            @RequestParam String value,
                            @RequestParam(defaultValue = "") String unitId,
                            @RequestParam(defaultValue = "") String unitEn,
                            @RequestParam String labelId,
                            @RequestParam String labelEn,
                            @RequestParam(defaultValue = "0") int sortOrder,
                            @RequestParam(defaultValue = "") String colorClass,
                            RedirectAttributes redirectAttributes) {
        CompanyMetric metric = new CompanyMetric();
        metric.setMetricKey(metricKey.toUpperCase().trim().replace(" ", "_"));
        metric.setValue(value);
        metric.setUnitId(unitId);
        metric.setUnitEn(unitEn);
        metric.setLabelId(labelId);
        metric.setLabelEn(labelEn);
        metric.setSortOrder(sortOrder);
        metric.setColorClass(colorClass);
        metricService.save(metric);
        redirectAttributes.addFlashAttribute("successMessage", "Metriks operasional baru berhasil ditambahkan.");
        return "redirect:/admin/metrics";
    }

    @PostMapping("/delete/{id}")
    public String deleteMetric(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        metricService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Metrik operasional berhasil dihapus.");
        return "redirect:/admin/metrics";
    }
}
