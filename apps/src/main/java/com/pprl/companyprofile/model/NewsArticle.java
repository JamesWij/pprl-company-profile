package com.pprl.companyprofile.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

@Entity
@Table(name = "news_articles")
public class NewsArticle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String titleId;

    @Column(nullable = false, length = 255)
    private String titleEn;

    @Column(columnDefinition = "TEXT")
    private String summaryId;

    @Column(columnDefinition = "TEXT")
    private String summaryEn;

    @Column(columnDefinition = "TEXT")
    private String contentId;

    @Column(columnDefinition = "TEXT")
    private String contentEn;

    @Column(nullable = false, length = 50)
    private String category; // e.g. "Operasional", "K3LL & Lingkungan", "CSR Paser"

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private LocalDate publishedDate;

    @Column(nullable = false)
    private boolean published = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public NewsArticle() {}

    public NewsArticle(String titleId, String titleEn, String summaryId, String summaryEn, 
                       String category, String imageUrl, LocalDate publishedDate) {
        this.titleId = titleId;
        this.titleEn = titleEn;
        this.summaryId = summaryId;
        this.summaryEn = summaryEn;
        this.contentId = summaryId;
        this.contentEn = summaryEn;
        this.category = category;
        this.imageUrl = imageUrl;
        this.publishedDate = publishedDate;
        this.published = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public String getTitle(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? titleEn : titleId;
    }

    public String getSummary(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? summaryEn : summaryId;
    }

    public String getContent(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? contentEn : contentId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitleId() { return titleId; }
    public void setTitleId(String titleId) { this.titleId = titleId; }

    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }

    public String getSummaryId() { return summaryId; }
    public void setSummaryId(String summaryId) { this.summaryId = summaryId; }

    public String getSummaryEn() { return summaryEn; }
    public void setSummaryEn(String summaryEn) { this.summaryEn = summaryEn; }

    public String getContentId() { return contentId; }
    public void setContentId(String contentId) { this.contentId = contentId; }

    public String getContentEn() { return contentEn; }
    public void setContentEn(String contentEn) { this.contentEn = contentEn; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }

    public boolean isPublished() { return published; }
    public void setPublished(boolean published) { this.published = published; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
