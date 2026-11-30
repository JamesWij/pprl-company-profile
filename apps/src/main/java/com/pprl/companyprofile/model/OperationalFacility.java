package com.pprl.companyprofile.model;

import jakarta.persistence.*;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Entity
@Table(name = "operational_facilities")
public class OperationalFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String tabKey; // e.g. "blok-pasir", "kinanti", "facility"

    @Column(nullable = false, length = 120)
    private String tabTitleId;

    @Column(nullable = false, length = 120)
    private String tabTitleEn;

    @Column(nullable = false, length = 150)
    private String headingId;

    @Column(nullable = false, length = 150)
    private String headingEn;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionEn;

    // Technical specifications (up to 4 specs)
    @Column(length = 100)
    private String spec1LabelId;
    @Column(length = 150)
    private String spec1ValueId;
    @Column(length = 100)
    private String spec1LabelEn;
    @Column(length = 150)
    private String spec1ValueEn;

    @Column(length = 100)
    private String spec2LabelId;
    @Column(length = 150)
    private String spec2ValueId;
    @Column(length = 100)
    private String spec2LabelEn;
    @Column(length = 150)
    private String spec2ValueEn;

    @Column(length = 100)
    private String spec3LabelId;
    @Column(length = 150)
    private String spec3ValueId;
    @Column(length = 100)
    private String spec3LabelEn;
    @Column(length = 150)
    private String spec3ValueEn;

    @Column(length = 100)
    private String spec4LabelId;
    @Column(length = 150)
    private String spec4ValueId;
    @Column(length = 100)
    private String spec4LabelEn;
    @Column(length = 150)
    private String spec4ValueEn;

    // Map card info
    @Column(length = 120)
    private String mapCardTitle = "Koordinat Operasional";

    @Column(length = 60)
    private String mapStatusPill = "ACTIVE PRODUCING";

    @Column(length = 100)
    private String mapPinLabel = "BLOK PASIR (KALTIM)";

    @Column(columnDefinition = "TEXT")
    private String mapEmbedUrl;

    @Column(nullable = false)
    private int sortOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    public OperationalFacility() {}

    public OperationalFacility(String tabKey, String tabTitleId, String tabTitleEn,
                               String headingId, String headingEn,
                               String descriptionId, String descriptionEn,
                               String mapCardTitle, String mapStatusPill, String mapPinLabel,
                               String mapEmbedUrl, int sortOrder) {
        this.tabKey = tabKey;
        this.tabTitleId = tabTitleId;
        this.tabTitleEn = tabTitleEn;
        this.headingId = headingId;
        this.headingEn = headingEn;
        this.descriptionId = descriptionId;
        this.descriptionEn = descriptionEn;
        this.mapCardTitle = mapCardTitle;
        this.mapStatusPill = mapStatusPill;
        this.mapPinLabel = mapPinLabel;
        this.mapEmbedUrl = mapEmbedUrl;
        this.sortOrder = sortOrder;
        this.active = true;
    }

    /**
     * Sanitizes user input if they accidentally pasted the whole <iframe> tag from Google Maps.
     * Extracts only the https://... URL from src="...".
     */
    public String getCleanMapEmbedUrl() {
        if (mapEmbedUrl == null || mapEmbedUrl.isBlank()) {
            return null;
        }
        String trimmed = mapEmbedUrl.trim();
        if (trimmed.toLowerCase().startsWith("<iframe")) {
            Pattern pattern = Pattern.compile("src=[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(trimmed);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return trimmed;
    }

    public String getTabTitle(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? tabTitleEn : tabTitleId;
    }

    public String getHeading(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? headingEn : headingId;
    }

    public String getDescription(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? descriptionEn : descriptionId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTabKey() { return tabKey; }
    public void setTabKey(String tabKey) { this.tabKey = tabKey; }

    public String getTabTitleId() { return tabTitleId; }
    public void setTabTitleId(String tabTitleId) { this.tabTitleId = tabTitleId; }

    public String getTabTitleEn() { return tabTitleEn; }
    public void setTabTitleEn(String tabTitleEn) { this.tabTitleEn = tabTitleEn; }

    public String getHeadingId() { return headingId; }
    public void setHeadingId(String headingId) { this.headingId = headingId; }

    public String getHeadingEn() { return headingEn; }
    public void setHeadingEn(String headingEn) { this.headingEn = headingEn; }

    public String getDescriptionId() { return descriptionId; }
    public void setDescriptionId(String descriptionId) { this.descriptionId = descriptionId; }

    public String getDescriptionEn() { return descriptionEn; }
    public void setDescriptionEn(String descriptionEn) { this.descriptionEn = descriptionEn; }

    public String getSpec1LabelId() { return spec1LabelId; }
    public void setSpec1LabelId(String spec1LabelId) { this.spec1LabelId = spec1LabelId; }
    public String getSpec1ValueId() { return spec1ValueId; }
    public void setSpec1ValueId(String spec1ValueId) { this.spec1ValueId = spec1ValueId; }
    public String getSpec1LabelEn() { return spec1LabelEn; }
    public void setSpec1LabelEn(String spec1LabelEn) { this.spec1LabelEn = spec1LabelEn; }
    public String getSpec1ValueEn() { return spec1ValueEn; }
    public void setSpec1ValueEn(String spec1ValueEn) { this.spec1ValueEn = spec1ValueEn; }

    public String getSpec2LabelId() { return spec2LabelId; }
    public void setSpec2LabelId(String spec2LabelId) { this.spec2LabelId = spec2LabelId; }
    public String getSpec2ValueId() { return spec2ValueId; }
    public void setSpec2ValueId(String spec2ValueId) { this.spec2ValueId = spec2ValueId; }
    public String getSpec2LabelEn() { return spec2LabelEn; }
    public void setSpec2LabelEn(String spec2LabelEn) { this.spec2LabelEn = spec2LabelEn; }
    public String getSpec2ValueEn() { return spec2ValueEn; }
    public void setSpec2ValueEn(String spec2ValueEn) { this.spec2ValueEn = spec2ValueEn; }

    public String getSpec3LabelId() { return spec3LabelId; }
    public void setSpec3LabelId(String spec3LabelId) { this.spec3LabelId = spec3LabelId; }
    public String getSpec3ValueId() { return spec3ValueId; }
    public void setSpec3ValueId(String spec3ValueId) { this.spec3ValueId = spec3ValueId; }
    public String getSpec3LabelEn() { return spec3LabelEn; }
    public void setSpec3LabelEn(String spec3LabelEn) { this.spec3LabelEn = spec3LabelEn; }
    public String getSpec3ValueEn() { return spec3ValueEn; }
    public void setSpec3ValueEn(String spec3ValueEn) { this.spec3ValueEn = spec3ValueEn; }

    public String getSpec4LabelId() { return spec4LabelId; }
    public void setSpec4LabelId(String spec4LabelId) { this.spec4LabelId = spec4LabelId; }
    public String getSpec4ValueId() { return spec4ValueId; }
    public void setSpec4ValueId(String spec4ValueId) { this.spec4ValueId = spec4ValueId; }
    public String getSpec4LabelEn() { return spec4LabelEn; }
    public void setSpec4LabelEn(String spec4LabelEn) { this.spec4LabelEn = spec4LabelEn; }
    public String getSpec4ValueEn() { return spec4ValueEn; }
    public void setSpec4ValueEn(String spec4ValueEn) { this.spec4ValueEn = spec4ValueEn; }

    public String getMapCardTitle() { return mapCardTitle; }
    public void setMapCardTitle(String mapCardTitle) { this.mapCardTitle = mapCardTitle; }

    public String getMapStatusPill() { return mapStatusPill; }
    public void setMapStatusPill(String mapStatusPill) { this.mapStatusPill = mapStatusPill; }

    public String getMapPinLabel() { return mapPinLabel; }
    public void setMapPinLabel(String mapPinLabel) { this.mapPinLabel = mapPinLabel; }

    public String getMapEmbedUrl() { return mapEmbedUrl; }
    public void setMapEmbedUrl(String mapEmbedUrl) { this.mapEmbedUrl = mapEmbedUrl; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
