# Praktikum Pemrograman Mobile - Responsi 1
⚠️ **Peringatan:**  
Target SDK di `build.gradle` disarankan **diganti dari 35 menjadi 36**.  
> Catatan: Android Studio versi lama dan memori terbatas mungkin menyulitkan update ke versi terbaru.

## Identitas Mahasiswa

| Keterangan   | Data                  |
|-------------|----------------------|
| Nama        | Irfan Romadhon Widodo |
| NIM         | H1D023023            |
| Shift Asal  | Shift D              |
| Shift Baru  | Shift F              |

---

## Video Demo Aplikasi

![Demo Aplikasi](demo-sevilla-fc.gif)

*Catatan: Apabila load video terlalu lama, video demo dapat dilihat langsung di file demo-sevilla-fc.gif*

---

## Deskripsi Aplikasi

Aplikasi Sevilla FC Squad Manager menampilkan informasi lengkap tentang klub sepak bola Sevilla FC, mencakup sejarah klub, informasi pelatih kepala, dan daftar skuad pemain. Aplikasi menggunakan data real-time dari Football Data API.

**Fitur Utama:**
- Club History: Informasi sejarah Sevilla FC
- Head Coach: Detail pelatih kepala dan kontrak
- Team Squad: Daftar pemain dengan kategorisasi berdasarkan posisi

---

## Arsitektur Aplikasi

Aplikasi dibangun menggunakan arsitektur MVVM (Model-View-ViewModel) dengan struktur sebagai berikut:

```
app/
├── model/
│   ├── Player.kt
│   ├── Coach.kt
│   ├── Contract.kt
│   └── TeamResponse.kt
├── view/
│   ├── MainActivity.kt
│   ├── HeadCoachActivity.kt
│   └── TeamSquadActivity.kt
├── viewmodel/
│   ├── HeadCoachViewModel.kt
│   └── TeamSquadViewModel.kt
├── network/
│   ├── ApiService.kt
│   └── RetrofitClient.kt
└── adapter/
    └── PlayerAdapter.kt
```

---

## Alur Data Aplikasi

### 1. Head Coach Activity

**Proses pemanggilan data pelatih kepala:**

1. **Inisialisasi**
   - User membuka HeadCoachActivity dari MainActivity
   - Activity membuat instance HeadCoachViewModel
   - ViewModel memanggil `loadCoachData()` dengan team ID 559

2. **Request ke API**
   - RetrofitClient membuat HTTP GET request ke endpoint `/v4/teams/559`
   - Request dilengkapi dengan header `X-Auth-Token` untuk autentikasi
   - Base URL: `https://api.football-data.org/`

3. **Response Handling**
   - API mengembalikan JSON response berisi object TeamResponse
   - ViewModel mem-parsing data coach dari response body
   - Data disimpan dalam LiveData untuk observasi

4. **Update UI**
   - HeadCoachActivity mengobservasi perubahan LiveData
   - Saat data tersedia, UI diupdate dengan informasi:
     - Nama pelatih
     - Tanggal lahir
     - Kebangsaan
     - Periode kontrak (start - until)
   - Progress bar disembunyikan dan card pelatih ditampilkan

5. **Error Handling**
   - Jika request gagal, error message ditampilkan
   - Loading state dikelola melalui LiveData isLoading

### 2. Team Squad Activity

**Proses pemanggilan data skuad pemain:**

1. **Inisialisasi**
   - User membuka TeamSquadActivity dari MainActivity
   - RecyclerView dan PlayerAdapter diinisialisasi
   - ViewModel memanggil `loadSquadData()` dengan team ID 559

2. **Request ke API**
   - Request dikirim ke endpoint yang sama: `/v4/teams/559`
   - RetrofitClient menambahkan authentication header
   - Timeout diatur 30 detik untuk koneksi, read, dan write

3. **Response Handling**
   - API mengembalikan TeamResponse dengan array squad
   - ViewModel mem-parsing List<Player> dari response.squad
   - Data pemain disimpan dalam LiveData

4. **Adapter Processing**
   - TeamSquadActivity mengobservasi LiveData players
   - Method `updatePlayers()` dipanggil pada PlayerAdapter
   - Adapter memproses setiap player dan menentukan warna card:
     - Goalkeeper: Kuning (#FFEB3B)
     - Defender: Biru (#2196F3)
     - Midfielder: Hijau (#4CAF50)
     - Forward: Merah (#F44336)

5. **Rendering UI**
   - RecyclerView menampilkan daftar pemain dengan LinearLayoutManager
   - Setiap item player di-bind ke ViewHolder dengan data:
     - Nama pemain
     - Kebangsaan
     - Background color sesuai posisi

6. **Interaksi Detail**
   - User tap pada player card
   - Method `showPlayerDetail()` dipanggil
   - BottomSheetDialog muncul menampilkan detail lengkap:
     - Nama lengkap
     - Tanggal lahir
     - Negara asal
     - Posisi

---

## Integrasi API

**Football Data API Configuration:**

- **Base URL:** `https://api.football-data.org/`
- **Endpoint:** `GET /v4/teams/{id}`
- **Team ID:** 559 (Sevilla FC)
- **Authentication:** API Key via X-Auth-Token header

**Request Example:**
```
GET https://api.football-data.org/v4/teams/559
Headers:
  X-Auth-Token: 3f3fcbd71a0d49778xxxxxxxxxxx
```

**Response Structure:**
```json
{
  "coach": {
    "name": "string",
    "dateOfBirth": "string",
    "nationality": "string",
    "contract": {
      "start": "string",
      "until": "string"
    }
  },
  "squad": [
    {
      "name": "string",
      "position": "string",
      "dateOfBirth": "string",
      "nationality": "string"
    }
  ]
}
```

---

## Teknologi yang Digunakan

- **Kotlin** - Bahasa pemrograman
- **Retrofit** - REST API client
- **Gson** - JSON serialization/deserialization
- **OkHttp** - HTTP client dan logging interceptor
- **LiveData & ViewModel** - Android Architecture Components
- **View Binding** - Type-safe view access
- **RecyclerView** - Efficient list rendering
- **Material Design Components** - CardView, BottomSheet

---

## Screenshot Aplikasi

<table>
<tr>
<td><img src="screenshot-main.jpg" alt="Main Menu" width="250"></td>
<td><img src="screenshot-coach.jpg" alt="Head Coach" width="250"></td>
</tr>
<tr>
<td><img src="screenshot-squad.jpg" alt="Team Squad" width="250"></td>
<td><img src="screenshot-detail.jpg" alt="Player Detail" width="250"></td>
</tr>
</table>

---

## Cara Menjalankan

1. Clone repository
2. Buka project di Android Studio
3. Pastikan API key valid di `RetrofitClient.kt`
4. Sync Gradle dependencies
5. Run pada emulator atau device

---

**Developed by Irfan Romadhon Widodo - H1D023023**
