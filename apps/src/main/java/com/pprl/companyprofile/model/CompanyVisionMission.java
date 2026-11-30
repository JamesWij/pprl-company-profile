package com.pprl.companyprofile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "company_vision_mission")
public class CompanyVisionMission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String visionTitleId;

    private String visionTitleEn;

    @Column(length = 2000, nullable = false)
    private String visionDescId;

    @Column(length = 2000)
    private String visionDescEn;

    @Column(nullable = false)
    private String missionTitleId;

    private String missionTitleEn;

    @Column(length = 2000, nullable = false)
    private String missionDescId;

    @Column(length = 2000)
    private String missionDescEn;

    private String coreValuesTitleId;
    private String coreValuesTitleEn;

    private String coreValue1TitleId;
    private String coreValue1TitleEn;

    @Column(length = 1000)
    private String coreValue1DescId;

    @Column(length = 1000)
    private String coreValue1DescEn;

    private String coreValue2TitleId;
    private String coreValue2TitleEn;

    @Column(length = 1000)
    private String coreValue2DescId;

    @Column(length = 1000)
    private String coreValue2DescEn;

    private String coreValue3TitleId;
    private String coreValue3TitleEn;

    @Column(length = 1000)
    private String coreValue3DescId;

    @Column(length = 1000)
    private String coreValue3DescEn;

    public CompanyVisionMission() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisionTitleId() {
        return visionTitleId;
    }

    public void setVisionTitleId(String visionTitleId) {
        this.visionTitleId = visionTitleId;
    }

    public String getVisionTitleEn() {
        return visionTitleEn;
    }

    public void setVisionTitleEn(String visionTitleEn) {
        this.visionTitleEn = visionTitleEn;
    }

    public String getVisionDescId() {
        return visionDescId;
    }

    public void setVisionDescId(String visionDescId) {
        this.visionDescId = visionDescId;
    }

    public String getVisionDescEn() {
        return visionDescEn;
    }

    public void setVisionDescEn(String visionDescEn) {
        this.visionDescEn = visionDescEn;
    }

    public String getMissionTitleId() {
        return missionTitleId;
    }

    public void setMissionTitleId(String missionTitleId) {
        this.missionTitleId = missionTitleId;
    }

    public String getMissionTitleEn() {
        return missionTitleEn;
    }

    public void setMissionTitleEn(String missionTitleEn) {
        this.missionTitleEn = missionTitleEn;
    }

    public String getMissionDescId() {
        return missionDescId;
    }

    public void setMissionDescId(String missionDescId) {
        this.missionDescId = missionDescId;
    }

    public String getMissionDescEn() {
        return missionDescEn;
    }

    public void setMissionDescEn(String missionDescEn) {
        this.missionDescEn = missionDescEn;
    }

    public String getCoreValuesTitleId() {
        return coreValuesTitleId;
    }

    public void setCoreValuesTitleId(String coreValuesTitleId) {
        this.coreValuesTitleId = coreValuesTitleId;
    }

    public String getCoreValuesTitleEn() {
        return coreValuesTitleEn;
    }

    public void setCoreValuesTitleEn(String coreValuesTitleEn) {
        this.coreValuesTitleEn = coreValuesTitleEn;
    }

    public String getCoreValue1TitleId() {
        return coreValue1TitleId;
    }

    public void setCoreValue1TitleId(String coreValue1TitleId) {
        this.coreValue1TitleId = coreValue1TitleId;
    }

    public String getCoreValue1TitleEn() {
        return coreValue1TitleEn;
    }

    public void setCoreValue1TitleEn(String coreValue1TitleEn) {
        this.coreValue1TitleEn = coreValue1TitleEn;
    }

    public String getCoreValue1DescId() {
        return coreValue1DescId;
    }

    public void setCoreValue1DescId(String coreValue1DescId) {
        this.coreValue1DescId = coreValue1DescId;
    }

    public String getCoreValue1DescEn() {
        return coreValue1DescEn;
    }

    public void setCoreValue1DescEn(String coreValue1DescEn) {
        this.coreValue1DescEn = coreValue1DescEn;
    }

    public String getCoreValue2TitleId() {
        return coreValue2TitleId;
    }

    public void setCoreValue2TitleId(String coreValue2TitleId) {
        this.coreValue2TitleId = coreValue2TitleId;
    }

    public String getCoreValue2TitleEn() {
        return coreValue2TitleEn;
    }

    public void setCoreValue2TitleEn(String coreValue2TitleEn) {
        this.coreValue2TitleEn = coreValue2TitleEn;
    }

    public String getCoreValue2DescId() {
        return coreValue2DescId;
    }

    public void setCoreValue2DescId(String coreValue2DescId) {
        this.coreValue2DescId = coreValue2DescId;
    }

    public String getCoreValue2DescEn() {
        return coreValue2DescEn;
    }

    public void setCoreValue2DescEn(String coreValue2DescEn) {
        this.coreValue2DescEn = coreValue2DescEn;
    }

    public String getCoreValue3TitleId() {
        return coreValue3TitleId;
    }

    public void setCoreValue3TitleId(String coreValue3TitleId) {
        this.coreValue3TitleId = coreValue3TitleId;
    }

    public String getCoreValue3TitleEn() {
        return coreValue3TitleEn;
    }

    public void setCoreValue3TitleEn(String coreValue3TitleEn) {
        this.coreValue3TitleEn = coreValue3TitleEn;
    }

    public String getCoreValue3DescId() {
        return coreValue3DescId;
    }

    public void setCoreValue3DescId(String coreValue3DescId) {
        this.coreValue3DescId = coreValue3DescId;
    }

    public String getCoreValue3DescEn() {
        return coreValue3DescEn;
    }

    public void setCoreValue3DescEn(String coreValue3DescEn) {
        this.coreValue3DescEn = coreValue3DescEn;
    }
}
