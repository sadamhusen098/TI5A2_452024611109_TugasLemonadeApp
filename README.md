# Tugas Lemonade App — Practice Problem (Jetpack Compose)

| | |
|---|---|
| **Nama** | Sadam Husen |
| **NIM** | 452024611109 |
| **Kelas** | TI5A2 |
| **Semester** | 5 |
| **Mata Kuliah** | Pemrograman Perangkat Bergerak (Android) |

## 🍋 Deskripsi

Aplikasi **Lemonade** dari modul *practice problem* Google Developer Codelab
[*Menambahkan Tombol ke Aplikasi*](https://developer.android.com/codelabs/basic-android-kotlin-compose-button-click-practice-problem).
Latihan mandiri: menyusun aplikasi dari instruksi spesifik + aset resmi + alur
logika visual yang sudah ditentukan.

## 🔄 Alur Aplikasi (State Machine — 4 tahap berurutan)

| State | Gambar | Aksi | Teks Panduan |
|---|---|---|---|
| **1. Pohon Lemon** | `lemon_tree` | Ketuk untuk memetik lemon | *Tap lemon tree to select a lemon* |
| **2. Peras Lemon** | `lemon_squeeze` | Ketuk **2–4 kali (acak)** sampai habis | *Tap the lemon as many times as it takes to squeeze it* |
| **3. Minum** | `lemon_drink` | Ketuk es lemon untuk meminum | *Tap the lemonade to drink it* |
| **4. Gelas Kosong** | `lemon_restart` | Ketuk untuk mulai lagi dari State 1 | *Tap the empty glass to start again* |

## 🧠 Implementasi Kunci

```kotlin
enum class LemonadeState { PICK_LEMON, SQUEEZE_LEMON, DRINK, RESTART }

// State Hoisting — logika bisnis dipisah dari UI
var lemonadeState by remember { mutableStateOf(LemonadeState.PICK_LEMON.ordinal) }
var squeezeCount by remember { mutableStateOf(0) }  // target ketukan (2..4)
var squeezeDone by remember { mutableStateOf(0) }   // ketukan terpenuhi

// State 1 -> 2: tentukan jumlah perasan acak
squeezeCount = (2..4).random()
// State 2 -> 3: cukup ketukan -> lanjut minum
if (squeezeDone >= squeezeCount) { lemonadeState = LemonadeState.DRINK.ordinal }
```

## 🖼️ Screenshot (emulator silatku_qa)

| State 1 — Pohon | State 2 — Peras | State 3 — Minum | State 4 — Kosong |
|:---:|:---:|:---:|:---:|
| ![s1](screenshots/01-state1-pohon.png) | ![s2](screenshots/02-state2-peras.png) | ![s3](screenshots/03-state3-minum.png) | ![s4](screenshots/04-state4-kosong.png) |

## 🧪 Verifikasi

- Siklus 4 state berjalan berurutan tanpa crash (pohon → peras → minum → kosong → pohon)
- Jumlah ketukan peras **diacak tiap siklus**: teramati 2, 3, 4 ketukan di pengujian
- `adb logcat`: 0 crash
- Semua teks & contentDescription dari `strings.xml` (0 hardcoded string)
- Build release signed (keystore lokal, tidak di-commit)

## 🔧 Build

```bash
./gradlew assembleDebug     # debug APK
./gradlew assembleRelease   # release APK signed
```
