# Hida Floating D-Pad

<p align="center">
  <img src="docs/logo.png" width="400" alt="Hida Floating D-Pad">
</p>

<p align="center">
  <img src="docs/screenshot.png" width="300" alt="Tampilan aplikasi">
</p>

<p align="center">
  <img src="docs/demo.gif" width="640" alt="Demo penggunaan Hida Floating D-Pad">
</p>

D-pad di layar yang melayang di atas aplikasi apa pun yang sedang kamu pakai dan berfungsi
seperti remote TV.

Aplikasi Smart TV umumnya dirancang untuk navigasi menggunakan remote control (D-pad), sehingga sulit dioperasikan melalui layar sentuh pada perangkat Android.
Dengan aplikasi ini, pengguna dapat menavigasi antarmuka aplikasi Smart TV seperti Moviebox TV secara optimal di perangkat Android Mobile.

## Fitur

- Dilengkapi tombol **Atas, Bawah, Kiri, Kanan, OK, Back, Home, dan Menu** seperti remote TV
  sungguhan.
- Pindahkan posisi D-pad ke mana saja di layar dengan menahan tulisan **Geser** di bagian atas.
- Posisi D-pad akan selalu berada di dalam batas layar, termasuk saat orientasi layar berputar.
- Jika D-pad tergeser atau keluar dari layar, aplikasi akan mengembalikan posisinya secara otomatis.
- Tombol **✕** untuk menutup D-pad, serta tombol **Tampilkan D-pad** di menu utama untuk
  memunculkannya kembali di posisi awal.
- Menu utama menampilkan status izin dan koneksi Shizuku secara langsung.

## Yang kamu butuhkan

Perangkat Android 8.0 atau lebih baru, dan **[Shizuku]**.

Android tidak mengizinkan aplikasi biasa mengirimkan input tombol ke aplikasi lain—tindakan
tersebut memerlukan hak akses khusus (*privileged*), sehingga aplikasi yang diinstal secara
biasa tidak bisa melakukannya. Shizuku adalah aplikasi pendamping populer yang menyediakan
akses tersebut tanpa perlu *root*. Aplikasi ini gratis dan tersedia di Play Store.

Untuk menjalankan Shizuku tanpa komputer (lihat caranya di bawah), diperlukan **Android 11 atau
lebih baru**.

Satu hal yang perlu diingat: **Shizuku akan berhenti setiap kali perangkat di-*restart*** dan
harus diaktifkan kembali. Prosesnya cuma butuh sekitar sepuluh detik dan tidak memerlukan komputer.

## Penyiapan

1. Instal [Shizuku] dari Play Store.
2. Jalankan Shizuku (lihat bagian di bawah).
3. Instal Hida Floating D-Pad.
4. Buka aplikasinya. Pada Android 13 ke atas, izinkan notifikasi saat diminta.
5. Ketuk **1. Izinkan tampil di atas aplikasi lain**, lalu aktifkan izinnya.
6. Ketuk **2. Beri izin Shizuku**, lalu pilih izinkan saat muncul permintaan dari Shizuku.
7. Ketuk **3. Tampilkan D-pad**, lalu buka aplikasi yang ingin kamu kendalikan.

Ketiga status izin di bagian atas menu akan berubah menjadi ✓ jika semuanya sudah siap.

## Menjalankan Shizuku (dan mengaktifkannya lagi setelah *restart*)

Tanpa komputer atau kabel:

1. Buka **Pengaturan → Opsi pengembang → Debugging nirkabel**, lalu aktifkan. Pastikan HP
   tersambung ke Wi-Fi. Jika menu Opsi pengembang belum muncul, buka **Pengaturan → Tentang ponsel**
   lalu ketuk **Nomor build** sebanyak 7 kali.
2. Buka **Shizuku** dan ketuk **Start via Wireless debugging**.
3. Khusus untuk penggunaan pertama, Shizuku akan meminta kamu melakukan *pairing* dengan kode
   yang muncul di layar Opsi pengembang. Setelah itu, perangkat akan diingat secara otomatis.

**Tips:** Di Opsi pengembang, kamu bisa menambahkan pintasan (*tile*) **Debugging nirkabel** ke
Pengaturan Cepat (Quick Settings) agar proses aktivasi ulang setelah *restart* jauh lebih praktis.

## Jika ada kendala

- **D-pad muncul tapi tidak ada respons:** Biasanya karena Shizuku belum aktif atau izinnya belum
  diberikan. Cek status di menu utama dan jalankan ulang Shizuku jika perlu.
- **D-pad tidak muncul:** Pastikan izin "tampil di atas aplikasi lain" sudah aktif. Pada beberapa
  merek HP (seperti Xiaomi, Oppo, Vivo, dan sejenisnya), izin ini serta izin berjalan di latar
  belakang perlu diaktifkan secara manual di pengaturan aplikasi.
- **D-pad hilang atau berada di luar layar (misalnya setelah layar berputar):** ketuk **Tampilkan D-pad** lagi di menu utama, dan D-pad akan muncul kembali di posisi awal. Jika
  sering terjadi, buka **Pengaturan → Aplikasi → Hida Floating D-Pad → Baterai**, lalu pilih
  **Tanpa batasan**.

## Memperbarui aplikasi

Hapus (*uninstall*) versi lama terlebih dahulu sebelum menginstal versi baru. File APK yang dibuat
secara otomatis menggunakan kunci tanda tangan (*signing key*) *debug* yang berbeda di setiap
*build*, sehingga Android akan menolak pembaruan jika langsung ditimpa. Setelah versi baru
terpasang, izin aplikasi perlu diaktifkan ulang.

## Build App kamu sendiri

Kamu membutuhkan JDK 17, Android SDK (`compileSdk` 34), dan Gradle 8.9. Dari folder proyek:

```bash
gradle assembleDebug
```

Hasilnya ada di `app/build/outputs/apk/debug/`. Android Studio juga bisa membuka proyek ini
langsung.

[Shizuku]: https://shizuku.rikka.app/

## Kredit

- RevelationWH (Hida)
- justin-reid — https://github.com/justin-reid
- Terinspirasi dari proyek [floating-dpad](https://github.com/justin-reid/floating-dpad)
