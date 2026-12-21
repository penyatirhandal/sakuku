# SakuKu

Aplikasi pencatat keuangan pribadi: dompet, transaksi, utang, piutang, dan target tabungan. Data tersimpan lokal di perangkat, dan berjalan **100% offline** (font Inter, Chart.js, ikon Lucide, dan jsPDF ikut dibundel).

Repo: [github.com/penyatirhandal/sakuku](https://github.com/penyatirhandal/sakuku)

## Fitur

- **Dashboard** — ringkasan saldo, pemasukan, pengeluaran, tabungan, grafik arus kas, dan transaksi terbaru.
- **Dompet, Utang, Piutang, Target Tabungan** — pencatatan lengkap dengan cicilan/riwayat piutang.
- **Dompet** — tombol tambah/kurangi saldo per dompet dengan riwayat aksi.
- **Transaksi aman** — pengeluaran ditolak jika nominal melebihi saldo dompet sumber.
- **Utang** — tombol bayar utang (bisa pilih dompet, saldo otomatis berkurang & tercatat).
- **Pengaturan** (tab **Atur**):
  - **Tema Tampilan** — mode terang (putih) & gelap, tersimpan otomatis dan ikon status bar Android mengikuti.
  - **Bar Status HP** — tampilkan atau sembunyikan bar status (jam, baterai, sinyal) bila mengganggu; preferensi tersimpan otomatis.
  - **Laporan PDF** — ekspor laporan keuangan minimalis (ringkasan, dompet, transaksi, utang, piutang, tabungan) dengan pilihan periode: Semua, 30 Hari, atau Bulan Ini.
  - **Backup & Pulihkan** — cadangkan seluruh data ke file JSON dan pulihkan kembali (dengan konfirmasi).
  - **Tentang & Data** — info penyimpanan dan reset ke data contoh.
- Di APK Android, file backup/PDF disimpan lewat dialog **Share** (pilih Files/Drive/WhatsApp, dll). Di browser, file langsung terunduh.

## Arsitektur

- **Web app** (`www/index.html`) — satu halaman HTML dengan CSS kustom mandiri.
- **Capacitor 9** — membungkus web app menjadi aplikasi Android native (Status Bar, Splash Screen, Filesystem, Share).
- **GitHub Actions** — setiap push ke `main` otomatis membangun APK debug dan menerbitkannya sebagai GitHub Release.

```
www/                    Web app (index.html, logo, font, Chart.js, Lucide, jsPDF lokal)
assets/                 Sumber gambar untuk generate icon & splash Android
android/                Project Android (Capacitor)
.github/workflows/      CI build APK
capacitor.config.ts     Konfigurasi Capacitor (appId, splash, status bar)
```

## Cara build & install di HP (tanpa PC)

1. Push perubahan ke branch `main` (atau jalankan workflow manual dari tab **Actions**).
2. Tunggu workflow **Build APK** selesai (± 3–8 menit).
3. Buka tab **Releases** di repo GitHub.
4. Unduh `SakuKu-debug.apk` dari release terbaru.
5. Buka file APK di HP → izinkan **Install unknown apps** untuk browser/file manager → install.

Update akan menimpa versi lama, dan data tetap aman selama app tidak di-uninstall. Semua build debug ditandatangani dengan `android/app/debug.keystore` yang sama agar update antar-build tidak ditolak sistem.

## Menjalankan secara lokal (untuk pengembangan tampilan)

```bash
npx serve www            # atau buka www/index.html langsung di browser
```

> Build APK lokal butuh JDK 21 + Android SDK. Cara termudah: biarkan GitHub Actions yang membangun.

## Perintah penting

| Perintah | Fungsi |
|---|---|
| `npm run cap:sync` | Sinkronkan web assets ke Android |
| `npm run android:build` | Build APK debug lokal (butuh JDK 21 + Android SDK) |
| `npm run assets:generate` | Regenerate icon & splash dari folder `assets/` |
| `npx cap open android` | Buka project di Android Studio |

## Mengganti icon aplikasi

1. Siapkan gambar sumber dan ganti `assets/icon-only.png`, `assets/icon-foreground.png`, `assets/icon-background.png`, `assets/splash.png`, dan `assets/splash-dark.png`.
2. Jalankan `npm run assets:generate`.
3. Commit `android/app/src/main/res/` lalu push.

Icon aplikasi SakuKu: lingkaran hitam dengan huruf **S** putih. Logo di dalam aplikasi memakai `www/assets/logo.png`.

## Data

- Semua data disimpan di **localStorage** WebView perangkat (termasuk preferensi tema).
- Gunakan **Buat Backup** di Pengaturan secara rutin. File backup JSON bisa dipulihkan lewat **Pulihkan Backup**.
- **Uninstall aplikasi = data hilang.**
- Jangan mengubah `appId` (`id.canacreid.sakuku`) setelah dipakai, karena akan dianggap aplikasi baru.

## Update versi

Edit `android/app/build.gradle`:

```gradle
versionCode 2      // naikkan setiap rilis
versionName "0.1.1"
```

Lalu push. Release akan otomatis dibuat dengan nama build terbaru.

## Troubleshooting

- **Workflow gagal di Gradle**: cek log step *Build debug APK*.
- **APK tidak bisa di-install**: pastikan mengizinkan install dari sumber tidak dikenal, dan uninstall versi dengan tanda tangan berbeda.
