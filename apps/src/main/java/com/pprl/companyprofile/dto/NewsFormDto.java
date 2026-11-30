package com.pprl.companyprofile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class NewsFormDto {

    private Long id;

    @NotBlank(message = "Judul (Indonesia) wajib diisi")
    private String titleId;

    @NotBlank(message = "Judul (Inggris) wajib diisi")
    private String titleEn;

    @NotBlank(message = "Ringkasan (Indonesia) wajib diisi")
    private String summaryId;

    @NotBlank(message = "Ringkasan (Inggris) wajib diisi")
    private String summaryEn;

    private String contentId;
    private String contentEn;

    @NotBlank(message = "Kategori wajib dipilih")
    private String category;

    private String imageUrl;

    @NotNull(message = "Tanggal publikasi wajib diisi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate publishedDate = LocalDate.now();

    private boolean published = true;

    public NewsFormDto() {}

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
}
