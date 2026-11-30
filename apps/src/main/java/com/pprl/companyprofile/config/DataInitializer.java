package com.pprl.companyprofile.config;

import com.pprl.companyprofile.model.CompanyMetric;
import com.pprl.companyprofile.model.HsePillar;
import com.pprl.companyprofile.model.LeadershipMember;
import com.pprl.companyprofile.model.NewsArticle;
import com.pprl.companyprofile.model.User;
import com.pprl.companyprofile.repository.CompanyMetricRepository;
import com.pprl.companyprofile.repository.HsePillarRepository;
import com.pprl.companyprofile.repository.LeadershipRepository;
import com.pprl.companyprofile.repository.NewsArticleRepository;
import com.pprl.companyprofile.repository.UserRepository;
import com.pprl.companyprofile.service.CompanyAboutService;
import com.pprl.companyprofile.service.CompanyVisionMissionService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

import com.pprl.companyprofile.model.OperationalFacility;
import com.pprl.companyprofile.repository.OperationalFacilityRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CompanyMetricRepository metricRepository;
    private final NewsArticleRepository newsRepository;
    private final LeadershipRepository leadershipRepository;
    private final HsePillarRepository hsePillarRepository;
    private final OperationalFacilityRepository facilityRepository;
    private final CompanyAboutService aboutService;
    private final CompanyVisionMissionService visionMissionService;
    private final PasswordEncoder passwordEncoder;

    @Value("${pprl.admin.initial-username:admin}")
    private String adminUsername;

    @Value("${pprl.admin.initial-password:AdminPPRL2026!}")
    private String adminPassword;

    @Value("${pprl.admin.initial-email:admin@pasirpetroleum.com}")
    private String adminEmail;

    public DataInitializer(UserRepository userRepository,
                           CompanyMetricRepository metricRepository,
                           NewsArticleRepository newsRepository,
                           LeadershipRepository leadershipRepository,
                           HsePillarRepository hsePillarRepository,
                           OperationalFacilityRepository facilityRepository,
                           CompanyAboutService aboutService,
                           CompanyVisionMissionService visionMissionService,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.metricRepository = metricRepository;
        this.newsRepository = newsRepository;
        this.leadershipRepository = leadershipRepository;
        this.hsePillarRepository = hsePillarRepository;
        this.facilityRepository = facilityRepository;
        this.aboutService = aboutService;
        this.visionMissionService = visionMissionService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Default Admin User if not existing
        if (!userRepository.existsByUsername(adminUsername)) {
            User admin = new User(
                    adminUsername,
                    passwordEncoder.encode(adminPassword),
                    adminEmail,
                    "ROLE_ADMIN"
            );
            userRepository.save(admin);
            System.out.println(">>> Initialized Default Admin Account: " + adminUsername);
        }

        // 2. Seed Company Metrics if empty
        if (metricRepository.count() == 0) {
            metricRepository.save(new CompanyMetric(
                    "SAFE_HOURS", "5.2M+", "Jam", "Hours",
                    "Jam Kerja Selamat (Zero LTI)", "Safe Work Hours (Zero LTI)",
                    1, ""
            ));
            metricRepository.save(new CompanyMetric(
                    "CONCESSION_AREA", "1,240", "km²", "km²",
                    "Wilayah Konsesi Blok Pasir", "Pasir Block Concession Area",
                    2, "red"
            ));
            metricRepository.save(new CompanyMetric(
                    "COMPLIANCE", "100%", "Patuh", "Compliant",
                    "Kepatuhan Regulasi SKK Migas", "SKK Migas Regulatory Compliance",
                    3, ""
            ));
            metricRepository.save(new CompanyMetric(
                    "CERTIFICATION", "ISO", "14001/45001", "14001/45001",
                    "Sertifikasi Standar Global", "Global Standard Certifications",
                    4, "red"
            ));
            System.out.println(">>> Initialized 4 Company Metrics");
        }

        // 3. Seed News Articles if empty
        if (newsRepository.count() == 0) {
            newsRepository.save(new NewsArticle(
                    "PPRL Sukses Capai Target Lifting Semester I dengan Standar Zero LTI",
                    "PPRL Delivers H1 Crude Oil Lifting Target with Perfect Zero LTI Record",
                    "Keberhasilan pengapalan minyak mentah hasil produksi Lapangan Kinanti mencatatkan efisiensi optimal dan kepatuhan penuh standar keselamatan.",
                    "Successful commercial lifting operations from Kinanti Field showcase outstanding logistical precision and flawless safety compliance.",
                    "Operasional",
                    "/assets/hero_facility.jpg",
                    LocalDate.now().minusDays(6)
            ));

            newsRepository.save(new NewsArticle(
                    "Penerapan Audit Sistem Manajemen K3LL Bersama Perwakilan SKK Migas Kalsul",
                    "Joint HSE Management Audit Conducted with SKK Migas Regional Representatives",
                    "Evaluasi berkala menjamin seluruh fasilitas produksi mematuhi standar keselamatan tertinggi dan perlindungan lingkungan.",
                    "Routine surveillance audit verifies all production facilities meet supreme international safety and environmental thresholds.",
                    "K3LL & Lingkungan",
                    "/assets/sustainability.jpg",
                    LocalDate.now().minusDays(18)
            ));

            newsRepository.save(new NewsArticle(
                    "Program Pemberdayaan Komunitas Lokal di Pasir Belengkong, Kaltim",
                    "Empowering Local Youth Through Technical Skills Workshop in Paser Regency",
                    "Penyerahan beasiswa pendidikan vokasi dan pelatihan keterampilan kerja bagi pemuda daerah sekitar konsesi Blok Pasir.",
                    "Vocational scholarship handover and capacity building workshop dedicated to youth surrounding the Pasir Block concession.",
                    "CSR Paser",
                    "/assets/sustainability.jpg",
                    LocalDate.now().minusDays(32)
            ));
            System.out.println(">>> Initialized 3 Official News Articles");
        }

        // 4. Seed Leadership Members (Dewan Direksi & Manajemen) if empty
        if (leadershipRepository.count() == 0) {
            leadershipRepository.save(new LeadershipMember(
                    "Dewan Direksi",
                    "Kepemimpinan Eksekutif (Board of Directors)",
                    "Executive Leadership (Board of Directors)",
                    "Memimpin strategi korporasi, tata kelola portofolio aset PSC, dan ekspansi investasi hulu migas berstandar internasional.",
                    "Directing corporate strategy, PSC asset stewardship, and strategic upstream oil & gas investments meeting global benchmarks.",
                    "DR",
                    "forest",
                    1
            ));

            leadershipRepository.save(new LeadershipMember(
                    "Operasi & Bawah Permukaan",
                    "Manajemen Lapangan & Reservoir (Operations & Subsurface)",
                    "Field & Reservoir Management",
                    "Mengawasi pengeboran lapangan Kinanti, optimasi sumur migas, dan efisiensi lifting komersial berkala di bawah pengawasan SKK Migas.",
                    "Overseeing Kinanti field drilling campaigns, well optimization, and periodic commercial lifting efficiency under SKK Migas guidelines.",
                    "OP",
                    "red",
                    2
            ));

            leadershipRepository.save(new LeadershipMember(
                    "K3LL & Kepatuhan Regulasi",
                    "SKK Migas Liaison & K3LL (HSE & Compliance)",
                    "SKK Migas Liaison & HSE Compliance",
                    "Menjamin kepatuhan standar keselamatan kerja Zero Harm, sertifikasi ISO 14001/45001, AMDAL lingkungan, dan hubungan pemangku kepentingan.",
                    "Ensuring strict Zero Harm work safety compliance, ISO 14001/45001 certification, environmental protection, and regulatory stakeholder liaison.",
                    "HS",
                    "lime",
                    3
            ));
            System.out.println(">>> Initialized 3 Leadership Members");
        }

        // 5. Seed HSE & Sustainability Pillars (Keselamatan Kerja & Lingkungan) if empty
        if (hsePillarRepository.count() == 0) {
            hsePillarRepository.save(new HsePillar(
                    "Zero Lost Time Injury (LTI)",
                    "Zero Lost Time Injury (LTI)",
                    "🛡️",
                    "red",
                    "Budaya keselamatan kerja proaktif dengan pengawasan harian, audit teratur, dan pelatihan keselamatan terpadu bagi ribuan tenaga kerja.",
                    "Proactive safety culture with daily field oversight, routine audits, and integrated safety training across all workforce tiers.",
                    "5.2M+ Jam Selamat",
                    1
            ));

            hsePillarRepository.save(new HsePillar(
                    "Pengelolaan Lingkungan & Emisi",
                    "Environmental & Emissions Stewardship",
                    "🌱",
                    "forest",
                    "Pemantauan berkala kualitas air, udara, dan inisiatif pengurangan jejak karbon serta efisiensi energi di area fasilitas produksi.",
                    "Periodic water and air quality surveillance, flaring reduction, and clean energy efficiency throughout production gathering facilities.",
                    "ISO 14001:2015",
                    2
            ));

            hsePillarRepository.save(new HsePillar(
                    "Pemberdayaan Warga Paser",
                    "Paser Community Empowerment",
                    "🤝",
                    "lime",
                    "Investasi sosial berkelanjutan di bidang pendidikan vokasi, kesehatan masyarakat, dan pembinaan UMKM di sekitar Kabupaten Paser.",
                    "Sustainable social investment in vocational education, local community health, and MSME vendor development across Paser Regency.",
                    "100% Program CSR Tepat Sasaran",
                    3
            ));
            System.out.println(">>> Initialized 3 HSE & Sustainability Pillars");
        }

        // 6. Seed Operational Facilities & Maps if empty
        if (facilityRepository.count() == 0) {
            OperationalFacility f1 = new OperationalFacility(
                    "tab-blok-pasir",
                    "Blok Pasir Overview",
                    "Pasir Block Overview",
                    "Blok Pasir (PSC Concession)",
                    "Pasir Block (PSC Concession)",
                    "Konsesi Blok Pasir terletak di Kabupaten Paser, Kalimantan Timur. Di bawah kontrak PSC yang diawasi SKK Migas, PPRL memegang hak eksplorasi dan eksploitasi di salah satu cekungan hidrokarbon paling prospektif di Indonesia bagian timur.",
                    "The Pasir Block concession is located in Paser Regency, East Kalimantan. Under the PSC contract supervised by SKK Migas, PPRL holds exploration and exploitation rights in one of the most prospective hydrocarbon basins in eastern Indonesia.",
                    "Koordinat Operasional",
                    "● ACTIVE PRODUCING",
                    "BLOK PASIR (KALTIM)",
                    "https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d510619.5085351829!2d115.75338167389178!3d-1.787680072551525!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x2df11467462fa417%3A0x3030bfbcaf770b0!2sKabupaten%20Paser%2C%20Kalimantan%20Timur!5e0!3m2!1sid!2sid!4v1700000000000!5m2!1sid!2sid",
                    1
            );
            f1.setSpec1LabelId("Lokasi Administratif"); f1.setSpec1ValueId("Kab. Paser, Kalimantan Timur");
            f1.setSpec1LabelEn("Administrative Location"); f1.setSpec1ValueEn("Paser Regency, East Kalimantan");
            f1.setSpec2LabelId("Status Kontrak"); f1.setSpec2ValueId("PSC Aktif (KKKS SKK Migas)");
            f1.setSpec2LabelEn("Contract Status"); f1.setSpec2ValueEn("Active PSC (SKK Migas KKKS)");
            f1.setSpec3LabelId("Tipe Hidrokarbon"); f1.setSpec3ValueId("Light-to-Medium Sweet Crude");
            f1.setSpec3LabelEn("Hydrocarbon Type"); f1.setSpec3ValueEn("Light-to-Medium Sweet Crude");
            f1.setSpec4LabelId("Fokus Saat Ini"); f1.setSpec4ValueId("Optimasi Lifting & Eksplorasi");
            f1.setSpec4LabelEn("Current Focus"); f1.setSpec4ValueEn("Lifting Optimization & Exploration");
            facilityRepository.save(f1);

            OperationalFacility f2 = new OperationalFacility(
                    "tab-kinanti",
                    "Lapangan Kinanti",
                    "Kinanti Field",
                    "Lapangan Minyak Kinanti",
                    "Kinanti Oil Field",
                    "Penemuan penting dimulai melalui sumur eksplorasi Kinanti-1 yang mengonfirmasi keberadaan cadangan minyak bumi komersial, kemudian dilanjutkan dengan pengeboran sumur pengembangan lanjutan guna meningkatkan laju alir produksi.",
                    "Critical commercial discovery initiated with Kinanti-1 exploration well, subsequently followed by appraisal and development drilling to optimize daily production rates.",
                    "Wellhead Cluster Kinanti",
                    "● ONLINE EXTENSION",
                    "KINANTI DRILLING SITE",
                    "https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d127622.78310931215!2d116.14168051781216!3d-1.8986873919694726!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x2df11762c95b6515%3A0xe54cf53d9e8312ee!2sTanah%20Grogot%2C%20Kabupaten%20Paser%2C%20Kalimantan%20Timur!5e0!3m2!1sid!2sid!4v1700000000000!5m2!1sid!2sid",
                    2
            );
            f2.setSpec1LabelId("Sumur Utama"); f2.setSpec1ValueId("Kinanti-1, Kinanti-3, Kinanti-5");
            f2.setSpec1LabelEn("Main Wells"); f2.setSpec1ValueEn("Kinanti-1, Kinanti-3, Kinanti-5");
            f2.setSpec2LabelId("Teknologi Sumur"); f2.setSpec2ValueId("Directional & High-Angle Drilling");
            f2.setSpec2LabelEn("Well Technology"); f2.setSpec2ValueEn("Directional & High-Angle Drilling");
            f2.setSpec3LabelId("Target Kedalaman"); f2.setSpec3ValueId("4,500 - 6,800 ft MD");
            f2.setSpec3LabelEn("Target Depth"); f2.setSpec3ValueEn("4,500 - 6,800 ft MD");
            f2.setSpec4LabelId("Karakteristik Reservoir"); f2.setSpec4ValueId("Sandstone Reservoir Basin");
            f2.setSpec4LabelEn("Reservoir Characteristics"); f2.setSpec4ValueEn("Sandstone Reservoir Basin");
            facilityRepository.save(f2);

            OperationalFacility f3 = new OperationalFacility(
                    "tab-facility",
                    "Central Processing & Lifting",
                    "Central Processing & Lifting",
                    "Central Processing & Logistics",
                    "Central Processing & Logistics",
                    "Minyak mentah yang diproduksikan dialirkan melalui pipa transfer tertutup menuju fasilitas pemisahan air dan gas (Central Gathering Station), lalu dikapalkan melalui titik serah resmi yang terintegrasi dengan pengawasan volume SKK Migas.",
                    "Crude oil produced is transported via closed pipeline network to central gathering & separation stations, then lifted through official marine custody transfer points monitored by SKK Migas.",
                    "Terminal Lifting & Custody",
                    "● SECURE TERMINAL",
                    "PASIR CPF & BARGE LIFTING",
                    "https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d255310.87532391285!2d116.18320464223214!3d-1.748375685827361!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x2df11467462fa417%3A0x3030bfbcaf770b0!2sKabupaten%20Paser%2C%20Kalimantan%20Timur!5e0!3m2!1sid!2sid!4v1700000000000!5m2!1sid!2sid",
                    3
            );
            f3.setSpec1LabelId("Fasilitas Separasi"); f3.setSpec1ValueId("3-Phase Separation System");
            f3.setSpec1LabelEn("Separation Facility"); f3.setSpec1ValueEn("3-Phase Separation System");
            f3.setSpec2LabelId("Manajemen Emisi"); f3.setSpec2ValueId("Flare Gas Recovery Unit");
            f3.setSpec2LabelEn("Emission Management"); f3.setSpec2ValueEn("Flare Gas Recovery Unit");
            f3.setSpec3LabelId("Kapasitas Tangki"); f3.setSpec3ValueId("Custom Storage Capacity");
            f3.setSpec3LabelEn("Tank Capacity"); f3.setSpec3ValueEn("Custom Storage Capacity");
            f3.setSpec4LabelId("Sistem Penyerahan"); f3.setSpec4ValueId("Custody Transfer Flow Meter");
            f3.setSpec4LabelEn("Custody System"); f3.setSpec4ValueEn("Custody Transfer Flow Meter");
            facilityRepository.save(f3);

            System.out.println(">>> Initialized 3 Operational Facilities with Google Maps Embed");
        }

        // 7. Initialize Siapa Kami & Visi Misi if empty
        aboutService.getOrCreate();
        System.out.println(">>> Initialized Siapa Kami (About Us) Content");

        visionMissionService.getOrCreate();
        System.out.println(">>> Initialized Visi, Misi & Nilai Inti Content");
    }
}
