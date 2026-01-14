# Dicoding Event App (Submission: Navigation & API)

Bahasa: **Kotlin**  
UI: mengikuti referensi Dicoding (Card list + Bottom Navigation + Detail + Search)

## Fitur Wajib (terpenuhi)
- Bottom Navigation: **Upcoming (active=1)** & **Finished (active=0)**
- List event dari API menampilkan **gambar + nama event**
- Detail event menampilkan:
  - Gambar (mediaCover/imageLogo)
  - Nama (name)
  - Penyelenggara (ownerName)
  - Waktu (beginTime)
  - Sisa kuota (quota - registrant)
  - Deskripsi HTML (HtmlCompat)
  - Tombol buka link (Implicit Intent)
- Indikator loading di semua request

## Fitur Opsional (terpenuhi)
- Home Fragment:
  - Max 5 upcoming (horizontal)
  - Max 5 finished (vertical)
- Search:
  - SearchView → endpoint `events?active=-1&q={keyword}`
- ViewModel + LiveData:
  - Data tidak reload saat rotasi (selama state Success sudah ada)
- Error handling:
  - Error view + tombol retry

---

## Cara Menjalankan (Step-by-step)

### 1) Ekstrak ZIP
- Ekstrak file ZIP project ke folder, contoh:
  `D:\DicodingEvent`

### 2) Buka di Android Studio
- Android Studio → **File → Open** → pilih folder `DicodingEvent`
- Tunggu Gradle Sync selesai

### 3) Jika Gradle Sync gagal karena wrapper (jar custom)
Wrapper sudah disertakan di `gradle/wrapper/gradle-wrapper.jar`.

Kalau Anda memakai proxy/VPN yang memblok download Gradle:
- Pastikan internet stabil
- Coba ulangi Sync
- Atau ganti jaringan/hotspot

### 4) Jalankan aplikasi
- Pilih device emulator/HP
- Klik Run (▶)

---

## Catatan Penting (sesuai tips Dicoding)
Jika emulator saat membuka browser menjadi black screen:
- Edit AVD → **Emulated Performance (Graphics)**: ubah dari **Hardware** ke **Software**.

---

## Struktur Kode (ringkas)
- `ui/home` → HomeActivity + HomeFragment (opsional)
- `ui/list` → UpcomingFragment + FinishedFragment + Adapter
- `ui/detail` → DetailActivity
- `ui/search` → SearchActivity
- `data/api` → Retrofit ApiService
- `data/repository` → Repository (safeCall)
- `core` → UiState
