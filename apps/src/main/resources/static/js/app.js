/**
 * PPRL Corporate Website Prototype - Interactive Logic
 * Features:
 * - Bilingual Toggle (ID / EN)
 * - Sticky Header with Scroll Detection
 * - Sub-menu Click & Tab Switcher (Blok Pasir, Kinanti, Facility)
 * - Whistleblowing System (WBS) & Career Modal Popups
 * - Mobile Menu Navigation
 */

const translations = {
  id: {
    kkksBadge: "KONTRAKTOR KONTRAK KERJA SAMA (KKKS) SKK MIGAS",
    hotline: "Whistleblowing System: 0800-1-PPRL-ETHICS",
    navAbout: "Tentang Kami",
    navOperations: "Operasi & Aset",
    navHSE: "K3LL & Keberlanjutan",
    navGovernance: "Tata Kelola",
    navNews: "Berita & Media",
    navContact: "Hubungi Kami",
    navBtnContact: "Kontak Kantor",

    // Hero
    heroTag: "Energi Hulu Migas Berkelanjutan",
    heroTitle: "Mendorong Ketahanan Energi Indonesia di <span class='highlight'>Blok Pasir</span>",
    heroDesc: "Pasir Petroleum Resources Limited (PPRL) berkomitmen menjalankan eksplorasi dan produksi minyak bumi dengan standar keselamatan kelas dunia, kepatuhan regulasi, dan tanggung jawab lingkungan di Kalimantan Timur.",
    heroBtnExplore: "Jelajahi Operasi Kami",
    heroBtnReport: "Laporan Keberlanjutan",

    // Metrics
    metric1Val: "5.2M+",
    metric1Unit: "Jam",
    metric1Lbl: "Jam Kerja Selamat (Zero LTI)",
    metric2Val: "1,240",
    metric2Unit: "km²",
    metric2Lbl: "Wilayah Konsesi Blok Pasir",
    metric3Val: "100%",
    metric3Unit: "Patuh",
    metric3Lbl: "Kepatuhan Regulasi SKK Migas",
    metric4Val: "ISO",
    metric4Unit: "14001/45001",
    metric4Lbl: "Sertifikasi Standar Global",

    // About
    aboutTag: "Siapa Kami",
    aboutTitle: "Pilar Eksplorasi & Produksi Migas Nasional",
    aboutP1: "Pasir Petroleum Resources Limited (PPRL) beroperasi sebagai Kontraktor Kontrak Kerja Sama (KKKS) yang bermitra dengan SKK Migas untuk mengoptimalkan potensi hidrokarbon di wilayah cekungan strategis Kalimantan Timur.",
    aboutP2: "Sejak penandatanganan Production Sharing Contract (PSC) dan penemuan cadangan komersial melalui sumur eksplorasi Kinanti, kami terus berinvestasi pada teknologi pengeboran modern dan pemberdayaan masyarakat lokal.",
    feat1Title: "Kepatuhan Good Corporate Governance",
    feat1Desc: "Transparansi penuh dalam setiap rantai nilai operasional dan komersial.",
    feat2Title: "Keselamatan Kerja Tanpa Kompromi",
    feat2Desc: "Penerapan prinsip Zero Harm untuk seluruh personil dan mitra kerja.",
    aboutBadgeH: "Blok Pasir, Kalimantan Timur",
    aboutBadgeP: "Pusat operasi hulu migas terintegrasi mencakup eksplorasi, pemrosesan, dan lifting.",

    // Vision & Mission
    visionTitle: "Visi Kami",
    visionDesc: "Menjadi Kontraktor Kontrak Kerja Sama (KKKS) hulu migas terpercaya berkelas dunia yang berkontribusi nyata pada ketahanan energi nasional dan kemakmuran masyarakat Kalimantan Timur.",
    missionTitle: "Misi Kami",
    missionDesc: "Melaksanakan eksplorasi dan eksploitasi migas secara efisien, aman (Zero LTI), mematuhi prinsip GCG serta ramah lingkungan dengan memberdayakan potensi SDM dan vendor lokal.",

    // Leadership
    leadTag: "Kepemimpinan",
    leadTitle: "Dewan Direksi & Manajemen",
    leadSub: "Didukung oleh para profesional berpengalaman puluhan tahun di industri hulu migas nasional dan internasional.",

    // Operations
    opsTag: "Portofolio Strategis",
    opsTitle: "Wilayah Kerja & Fasilitas Operasional",
    opsSubtitle: "Pengelolaan aset hulu migas berstandar internasional dari sumur hingga titik serah komersial.",
    tab1: "Blok Pasir Overview",
    tab2: "Lapangan Kinanti",
    tab3: "Central Processing & Lifting",
    
    // HSE
    hseTag: "Tanggung Jawab Korporasi",
    hseTitle: "Keselamatan Kerja & Keberlanjutan Lingkungan",
    hseSubtitle: "Prinsip Environmental, Social, and Governance (ESG) terintegrasi dalam setiap langkah operasi.",
    hse1Title: "Zero Lost Time Injury (LTI)",
    hse1Desc: "Budaya keselamatan kerja proaktif dengan pengawasan harian, audit teratur, dan pelatihan keselamatan terpadu bagi ribuan tenaga kerja.",
    hse2Title: "Pengelolaan Lingkungan & Emisi",
    hse2Desc: "Pemantauan berkala kualitas air, udara, dan inisiatif pengurangan jejak karbon serta efisiensi energi di area fasilitas produksi.",
    hse3Title: "Pemberdayaan Warga Paser",
    hse3Desc: "Investasi sosial berkelanjutan di bidang pendidikan vokasi, kesehatan masyarakat, dan pembinaan UMKM di sekitar Kabupaten Paser.",

    // Governance
    govTag: "Tata Kelola Korporasi",
    govTitle: "Integritas & Kepatuhan Berstandar Internasional",
    govSubtitle: "Menjalankan operasi hulu migas berlandaskan prinsip Good Corporate Governance (GCG) dan pengawasan SKK Migas.",
    gov1Title: "Transparansi & Akuntabilitas",
    gov1Desc: "Pelaporan berkala kepatuhan operasional, finansial, dan audit hulu migas kepada SKK Migas dan Kementerian ESDM.",
    gov2Title: "Kemitraan KKKS & Regulasi",
    gov2Desc: "Mematuhi seluruh regulasi ketenagakerjaan, perizinan AMDAL lingkungan, dan tata kelola pengadaan barang/jasa migas (PTK-007).",
    gov3Title: "Whistleblowing System (WBS)",
    gov3Desc: "Kanal independen dan rahasia bagi seluruh pemangku kepentingan untuk melaporkan indikasi kecurangan atau pelanggaran etika.",
    govBtnWBS: "Buka Portal Whistleblowing →",

    // News
    newsTag: "Kabar Terkini",
    newsTitle: "Berita & Pengumuman Resmi",
    newsSubtitle: "Perkembangan operasional, rilis pers korporasi, dan kegiatan sosial terbaru.",
    news1Badge: "Operasional",
    news1Title: "PPRL Sukses Capai Target Lifting Semester I dengan Standar Zero LTI",
    news1Desc: "Keberhasilan pengapalan minyak mentah hasil produksi Lapangan Kinanti mencatatkan efisiensi optimal.",
    news2Badge: "K3LL & Lingkungan",
    news2Title: "Penerapan Audit Sistem Manajemen K3LL Bersama Perwakilan SKK Migas Kalsul",
    news2Desc: "Evaluasi berkala menjamin seluruh fasilitas produksi mematuhi standar keselamatan tertinggi.",
    news3Badge: "CSR Paser",
    news3Title: "Program Pemberdayaan Komunitas Lokal di Pasir Belengkong, Kaltim",
    news3Desc: "Penyerahan beasiswa pendidikan dan pelatihan keterampilan kerja bagi pemuda daerah Kabupaten Paser.",
    readMore: "Baca Selengkapnya →",

    // Footer
    footerDesc: "Kontraktor Kontrak Kerja Sama (KKKS) yang beroperasi di bawah pengawasan dan pengendalian SKK Migas untuk pengelolaan Blok Pasir, Kalimantan Timur.",
    footerCol1: "Navigasi",
    footerCol2: "Tata Kelola",
    footerCol3: "Kantor & Kontak",
    contactHq: "Jakarta Head Office: Menara Prima Lt. 18, Mega Kuningan, Jakarta Selatan.",
    contactField: "Paser Field Office: Jl. Jenderal Sudirman, Tanah Grogot, Kabupaten Paser, Kalimantan Timur.",
    contactEmail: "Email Resmi: info@pasirpetroleum.com | hr@pasirpetroleum.com",
    footerCopy: "© 2026 Pasir Petroleum Resources Limited (PPRL). Seluruh hak cipta dilindungi undang-undang."
  },

  en: {
    kkksBadge: "PRODUCTION SHARING CONTRACTOR (KKKS) SKK MIGAS",
    hotline: "Whistleblowing Hotline: 0800-1-PPRL-ETHICS",
    navAbout: "Who We Are",
    navOperations: "Operations & Assets",
    navHSE: "HSE & Sustainability",
    navGovernance: "Governance",
    navNews: "News & Media",
    navContact: "Contact Us",
    navBtnContact: "Office Contacts",

    // Hero
    heroTag: "Sustainable Upstream Energy",
    heroTitle: "Powering Indonesia's Energy Resilience in <span class='highlight'>Pasir Block</span>",
    heroDesc: "Pasir Petroleum Resources Limited (PPRL) is committed to world-class oil exploration and production with rigorous safety standards, regulatory integrity, and environmental stewardship in East Kalimantan.",
    heroBtnExplore: "Explore Operations",
    heroBtnReport: "Sustainability Framework",

    // Metrics
    metric1Val: "5.2M+",
    metric1Unit: "Hours",
    metric1Lbl: "Safe Work Hours (Zero LTI)",
    metric2Val: "1,240",
    metric2Unit: "km²",
    metric2Lbl: "Pasir Block Concession Area",
    metric3Val: "100%",
    metric3Unit: "Compliant",
    metric3Lbl: "SKK Migas Regulatory Compliance",
    metric4Val: "ISO",
    metric4Unit: "14001/45001",
    metric4Lbl: "Global Standard Certifications",

    // About
    aboutTag: "Who We Are",
    aboutTitle: "Pioneering National Energy Exploration & Production",
    aboutP1: "Pasir Petroleum Resources Limited (PPRL) operates as a Production Sharing Contract Contractor (KKKS) partnering with SKK Migas to unlock hydrocarbon potential in East Kalimantan's strategic basin.",
    aboutP2: "Following the PSC execution and commercial oil discovery at the Kinanti exploration wells, we continue to invest in advanced reservoir drilling technologies and local community prosperity.",
    feat1Title: "Good Corporate Governance",
    feat1Desc: "Comprehensive transparency across our operational and commercial value chains.",
    feat2Title: "Uncompromising Safety Standards",
    feat2Desc: "Rigorous Zero Harm principles upheld across all employees and field contractors.",
    aboutBadgeH: "Pasir Block, East Kalimantan",
    aboutBadgeP: "Integrated upstream hub encompassing exploration, central gathering, and crude lifting.",

    // Vision & Mission
    visionTitle: "Our Vision",
    visionDesc: "To be a world-class, trusted upstream Production Sharing Contractor contributing tangibly to national energy resilience and the prosperity of East Kalimantan communities.",
    missionTitle: "Our Mission",
    missionDesc: "Executing upstream exploration and production safely (Zero LTI), efficiently, environmentally responsibly, and aligned with GCG while championing local talent and vendor participation.",

    // Leadership
    leadTag: "Leadership",
    leadTitle: "Board of Directors & Management",
    leadSub: "Steered by accomplished executives with decades of proven experience across national and international energy operations.",

    // Operations
    opsTag: "Strategic Portfolio",
    opsTitle: "Concession Areas & Production Facilities",
    opsSubtitle: "World-class upstream asset management from subsurface reservoirs to commercial custody transfer.",
    tab1: "Pasir Block Overview",
    tab2: "Kinanti Field Assets",
    tab3: "Central Processing & Lifting",
    
    // HSE
    hseTag: "Corporate Responsibility",
    hseTitle: "Health, Safety, Environment & Sustainability",
    hseSubtitle: "Embedded Environmental, Social, and Governance (ESG) principles steering every operational endeavor.",
    hse1Title: "Zero Lost Time Injury (LTI)",
    hse1Desc: "Proactive safety culture powered by behavioral safety programs, daily drills, and rigorous integrated training.",
    hse2Title: "Environmental & Emission Management",
    hse2Desc: "Stringent monitoring of air and water quality with progressive flaring reduction and energy efficiency initiatives.",
    hse3Title: "Paser Community Empowerment",
    hse3Desc: "Sustainable social investments in vocational education, community healthcare, and local vendor development in Paser.",

    // Governance
    govTag: "Corporate Governance",
    govTitle: "Integrity & Compliance to Global Standards",
    govSubtitle: "Conducting upstream oil and gas operations rooted in Good Corporate Governance (GCG) and SKK Migas oversight.",
    gov1Title: "Transparency & Accountability",
    gov1Desc: "Periodic reporting of operational, financial, and subsurface compliance to SKK Migas and the Ministry of Energy.",
    gov2Title: "PSC & Regulatory Compliance",
    gov2Desc: "Strict adherence to Indonesian labor laws, environmental permits, and upstream procurement regulations (PTK-007).",
    gov3Title: "Whistleblowing System (WBS)",
    gov3Desc: "Independent, confidential channel for employees and stakeholders to report any unethical practices or compliance concerns.",
    govBtnWBS: "Access Whistleblowing Portal →",

    // News
    newsTag: "Latest Updates",
    newsTitle: "Official Corporate Announcements",
    newsSubtitle: "Operational milestones, stakeholder disclosures, and community engagement updates.",
    news1Badge: "Operations",
    news1Title: "PPRL Delivers H1 Crude Oil Lifting Target with Perfect Zero LTI Record",
    news1Desc: "Successful commercial lifting operations from Kinanti Field showcase outstanding logistical precision.",
    news2Badge: "HSE & Compliance",
    news2Title: "Joint HSE Management Audit Conducted with SKK Migas Regional Representatives",
    news2Desc: "Routine surveillance audit verifies all production facilities meet supreme international safety thresholds.",
    news3Badge: "Paser CSR",
    news3Title: "Empowering Local Youth Through Technical Skills Workshop in Paser Regency",
    news3Desc: "Vocational scholarship handover and capacity building program dedicated to communities surrounding Pasir Block.",
    readMore: "Read Full Article →",

    // Footer
    footerDesc: "Production Sharing Contract Contractor (KKKS) operating under the supervision and coordination of SKK Migas for the Pasir Block, East Kalimantan.",
    footerCol1: "Navigation",
    footerCol2: "Governance",
    footerCol3: "Offices & Direct Channels",
    contactHq: "Jakarta Head Office: Menara Prima 18th Fl, Mega Kuningan, South Jakarta.",
    contactField: "Paser Field Office: Jl. Jenderal Sudirman, Tanah Grogot, Paser Regency, East Kalimantan.",
    contactEmail: "Official Email: info@pasirpetroleum.com | hr@pasirpetroleum.com",
    footerCopy: "© 2026 Pasir Petroleum Resources Limited (PPRL). All rights reserved."
  }
};

let currentLang = 'id';

function applyLanguage(lang) {
  currentLang = lang;
  const dict = translations[lang];

  document.querySelectorAll('[data-i18n]').forEach(el => {
    const key = el.getAttribute('data-i18n');
    if (dict[key]) {
      el.innerHTML = dict[key];
    }
  });

  document.querySelectorAll('.lang-btn').forEach(btn => {
    btn.classList.toggle('active', btn.getAttribute('data-lang') === lang);
  });
}

function switchOperationsTab(tabId) {
  const tabButtons = document.querySelectorAll('.ops-tab-btn');
  const tabContents = document.querySelectorAll('.ops-tab-content');

  tabButtons.forEach(b => {
    b.classList.toggle('active', b.getAttribute('data-tab') === tabId);
  });

  tabContents.forEach(c => {
    c.classList.toggle('active', c.id === tabId);
  });
}

function openModal(modalId) {
  const modal = document.getElementById(modalId);
  if (modal) {
    modal.classList.add('active');
    document.body.style.overflow = 'hidden';
  }
}

function closeModal() {
  document.querySelectorAll('.modal-backdrop').forEach(m => m.classList.remove('active'));
  document.body.style.overflow = 'auto';
}

document.addEventListener('DOMContentLoaded', () => {
  // Language switcher setup
  const hasI18nElements = document.querySelectorAll('[data-i18n]').length > 0;
  if (hasI18nElements) {
    document.querySelectorAll('.lang-btn').forEach(btn => {
      btn.addEventListener('click', (e) => {
        const targetBtn = e.target.closest('.lang-btn');
        if (targetBtn) {
          const selected = targetBtn.getAttribute('data-lang');
          if (selected) {
            applyLanguage(selected);
          }
        }
      });
    });

    const urlLang = new URLSearchParams(window.location.search).get('lang');
    applyLanguage(urlLang || 'id');
  } else {
    // In server-rendered Thymeleaf app, language links navigate to ?lang=id / ?lang=en
    const urlLang = new URLSearchParams(window.location.search).get('lang');
    if (urlLang) {
      document.querySelectorAll('.lang-btn').forEach(btn => {
        btn.classList.toggle('active', btn.getAttribute('data-lang') === urlLang);
      });
    }
  }

  // Sticky Header Scroll Effect
  const header = document.querySelector('.site-header');
  window.addEventListener('scroll', () => {
    if (window.scrollY > 40) {
      header.classList.add('scrolled');
    } else {
      header.classList.remove('scrolled');
    }
  });

  // Operations Tab Switching
  document.querySelectorAll('.ops-tab-btn').forEach(btn => {
    btn.addEventListener('click', () => {
      const targetTab = btn.getAttribute('data-tab');
      switchOperationsTab(targetTab);
    });
  });

  // Dropdown Menu Tab Switchers (e.g. from navbar "Lapangan Kinanti", "Fasilitas Pemrosesan")
  document.querySelectorAll('[data-switch-tab]').forEach(link => {
    link.addEventListener('click', (e) => {
      const tabTarget = link.getAttribute('data-switch-tab');
      switchOperationsTab(tabTarget);
    });
  });

  // Modal open triggers
  document.querySelectorAll('[data-open-modal]').forEach(trigger => {
    trigger.addEventListener('click', (e) => {
      e.preventDefault();
      const modalId = trigger.getAttribute('data-open-modal');
      openModal(modalId);
    });
  });

  // Modal close buttons
  document.querySelectorAll('.modal-close-btn').forEach(btn => {
    btn.addEventListener('click', closeModal);
  });

  // Close modal when clicking backdrop
  document.querySelectorAll('.modal-backdrop').forEach(modal => {
    modal.addEventListener('click', (e) => {
      if (e.target === modal) {
        closeModal();
      }
    });
  });

  // Escape key to close modal
  document.addEventListener('keydown', (e) => {
    if (e.key === 'Escape') {
      closeModal();
    }
  });

  // Mobile menu toggle & drawer handling
  const mobileToggle = document.querySelector('.mobile-drawer-toggle');
  const mainNav = document.querySelector('.main-nav');
  if (mobileToggle && mainNav) {
    const hamburgerIcon = mobileToggle.querySelector('.hamburger-icon');
    const closeIcon = mobileToggle.querySelector('.close-icon');

    function toggleMobileMenu(isOpen) {
      const open = typeof isOpen === 'boolean' ? isOpen : !mainNav.classList.contains('mobile-open');
      mainNav.classList.toggle('mobile-open', open);
      mobileToggle.setAttribute('aria-expanded', open ? 'true' : 'false');
      if (hamburgerIcon && closeIcon) {
        hamburgerIcon.style.display = open ? 'none' : 'block';
        closeIcon.style.display = open ? 'block' : 'none';
      }
    }

    mobileToggle.addEventListener('click', (e) => {
      e.stopPropagation();
      toggleMobileMenu();
    });

    // Close mobile drawer when clicking any link
    mainNav.querySelectorAll('a').forEach(link => {
      link.addEventListener('click', () => {
        toggleMobileMenu(false);
      });
    });

    // Close on Escape key
    document.addEventListener('keydown', (e) => {
      if (e.key === 'Escape') {
        toggleMobileMenu(false);
      }
    });

    // Close when clicking outside header
    document.addEventListener('click', (e) => {
      if (mainNav.classList.contains('mobile-open') && !e.target.closest('.site-header')) {
        toggleMobileMenu(false);
      }
    });
  }
});
