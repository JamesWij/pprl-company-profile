# Estimasi Biaya Infrastruktur Cloud (Corporate Tier - Unified Monolithic Architecture)

Dokumen ini berisi rincian estimasi biaya operasional *cloud server* untuk website *Company Profile & CMS* PPRL dengan arsitektur **Satu Aplikasi Terpadu (Single Application Monolith - Spring Boot + Thymeleaf)**.

Dengan mengonsolidasikan portal publik dan CMS Admin (`/admin`) ke dalam 1 aplikasi Spring Boot enterprise, arsitektur infrastruktur menjadi **jauh lebih efisien, hemat biaya operasional bulanan hingga 45%, serta lebih mudah dipelihara dan diamankan**.

---

## Rincian Biaya (Per Bulan)

| Komponen Sistem | Rekomendasi Produk | Deskripsi Produk | Estimasi Biaya | Langkah & Cara Pembayaran |
| :--- | :--- | :--- | :--- | :--- |
| **Unified App Hosting** <br>*(Public Web + CMS /admin)* | **DigitalOcean App Platform / Droplet VPS** *(Basic/Pro 2GB RAM)* | Server cloud container/VPS untuk menjalankan aplikasi Spring Boot (Java 21). Melayani website publik dan panel Admin CMS (`/admin`) secara terpadu 24/7 dengan zero-downtime deployment. | **$12 - $20 / bln** | 1. Buka cloud.digitalocean.com & login akun perusahaan.<br>2. Masuk menu **Billing** & masukkan kartu kredit/corporate card.<br>3. Pilih **Apps** (Docker/JAR) atau **Droplet VPS 2GB**.<br>4. Tagihan terdebit otomatis (auto-debit) di akhir siklus bulanan. |
| **Managed Database** <br>*(Data Berita, Metrik, Kontak)* | **DigitalOcean Managed DB (PostgreSQL)** / *Embedded DB* | Database relational PostgreSQL terkelola penuh dengan fitur **Automated Daily Backup** & *Point-in-Time Recovery* untuk keamanan data korporat. *(Dapat juga menggunakan embedded persistent DB H2 untuk efisiensi awal).* | **$15 / bln** <br>*(atau $0 jika embedded)* | 1. Di dashboard DigitalOcean, klik **Create > Databases**.<br>2. Pilih tipe **PostgreSQL 16**.<br>3. Tagihan digabung otomatis ke invoice kartu kredit DigitalOcean yang sama. |
| **Media Storage & CDN** <br>*(Foto HD & Dokumen PDF)* | **AWS S3 + AWS CloudFront** | Penyimpanan aset media dan file laporan resmi perusahaan dengan proteksi caching global dan keamanan tingkat tinggi. | **~$5 - $10 / bln** <br>*(Pay-as-you-go)* | 1. Buka portal.aws.amazon.com & registrasi akun AWS.<br>2. Masukkan Corporate Card pada **Billing Preferences**.<br>3. Tagihan auto-debit bulanan pascabayar sesuai jumlah GB yang terpakai. |
| **Domain Name** <br>*(Alamat Web Resmi)* | **Niagahoster / Namecheap** | Pendaftaran resmi alamat website perusahaan (misal: *pasirpetroleum.com* atau *.co.id*). | **~$1.5 / bln** <br>*(Dibayar ~$15-$20 / tahun)* | 1. Cari ketersediaan domain di niagahoster.co.id.<br>2. Masukkan ke keranjang, pilih durasi **1 Tahun**.<br>3. Pilih pembayaran via **Transfer Bank / VA / QRIS**.<br>4. Selesaikan transfer, domain langsung aktif 1 tahun penuh. |

---

### Perbandingan Total Estimasi Biaya:
* **Arsitektur Lama (2 Aplikasi Terpisah - Frontend + Backend):** ~$71.5 - $81.5 / bulan (~Rp 1,1 Jt - Rp 1,3 Jt).
* **Arsitektur Baru (1 Aplikasi Terpadu Spring Boot + CMS):** **~$33.5 - $46.5 / bulan** 
  *(Sekitar **Rp 520.000 - Rp 730.000 / bulan** — Hemat ~45%).*

---

## Keunggulan Arsitektur 1 Aplikasi (Spring Boot + Thymeleaf)
1. **Efisiensi Server & Biaya:** Tidak perlu membayar 2 hosting server terpisah (Vercel + Backend API). Seluruh request website publik dan `/admin` diproses efisien dalam 1 runtime Java.
2. **Keamanan Enterprise Terpadu:** Dilengkapi Spring Security dengan enkripsi password BCrypt, proteksi CSRF otomatis pada semua formulir, session cookie berbasis HTTP-Only, dan role-based access control (`ROLE_ADMIN`).
3. **Data Independen & Portabel:** Menggunakan Spring Data JPA yang dapat berjalan langsung secara lokal (H2 file-based persistence) tanpa setup manual, dan siap dihubungkan ke PostgreSQL produksi hanya dengan mengganti URL di `application.properties`.
4. **Bilingual (i18n) Bawaan:** Dukungan Bahasa Indonesia (`id`) dan Bahasa Inggris (`en`) ditangani langsung oleh Spring MessageSource tanpa latency dari client-side translation.
5. **SSL/HTTPS Gratis:** Sertifikat SSL/TLS sudah terpasang otomatis dari cloud provider tanpa biaya tahunan.
