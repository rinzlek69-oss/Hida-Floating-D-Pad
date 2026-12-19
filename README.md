# Hida Floating D-Pad

<p align="center">
  <img src="docs/logo.png" width="400" alt="Hida Floating D-Pad">
</p>

<p align="center">
  <img src="docs/screenshot.png" width="300" alt="Tampilan aplikasi">
</p>

D-pad di layar yang melayang di atas aplikasi apa pun yang sedang kamu pakai dan berfungsi
seperti remote TV.

Banyak aplikasi Android TV dirancang untuk remote fisik, sehingga sulit atau mustahil
dioperasikan lewat sentuhan di HP atau tablet. D-pad ini mengirim penekanan tombol remote yang
asli, sehingga aplikasi merespons persis seperti terhadap remote sungguhan.

## Fitur

- Tombol **Atas, Bawah, Kiri, Kanan, OK, Back, Home, dan Menu**
- Geser ke mana saja di layar lewat bagian **Geser** di bagian atas D-pad
- D-pad selalu tetap berada di dalam layar, termasuk saat layar berputar
- Jika D-pad terlepas atau keluar layar, aplikasi memasangnya kembali secara otomatis
- Tombol **✕** untuk menutup D-pad, dan tombol **Tampilkan D-pad** di menu utama untuk
  memunculkannya lagi di posisi awal
- Tampilan menu bertema gelap yang menunjukkan status izin dan Shizuku

## Yang kamu butuhkan

Perangkat Android 8.0 atau lebih baru, dan **[Shizuku]**.

Android tidak mengizinkan aplikasi biasa mengirim penekanan tombol ke aplikasi lain — itu
operasi yang memerlukan hak istimewa (privileged), dan aplikasi biasa yang terpasang tidak
bisa melakukannya. Shizuku adalah aplikasi pembantu yang terkenal dan memberikan hak istimewa
tersebut, tanpa root. Gratis dan tersedia di Play Store.

Cara menjalankan Shizuku tanpa komputer (lihat di bawah) membutuhkan **Android 11 atau lebih
baru**.

Hal yang perlu diketahui sejak awal: **Shizuku berhenti setiap kali perangkat di-reboot** dan
harus dijalankan lagi. Hanya butuh sekitar sepuluh detik dan tidak memerlukan komputer.

## Pengaturan

1. Pasang [Shizuku] dari Play Store.
2. Jalankan Shizuku (lihat bagian di bawah).
3. Pasang Hida Floating D-Pad.
4. Buka aplikasinya. Di Android 13 ke atas, izinkan notifikasi saat diminta.
5. Ketuk **1. Izinkan tampil di atas aplikasi lain**, lalu aktifkan izinnya.
6. Ketuk **2. Beri izin Shizuku**, lalu izinkan saat Shizuku menanyakan.
7. Ketuk **3. Tampilkan D-pad**, lalu buka aplikasi yang ingin kamu kendalikan.

Status ketiga izin di bagian atas menu akan berubah menjadi ✓ jika sudah siap.

## Menjalankan Shizuku, dan menjalankannya lagi setelah reboot

Tanpa komputer atau kabel:

1. **Pengaturan → Opsi pengembang → Debugging nirkabel**, aktifkan. HP harus tersambung ke
   Wi-Fi. Jika Opsi pengembang belum muncul, buka **Pengaturan → Tentang ponsel** lalu ketuk
   **Nomor build** sebanyak 7 kali.
2. Buka **Shizuku** dan ketuk **Start via Wireless debugging**.
3. Hanya pada pertama kali, Shizuku akan meminta kamu melakukan pairing dengan kode yang
   ditampilkan di layar Opsi pengembang yang sama. Setelahnya, pairing itu akan diingat.

**Tips:** Opsi pengembang memungkinkan kamu menambahkan ubin **Debugging nirkabel** ke
Pengaturan Cepat, sehingga rutinitas setelah reboot lebih cepat.

## Jika ada masalah

- **D-pad muncul tapi tidak ada reaksi:** biasanya Shizuku belum berjalan, atau izinnya belum
  diberikan. Cek status di menu utama, jalankan Shizuku lagi jika perlu.
- **D-pad tidak muncul:** pastikan izin tampil di atas aplikasi lain sudah aktif. Di beberapa HP
  (Xiaomi, Oppo, Vivo, dan sejenisnya) izin tersebut dan izin berjalan di latar belakang harus
  diaktifkan manual di pengaturan aplikasi.
- **D-pad hilang setelah berpindah aplikasi:** ketuk **Tampilkan D-pad** lagi di menu utama. Jika
  sering terjadi, buka **Pengaturan → Aplikasi → Hida Floating D-Pad → Baterai** lalu pilih
  **Tanpa batasan**.

## Memperbarui aplikasi

Hapus versi lama sebelum memasang versi baru. APK yang dibangun otomatis memakai kunci
penanda tangan debug yang berbeda di setiap build, sehingga Android menolak pembaruan di atas
versi lama. Izin yang sudah diberikan perlu diberikan ulang.

## Membangun sendiri

Kamu membutuhkan JDK 17, Android SDK (`compileSdk` 34), dan Gradle 8.9. Dari folder proyek:

```bash
gradle assembleDebug
```

Hasilnya ada di `app/build/outputs/apk/debug/`. Android Studio juga bisa membuka proyek ini
langsung.

[Shizuku]: https://shizuku.rikka.app/

## Kredit

- justin-reid — https://github.com/justin-reid
- RevelationWH (Hida)
- Terinspirasi dari proyek [floating-dpad](https://github.com/justin-reid/floating-dpad)
