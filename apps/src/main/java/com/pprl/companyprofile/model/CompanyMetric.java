package com.pprl.companyprofile.model;

import jakarta.persistence.*;
import java.util.Locale;

@Entity
@Table(name = "company_metrics")
public class CompanyMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String metricKey; // e.g. "SAFE_HOURS", "CONCESSION_AREA", "COMPLIANCE", "CERTIFICATION"

    @Column(name = "display_value", nullable = false, length = 50)
    private String value; // e.g. "5.2M+", "1,240", "100%", "ISO"

    @Column(length = 30)
    private String unitId; // e.g. "Jam", "km²", "Patuh", "14001/45001"

    @Column(length = 30)
    private String unitEn; // e.g. "Hours", "km²", "Compliant", "14001/45001"

    @Column(nullable = false, length = 150)
    private String labelId; // e.g. "Jam Kerja Selamat (Zero LTI)"

    @Column(nullable = false, length = 150)
    private String labelEn; // e.g. "Safe Work Hours (Zero LTI)"

    @Column(nullable = false)
    private int sortOrder = 0;

    @Column(length = 20)
    private String colorClass; // "red", "green", ""

    public CompanyMetric() {}

    public CompanyMetric(String metricKey, String value, String unitId, String unitEn, 
                         String labelId, String labelEn, int sortOrder, String colorClass) {
        this.metricKey = metricKey;
        this.value = value;
        this.unitId = unitId;
        this.unitEn = unitEn;
        this.labelId = labelId;
        this.labelEn = labelEn;
        this.sortOrder = sortOrder;
        this.colorClass = colorClass;
    }

    public String getUnit(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? unitEn : unitId;
    }

    public String getLabel(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? labelEn : labelId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMetricKey() { return metricKey; }
    public void setMetricKey(String metricKey) { this.metricKey = metricKey; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public String getUnitId() { return unitId; }
    public void setUnitId(String unitId) { this.unitId = unitId; }

    public String getUnitEn() { return unitEn; }
    public void setUnitEn(String unitEn) { this.unitEn = unitEn; }

    public String getLabelId() { return labelId; }
    public void setLabelId(String labelId) { this.labelId = labelId; }

    public String getLabelEn() { return labelEn; }
    public void setLabelEn(String labelEn) { this.labelEn = labelEn; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }

    public String getColorClass() { return colorClass; }
    public void setColorClass(String colorClass) { this.colorClass = colorClass; }
}
