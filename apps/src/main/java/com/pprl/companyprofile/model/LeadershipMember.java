package com.pprl.companyprofile.model;

import jakarta.persistence.*;
import java.util.Locale;

@Entity
@Table(name = "leadership_members")
public class LeadershipMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 120)
    private String roleId;

    @Column(nullable = false, length = 120)
    private String roleEn;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descriptionEn;

    @Column(length = 10)
    private String avatarInitials = "DR";

    @Column(length = 20)
    private String badgeColor = "forest"; // "forest", "red", "lime"

    @Column(length = 255)
    private String photoUrl;

    @Column(nullable = false)
    private int sortOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    public LeadershipMember() {}

    public LeadershipMember(String name, String roleId, String roleEn, 
                            String descriptionId, String descriptionEn, 
                            String avatarInitials, String badgeColor, int sortOrder) {
        this.name = name;
        this.roleId = roleId;
        this.roleEn = roleEn;
        this.descriptionId = descriptionId;
        this.descriptionEn = descriptionEn;
        this.avatarInitials = avatarInitials;
        this.badgeColor = badgeColor;
        this.sortOrder = sortOrder;
        this.active = true;
    }

    public String getRole(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? roleEn : roleId;
    }

    public String getDescription(Locale locale) {
        return (locale != null && "en".equalsIgnoreCase(locale.getLanguage())) ? descriptionEn : descriptionId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRoleId() { return roleId; }
    public void setRoleId(String roleId) { this.roleId = roleId; }

    public String getRoleEn() { return roleEn; }
    public void setRoleEn(String roleEn) { this.roleEn = roleEn; }

    public String getDescriptionId() { return descriptionId; }
    public void setDescriptionId(String descriptionId) { this.descriptionId = descriptionId; }

    public String getDescriptionEn() { return descriptionEn; }
    public void setDescriptionEn(String descriptionEn) { this.descriptionEn = descriptionEn; }

    public String getAvatarInitials() { return avatarInitials; }
    public void setAvatarInitials(String avatarInitials) { this.avatarInitials = avatarInitials; }

    public String getBadgeColor() { return badgeColor; }
    public void setBadgeColor(String badgeColor) { this.badgeColor = badgeColor; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
