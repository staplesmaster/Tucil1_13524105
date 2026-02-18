# Tucil 1 IF2211 — Queens Game Solver

## Penjelasan Singkat

Program ini merupakan solver untuk permainan **Queens**, sebuah puzzle di mana pemain harus menempatkan tepat satu queen pada setiap baris papan berukuran N×N dengan aturan:

1. Setiap baris, kolom, dan wilayah warna hanya boleh memiliki tepat satu queen.
2. Tidak ada dua queen yang bersebelahan, termasuk secara diagonal yang berdekatan.

Program menyediakan dua pilihan algoritma penyelesaian:

- **Backtracking** — melakukan validasi di setiap langkah dan mundur ketika ditemukan konflik, sehingga jauh lebih efisien.
- **Brute Force Murni** — mengiterasi seluruh kemungkinan kombinasi penempatan dan memvalidasi setiap kombinasi secara utuh di akhir.

Program juga menyediakan opsi untuk menampilkan setiap iterasi secara live, serta menyimpan solusi ke file `.txt`.

## Requirement

- **Java Development Kit (JDK)** versi 21 atau lebih baru
- Terminal / Command Prompt

Tidak diperlukan library atau framework tambahan.

## Cara Kompilasi

```bash
cd src
javac Main.java Point.java
```

## Cara Menjalankan

```bash
cd src
java Main
```

## Cara Penggunaan

1. Pilih metode input:
   - **[1] Input Manual (CLI)** — ketik papan baris per baris, akhiri dengan baris kosong (Enter).
   - **[2] Input File txt** — masukkan nama file (file harus berada di folder `test/`).
   - **[3] Keluar dari Program**.

2. Pilih algoritma: **[1] Backtracking** atau **[2] Pure Brute Force**.

3. Pilih apakah ingin menampilkan setiap iterasi: **[1] Ya** atau **[2] Tidak**.

   > Untuk papan berukuran besar, disarankan memilih **Tidak** agar program berjalan lebih cepat.

4. Program akan menampilkan hasil solusi, waktu pencarian, dan jumlah kasus yang ditinjau.

5. Setelah selesai, program menawarkan opsi untuk menyimpan solusi ke file `.txt` di folder `test/`.

### Contoh Format Input (file txt)

```
AAAAA
BBBBC
DDECC
DDEEE
DDFFF
```

Setiap karakter merepresentasikan warna wilayah pada papan. Papan harus berukuran N×N (minimal 4×4).

## Struktur Program

```
Tucil1_13524105/
├── README.md
├── bin/
├── doc/
│   └── Laporan.tex
├── src/
│   ├── Main.java
│   └── Point.java
└── test/
    └── (file test .txt)
```

## Author

**Nicholas Luis Chandra** — 13524105  
Program Studi Teknik Informatika  
Institut Teknologi Bandung
