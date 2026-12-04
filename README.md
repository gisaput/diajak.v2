# Diajak (Android · Kotlin · Jetpack Compose)

1. Buka folder ini di Android Studio (Koala atau lebih baru), tunggu Gradle sync.
   Jika diminta, biarkan Android Studio membuat Gradle wrapper (Gradle 8.7+).
2. Jalankan modul `app` di emulator / perangkat (minSdk 26).

Struktur:
- `ui/theme`      warna, tipografi, bentuk (TagShape), spacing, tema terang/gelap
- `ui/components` tombol, chip, search bar, kartu acara, kartu tag, bottom bar
- `ui/screens`    Login, Beranda, Favorit, Detail → Tinjau → Sukses, Aktivitas, Pesan, Profil, mode kreator
- `DiajakApp.kt`  state & navigasi sederhana (tanpa library navigasi)

Catatan: font Figtree belum disertakan (memakai font sistem). Taruh file .ttf di `res/font`
lalu ubah `Type.kt`. Login Google masih simulasi; untuk produksi pakai Credential Manager.
