package com.diajak.app.data

import androidx.compose.ui.graphics.Color

object Me {
    const val name = "Anggy Saputra"
    const val first = "Anggy"
    const val email = "anggy.saputra@gmail.com"
    const val city = "Yogyakarta, Indonesia"
}

data class Event(
    val id: Int, val title: String, val cat: String, val loc: String, val city: String,
    val day: String, val time: String, val price: Int, val rating: Double, val reviews: Int,
    val quota: Int, val joined: Int, val organizer: String,
    val g1: Color, val g2: Color, val emoji: String, val desc: String,
)

data class Chat(val emoji: String, val name: String, val last: String, val time: String)
data class Review(val who: String, val stars: Int, val text: String)

fun rupiah(n: Int): String = "Rp" + "%,d".format(n).replace(',', '.')

val Categories = listOf("Semua", "Kebugaran", "Lari", "Olahraga", "E-sport", "Hiking", "Kreatif")

val SampleEvents = listOf(
    Event(1, "Community E-Sport Sparring Night & Watch Party", "E-sport", "GBK Arena, Senayan",
        "Tanah Abang, Jakarta Pusat", "Jumat, 4 Des 2026", "19.00–21.00 WIB", 50000, 4.9, 110, 30, 24,
        "E-Sport Community Jakarta", Color(0xFF2D3340), Color(0xFF6B7280), "🎮",
        "Sparring seru dan nonton bareng bersama komunitas e-sport. Dapat air mineral gratis dan akses penuh ke fasilitas gym selama ajakan berlangsung."),
    Event(2, "Fun Run 5K Pagi di Jalan Sudirman", "Lari", "Bundaran HI, Jakarta",
        "Menteng, Jakarta Pusat", "Minggu, 6 Des 2026", "05.30–08.00 WIB", 35000, 4.8, 86, 60, 47,
        "Lari Pagi Jakarta", Color(0xFF3F8F5A), Color(0xFF9BD3A6), "🏃",
        "Lari santai 5 kilometer untuk semua level. Ada pemanasan bersama, air minum di titik henti, dan foto bersama di garis akhir."),
    Event(3, "Mabar Futsal Malam Mingguan", "Olahraga", "Lapangan Kemang Futsal",
        "Mampang, Jakarta Selatan", "Sabtu, 5 Des 2026", "20.00–22.00 WIB", 45000, 4.7, 64, 20, 15,
        "Futsal Kemang Club", Color(0xFF2563A8), Color(0xFF7FB2E8), "⚽",
        "Main futsal campur level, tim dibagi di lokasi. Sewa lapangan dan rompi sudah termasuk."),
    Event(4, "Yoga Sunrise di Taman Kota", "Kebugaran", "Taman Suropati, Menteng",
        "Menteng, Jakarta Pusat", "Minggu, 6 Des 2026", "06.00–07.30 WIB", 60000, 5.0, 42, 25, 19,
        "Sunrise Yoga ID", Color(0xFFC2703D), Color(0xFFF2C28F), "🧘",
        "Kelas yoga pemula di ruang terbuka dipandu instruktur bersertifikat. Matras bisa dipinjam di lokasi."),
)

val SampleChats = listOf(
    Chat("🎮", "Sparring Night Crew", "Jangan lupa bawa controller ya", "09.12"),
    Chat("🏃", "Fun Run 5K", "Kumpul jam 05.15 di titik start", "Kemarin"),
    Chat("⚽", "Futsal Kemang", "Siapa yang bawa bola?", "Kemarin"),
)

val SampleReviews = listOf(
    Review("Rina Putri", 5, "Acaranya seru banget, penyelenggara ramah dan tepat waktu."),
    Review("Budi Santoso", 4, "Lokasi mudah dijangkau, semoga ada sesi lanjutan."),
    Review("Sari Dewi", 5, "Suasananya hangat, banyak kenalan baru."),
)
