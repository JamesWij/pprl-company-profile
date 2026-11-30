package com.pprl.companyprofile.model;

import jakarta.persistence.*;
import java.util.Locale;

@Entity
@Table(name = "hse_pillars")
public class HsePillar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titleId;

    @Column(nullable = false, length = 150)
    private String titleEn;

    @Column(length = 20)
    private String icon = "🛡️";

    @Column(length = 20)
    private String themeColor = "forest"; // "red", "forest", "lime"

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionEn;

    @Column(length = 100)
    private String metricHighlight; // e.g. "Zero LTI", "ISO 14001:2015", "5.2M+ Jam Selamat"

    @Column(nullable = false)
    private int sortOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    public HsePillar() {}

    public HsePillar(String titleId, String titleEn, String icon, String themeColor,
                     String descriptionId, String descriptionEn, String metricHighlight, int sortOrder) {
        this.titleId = titleId;
        this.titleEn = titleEn;
        this.icon = icon;
        this.themeColor = themeColor;
        this.descriptionId = descriptionId;
        this.descriptionEn = descriptionEn;
        this.metricHighlight = metricHighlight;
        this.sortOrder = sortOrder;
        this.active = true;
    }

    public String getTitle(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? titleEn : titleId;
    }

    public String getDescription(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? descriptionEn : descriptionId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitleId() { return titleId; }
    public void setTitleId(String titleId) { this.titleId = titleId; }

    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getThemeColor() { return themeColor; }
    public void setThemeColor(String themeColor) { this.themeColor = themeColor; }

    public String getDescriptionId() { return descriptionId; }
    public void setDescriptionId(String descriptionId) { this.descriptionId = descriptionId; }

    public String getDescriptionEn() { return descriptionEn; }
    public void setDescriptionEn(String descriptionEn) { this.descriptionEn = descriptionEn; }

    public String getMetricHighlight() { return metricHighlight; }
    public void setMetricHighlight(String metricHighlight) { this.metricHighlight = metricHighlight; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
