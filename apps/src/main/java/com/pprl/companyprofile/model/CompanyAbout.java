package com.pprl.companyprofile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "company_about")
public class CompanyAbout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tagId;

    private String tagEn;

    @Column(nullable = false)
    private String titleId;

    private String titleEn;

    @Column(length = 2000, nullable = false)
    private String p1Id;

    @Column(length = 2000)
    private String p1En;

    @Column(length = 2000, nullable = false)
    private String p2Id;

    @Column(length = 2000)
    private String p2En;

    private String feat1TitleId;
    private String feat1TitleEn;

    @Column(length = 1000)
    private String feat1DescId;

    @Column(length = 1000)
    private String feat1DescEn;

    private String feat2TitleId;
    private String feat2TitleEn;

    @Column(length = 1000)
    private String feat2DescId;

    @Column(length = 1000)
    private String feat2DescEn;

    private String badgeTitleId;
    private String badgeTitleEn;

    @Column(length = 1000)
    private String badgeDescId;

    @Column(length = 1000)
    private String badgeDescEn;

    private String bannerImageUrl;

    public CompanyAbout() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTagId() {
        return tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public String getTagEn() {
        return tagEn;
    }

    public void setTagEn(String tagEn) {
        this.tagEn = tagEn;
    }

    public String getTitleId() {
        return titleId;
    }

    public void setTitleId(String titleId) {
        this.titleId = titleId;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public String getP1Id() {
        return p1Id;
    }

    public void setP1Id(String p1Id) {
        this.p1Id = p1Id;
    }

    public String getP1En() {
        return p1En;
    }

    public void setP1En(String p1En) {
        this.p1En = p1En;
    }

    public String getP2Id() {
        return p2Id;
    }

    public void setP2Id(String p2Id) {
        this.p2Id = p2Id;
    }

    public String getP2En() {
        return p2En;
    }

    public void setP2En(String p2En) {
        this.p2En = p2En;
    }

    public String getFeat1TitleId() {
        return feat1TitleId;
    }

    public void setFeat1TitleId(String feat1TitleId) {
        this.feat1TitleId = feat1TitleId;
    }

    public String getFeat1TitleEn() {
        return feat1TitleEn;
    }

    public void setFeat1TitleEn(String feat1TitleEn) {
        this.feat1TitleEn = feat1TitleEn;
    }

    public String getFeat1DescId() {
        return feat1DescId;
    }

    public void setFeat1DescId(String feat1DescId) {
        this.feat1DescId = feat1DescId;
    }

    public String getFeat1DescEn() {
        return feat1DescEn;
    }

    public void setFeat1DescEn(String feat1DescEn) {
        this.feat1DescEn = feat1DescEn;
    }

    public String getFeat2TitleId() {
        return feat2TitleId;
    }

    public void setFeat2TitleId(String feat2TitleId) {
        this.feat2TitleId = feat2TitleId;
    }

    public String getFeat2TitleEn() {
        return feat2TitleEn;
    }

    public void setFeat2TitleEn(String feat2TitleEn) {
        this.feat2TitleEn = feat2TitleEn;
    }

    public String getFeat2DescId() {
        return feat2DescId;
    }

    public void setFeat2DescId(String feat2DescId) {
        this.feat2DescId = feat2DescId;
    }

    public String getFeat2DescEn() {
        return feat2DescEn;
    }

    public void setFeat2DescEn(String feat2DescEn) {
        this.feat2DescEn = feat2DescEn;
    }

    public String getBadgeTitleId() {
        return badgeTitleId;
    }

    public void setBadgeTitleId(String badgeTitleId) {
        this.badgeTitleId = badgeTitleId;
    }

    public String getBadgeTitleEn() {
        return badgeTitleEn;
    }

    public void setBadgeTitleEn(String badgeTitleEn) {
        this.badgeTitleEn = badgeTitleEn;
    }

    public String getBadgeDescId() {
        return badgeDescId;
    }

    public void setBadgeDescId(String badgeDescId) {
        this.badgeDescId = badgeDescId;
    }

    public String getBadgeDescEn() {
        return badgeDescEn;
    }

    public void setBadgeDescEn(String badgeDescEn) {
        this.badgeDescEn = badgeDescEn;
    }

    public String getBannerImageUrl() {
        return bannerImageUrl;
    }

    public void setBannerImageUrl(String bannerImageUrl) {
        this.bannerImageUrl = bannerImageUrl;
    }
}
