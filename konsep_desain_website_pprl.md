# KONSEP DESAIN & STRUKTUR WEBSITE CORPORATE PPRL
## Pasir Petroleum Resources Limited (KKKS SKK Migas)
*Mengacu pada Referensi: Amman Mineral (amman.co.id) & Golden Energy Mines (goldenenergymines.com)*

---

## 1. Ringkasan Eksekutif & Karakteristik Perusahaan
Website corporate **PPRL (Pasir Petroleum Resources Limited)** dirancang untuk memposisikan perusahaan sebagai Kontraktor Kontrak Kerja Sama (**KKKS**) terkemuka di bawah pengawasan **SKK Migas** yang mengelola **Blok Pasir** (Kabupaten Paser, Kalimantan Timur), termasuk aset strategis seperti **Lapangan Kinanti**.

Tujuan utama website ini:
1. **Membangun Reputasi & Kepercayaan Global:** Menampilkan skala bisnis, integritas kepatuhan regulasi, serta stabilitas operasional hulu migas.
2. **Kepatuhan Regulasi & Keterbukaan:** Memenuhi standar pelaporan KKKS SKK Migas, ESDM, dan prinsip *Good Corporate Governance* (GCG).
3. **Komitmen K3LL (HSE) & ESG:** Memperlihatkan kepatuhan keselamatan kerja tingkat tinggi (*Zero LTI*) dan tanggung jawab lingkungan serta sosial di wilayah Paser, Kalimantan Timur.
4. **Navigasi Bilingual Mulus (ID & EN):** Mendukung pemangku kepentingan lokal maupun mitra/investor energi internasional.

---

## 2. Analisis & Sintesis Dua Website Referensi

| Elemen Kunci | Referensi 1: Amman Mineral (`amman.co.id`) | Referensi 2: Golden Energy Mines (`goldenenergymines.com`) | Sintesis & Adaptasi untuk PPRL |
| :--- | :--- | :--- | :--- |
| **Gaya Visual & Nuansa** | Modern luxury, ultra-clean, tipografi besar, sinematik, minimalis premium. | Korporat pertambangan kokoh, padat informasi operasional, terstruktur rapi. | **Perpaduan Elegan & Presisi Operasional:** Tampilan sinematik modern (gaya Amman) dipadu dengan kedalaman data operasional dan peta konsesi (gaya GEMS). |
| **Skema Warna** | Dominasi *Deep Slate*, Putih Bersih, dengan aksen *Warm Copper/Gold*. | Dominasi *Corporate Navy Blue*, *Amber Gold*, dan Abu-abu Terang. | **PPRL Corporate Energy Palette:** <br>• **Deep Petroleum Navy (`#0A192F` / `#0F2841`)** sebagai warna primer wibawa.<br>• **Flame Amber / Energy Gold (`#D97706` / `#F59E0B`)** melambangkan energi migas.<br>• **Safety/Eco Green (`#10B981`)** khusus metriks HSE & CSR.<br>• **Crisp Slate & Off-White (`#F8FAFC`)** latar bersih & modern. |
| **Struktur Navigasi** | *Split header* (kiri & kanan terpusat), mega menu dinamis, bahasa EN/ID di pojok atas. | Menu korporat lengkap bertingkat (*multi-level dropdown*), navigasi investor & tambang detail. | **Sticky Header Responsif dengan Badge SKK Migas:** Language toggle instan (ID/EN), menu bertingkat yang bersih, tombol *Quick Contact* & pencarian. |
| **Penyajian Aset / Operasi** | Fokus pada narasi proyek skala besar dan visualisasi smelter/tambang. | Rincian lokasi tambang, peta konsesi, rantai pasok (*supply chain*), dan spesifikasi produk. | **Showcase Wilayah Kerja Blok Pasir:** Peta interaktif Kabupaten Paser, status Lapangan Kinanti (Kinanti-1 s/d sumur pengembangan), serta fasilitas pemrosesan dan pengapalan (*lifting*). |
| **HSE & Keberlanjutan** | Framework ESG modern, laporan keberlanjutan interaktif. | Pilar CSER terbagi jelas: Aspek Sosial, Lingkungan, dan Ekonomi. | **Pilar K3LL & ESG Terpadu:** Jam kerja selamat (*Zero Lost Time Injury*), kepatuhan lingkungan, konservasi flora/fauna Paser, dan program CSR pemberdayaan masyarakat adat/lokal. |

---

## 3. Brand Identity & Design System PPRL

### A. Palet Warna Resmi (Berdasarkan Logo Resmi PPRL)
- **Energy Red (`#E1251B` / `#D32F2F`):** Merepresentasikan energi hulu migas, obor produksi, dan dinamika pertumbuhan korporasi (lapisan atas logo).
- **Lime Green (`#6DB33F` / `#7CB342`):** Menggambarkan pertumbuhan berkelanjutan, inovasi efisiensi energi, dan kemitraan masyarakat lokal (lapisan tengah logo).
- **Forest Green (`#007A3D` / `#0A6836`):** Melambangkan komitmen pelestarian alam Kalimantan Timur, integritas K3LL (HSE), dan stabilitas operasi KKKS (lapisan dasar logo).
- **Charcoal Black & Slate (`#111827` / `#0F172A`):** Warna tipografi solid logo PPRL yang menegaskan wibawa dan tata kelola korporat yang kokoh.
- **Pure White & Crisp Canvas (`#FFFFFF` & `#F8FAFC`):** Menjadikan navbar dan kontras tata letak bersih (*clean luxury*) sesuai standar modern Amman Mineral dan Golden Energy Mines.

### B. Tipografi Modern
- **Heading / Display:** `Outfit` atau `Work Sans` (Bold, Semi-bold, Clean) – memberikan wibawa korporat yang kokoh seperti pada website Amman Mineral.
- **Body Text:** `Inter` (Regular, Medium) – tipografi standar industri teknologi dan korporat global untuk keterbacaan optimal di layar HP, tablet, maupun monitor desktop.
- **Data / Metrics:** `JetBrains Mono` atau tabular numbers untuk angka statistik lifting dan jam kerja selamat.

---

## 4. Arsitektur Informasi & Struktur Halaman (Sitemap)

Website dirancang dalam struktur bilingual (Bahasa Indonesia & English):

```mermaid
graph TD
    Home[Beranda / Home] --> About[Tentang Kami / Who We Are]
    Home --> Operations[Operasi & Aset / Operations & Assets]
    Home --> HSE[K3LL & Keberlanjutan / HSE & Sustainability]
    Home --> Governance[Tata Kelola / Governance]
    Home --> Media[Media & Berita / Media Center]
    Home --> Career[Karir / Career]
    Home --> Contact[Hubungi Kami / Contact Us]

    About --> A1[Profil Perusahaan & Sejarah]
    About --> A2[Visi, Misi & Nilai Inti]
    About --> A3[Dewan Direksi & Komisaris]

    Operations --> O1[Blok Pasir Kalimantan Timur]
    Operations --> O2[Lapangan Kinanti & Fasilitas Produksi]
    Operations --> O3[Peta Konsesi & Logistik Lifting]

    HSE --> H1[Kebijakan K3LL & Zero Harm]
    HSE --> H2[Pengelolaan Lingkungan & Emisi]
    HSE --> H3[Program Pengembangan Masyarakat Paser]

    Governance --> G1[Kemitraan KKKS & SKK Migas]
    Governance --> G2[Etika Bisnis & Whistleblowing System]
```

### Rincian Modul Halaman:
1. **Home (Beranda):**
   - *Cinematic Hero Slider:* Visual fasilitas produksi migas Blok Pasir dengan pencahayaan *golden hour* dramatis.
   - *Key Performance Highlights:* Jam kerja aman (Zero LTI), luas wilayah konsesi Blok Pasir, kepatuhan 100% SKK Migas.
   - *Core Narrative:* Peran PPRL dalam ketahanan energi nasional.
   - *Interactive Operational Snapshot:* Peta ringkas lapangan migas.
   - *Sustainability & HSE Pillars:* Bukti nyata komitmen lingkungan.
   - *Latest Press & Announcements:* Rilis berita dan kegiatan lifting terbaru.
2. **Who We Are (Tentang Kami):**
   - Sejarah PSC Blok Pasir sejak 2009 hingga penemuan Kinanti dan fase komersial.
   - Nilai-nilai perusahaan: *Integrity, Safety Excellence, Operational Agility, Respect for Community*.
   - Profil jajaran pimpinan eksekutif.
3. **Operations & Assets (Operasi & Aset):**
   - Penjelasan teknis Blok Pasir, formasi geologi, sumur eksplorasi & eksploitasi (Kinanti-1, 3, dst).
   - Fasilitas pemrosesan (*Central Gathering Facility/CPF*) dan rantai distribusi migas.
4. **HSE & Sustainability (K3LL & Keberlanjutan):**
   - Komitmen keselamatan kerja: Pelatihan berkala, sertifikasi ISO 14001 & 45001.
   - Pelestarian keanekaragaman hayati di sekitar konsesi Kalimantan Timur.
   - Program CSR di Pasir Belengkong dan sekitarnya (pendidikan, kesehatan, infrastruktur desa).
5. **Governance (Tata Kelola Korporat):**
   - Pedoman tata kelola sebagai KKKS terpercaya.
   - Standar kepatuhan anti-korupsi & keterbukaan informasi.
6. **Media Center (Berita & Rilis Pers):**
   - Berita resmi pencapaian operasional, kegiatan CSR, dan dokumentasi foto/video beresolusi tinggi.
7. **Career (Karir):**
   - Budaya kerja yang inklusif dan memprioritaskan putra-putri daerah serta profesional migas berintegritas.
   - Tautan langsung pengiriman CV/lamaran ke email HR resmi.
8. **Contact Us (Kontak & Lokasi):**
   - Kantor Pusat (Jakarta) dan Kantor Operasional Lapangan (Kabupaten Paser, Kalimantan Timur).
   - Sematan peta interaktif, nomor telepon resmi, dan email kontak korporat.

---

## 5. Tata Letak Beranda (Homepage Layout Blueprint)

```
+-----------------------------------------------------------------------------------+
| [TOPBAR] ID | EN   |  KKKS SKK Migas Partnership Badge  |  Hotline / Whistleblowing  |
+-----------------------------------------------------------------------------------+
| [STICKY NAV]  [ PPRL LOGO ]    Who We Are | Operations | HSE | Governance | News | [Contact Us]
+-----------------------------------------------------------------------------------+
|                                                                                   |
|  [ HERO SECTION - CINEMATIC VISUAL / VIDEO ]                                      |
|  "Energizing Indonesia, Sustaining Tomorrow"                                      |
|  Kontraktor Kontrak Kerja Sama (KKKS) Blok Pasir, Kalimantan Timur                |
|  [ Explore Operations ]    [ Sustainability Report ]                              |
|                                                                                   |
+-----------------------------------------------------------------------------------+
| [KEY METRICS BAR]                                                                 |
|  5.2M+ Safe Man Hours (Zero LTI) | 1,200+ km² Concession | 100% SKK Migas Compliant|
+-----------------------------------------------------------------------------------+
| [ABOUT PPRL - EXECUTIVE HIGHLIGHT]                                                |
|  "Komitmen Hulu Migas untuk Kemandirian Energi Bangsa"                            |
|  Profil singkat, visi misi, foto fasilitas produksi lapangan Kinanti             |
+-----------------------------------------------------------------------------------+
| [OPERATIONS & ASSET SHOWCASE - INTERACTIVE TAB / CARDS]                           |
|  [ Blok Pasir Overview ]  [ Lapangan Kinanti ]  [ Fasilitas Produksi & Lifting ]  |
|  Interactive card with map pin, coordinates, operational milestones               |
+-----------------------------------------------------------------------------------+
| [HSE & ESG COMMITMENT]                                                            |
|  Card 1: Zero Harm (Safety First)                                                 |
|  Card 2: Environmental Stewardship (Konservasi Kalimantan Timur)                  |
|  Card 3: Community Development (Pemberdayaan Warga Paser)                         |
+-----------------------------------------------------------------------------------+
| [LATEST NEWS & MEDIA CAROUSEL]                                                    |
|  Berita lifting migas, kunjungan kerja SKK Migas, kegiatan bakti sosial CSR       |
+-----------------------------------------------------------------------------------+
| [CORPORATE FOOTER]                                                                |
|  Logo PPRL & SKK Migas | Jakarta HQ & Paser Field Office | Quick Links | Copyright|
+-----------------------------------------------------------------------------------+
```

---

## 6. Fitur Interaktif & Keunggulan Pengguna (User Experience)
1. **Dynamic Language Switcher:** Pergantian teks instan Bahasa Indonesia <-> English tanpa memuat ulang halaman secara lambat.
2. **Micro-Interactions & Smooth Scroll:** Tombol dengan efek *hover gradient*, kartu informasi dengan *subtle lift animation*, dan *counter animation* pada angka statistik.
3. **Mobile-First Responsive Layout:** Menu drawer modern yang nyaman dioperasikan satu tangan pada perangkat smartphone, terinspirasi dari mobile menu Amman Mineral.
4. **Fast Loading & SEO Optimized:** Menggunakan format gambar modern WebP/AVIF, struktur heading semantik (`H1`, `H2`), dan meta tag OpenGraph lengkap.
