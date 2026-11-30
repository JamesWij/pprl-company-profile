package com.pprl.companyprofile.service;

import com.pprl.companyprofile.model.CompanyAbout;
import com.pprl.companyprofile.repository.CompanyAboutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class CompanyAboutService {

    private final CompanyAboutRepository aboutRepository;
    private final FileStorageService fileStorageService;

    public CompanyAboutService(CompanyAboutRepository aboutRepository, FileStorageService fileStorageService) {
        this.aboutRepository = aboutRepository;
        this.fileStorageService = fileStorageService;
    }

    public CompanyAbout getOrCreate() {
        return aboutRepository.findAll().stream().findFirst().orElseGet(() -> {
            CompanyAbout about = new CompanyAbout();
            about.setTagId("Siapa Kami");
            about.setTagEn("About Us");
            about.setTitleId("Pilar Eksplorasi & Produksi Migas Nasional");
            about.setTitleEn("Pillar of National Oil & Gas Exploration & Production");
            about.setP1Id("Pasir Petroleum Resources Limited (PPRL) beroperasi sebagai Kontraktor Kontrak Kerja Sama (KKKS) yang bermitra dengan SKK Migas untuk mengoptimalkan potensi hidrokarbon di wilayah cekungan strategis Kalimantan Timur.");
            about.setP1En("Pasir Petroleum Resources Limited (PPRL) operates as a Production Sharing Contract Contractor (KKKS) partnering with SKK Migas to optimize hydrocarbon potential in East Kalimantan's strategic basins.");
            about.setP2Id("Sejak penandatanganan Production Sharing Contract (PSC) dan penemuan cadangan komersial melalui sumur eksplorasi Kinanti, kami terus berinvestasi pada teknologi pengeboran modern dan pemberdayaan masyarakat lokal.");
            about.setP2En("Since the signing of the Production Sharing Contract (PSC) and the commercial discovery via the Kinanti exploration well, we have continuously invested in advanced drilling technology and local community empowerment.");
            about.setFeat1TitleId("Kepatuhan Good Corporate Governance");
            about.setFeat1TitleEn("Good Corporate Governance Compliance");
            about.setFeat1DescId("Transparansi penuh dalam setiap rantai nilai operasional dan komersial.");
            about.setFeat1DescEn("Full transparency across every operational and commercial value chain.");
            about.setFeat2TitleId("Keselamatan Kerja Tanpa Kompromi");
            about.setFeat2TitleEn("Uncompromising Occupational Safety");
            about.setFeat2DescId("Penerapan prinsip Zero Harm untuk seluruh personil dan mitra kerja.");
            about.setFeat2DescEn("Application of Zero Harm principle for all personnel and operational partners.");
            about.setBadgeTitleId("Blok Pasir, Kalimantan Timur");
            about.setBadgeTitleEn("Pasir Block, East Kalimantan");
            about.setBadgeDescId("Pusat operasi hulu migas terintegrasi mencakup eksplorasi, pemrosesan, dan lifting.");
            about.setBadgeDescEn("Integrated upstream oil and gas operations hub covering exploration, processing, and lifting.");
            about.setBannerImageUrl("/assets/hero_facility.jpg");
            return aboutRepository.save(about);
        });
    }

    @Transactional
    public CompanyAbout update(CompanyAbout form, MultipartFile bannerFile) throws IOException {
        CompanyAbout current = getOrCreate();
        current.setTagId(form.getTagId());
        current.setTagEn(form.getTagEn());
        current.setTitleId(form.getTitleId());
        current.setTitleEn(form.getTitleEn());
        current.setP1Id(form.getP1Id());
        current.setP1En(form.getP1En());
        current.setP2Id(form.getP2Id());
        current.setP2En(form.getP2En());
        current.setFeat1TitleId(form.getFeat1TitleId());
        current.setFeat1TitleEn(form.getFeat1TitleEn());
        current.setFeat1DescId(form.getFeat1DescId());
        current.setFeat1DescEn(form.getFeat1DescEn());
        current.setFeat2TitleId(form.getFeat2TitleId());
        current.setFeat2TitleEn(form.getFeat2TitleEn());
        current.setFeat2DescId(form.getFeat2DescId());
        current.setFeat2DescEn(form.getFeat2DescEn());
        current.setBadgeTitleId(form.getBadgeTitleId());
        current.setBadgeTitleEn(form.getBadgeTitleEn());
        current.setBadgeDescId(form.getBadgeDescId());
        current.setBadgeDescEn(form.getBadgeDescEn());

        if (bannerFile != null && !bannerFile.isEmpty()) {
            String uploadedUrl = fileStorageService.storeFile(bannerFile, "about");
            current.setBannerImageUrl(uploadedUrl);
        } else if (form.getBannerImageUrl() != null && !form.getBannerImageUrl().isBlank()) {
            current.setBannerImageUrl(form.getBannerImageUrl());
        }

        return aboutRepository.save(current);
    }
}
