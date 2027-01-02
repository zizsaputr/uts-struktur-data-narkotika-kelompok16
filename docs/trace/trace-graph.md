\# Trace Pengujian Graph, BFS, DFS, dan Kruskal



\## 1. Pengujian Graph Dataset



Data diimpor dari `putusan-50.csv`.



\- Jumlah data berhasil: 50

\- Jumlah data gagal: 0

\- Jumlah vertex: 50

\- Jumlah edge: 48



\## 2. Trace BFS dan DFS Dataset



Pengujian dilakukan menggunakan dua vertex awal yang berbeda.



\*\*Penelusuran dari K-002\*\*



\- BFS: K-002, K-003, K-021, K-013, K-011, K-012

\- DFS: K-002, K-003, K-021, K-013, K-011, K-012

\- Tidak terdapat vertex duplikat.



\*\*Penelusuran dari K-003\*\*



\- BFS: K-003, K-002, K-021, K-013, K-011, K-012

\- DFS: K-003, K-002, K-021, K-013, K-011, K-012

\- Tidak terdapat vertex duplikat.



BFS menggunakan Queue untuk menelusuri vertex berdasarkan tingkat kedekatan. DFS menggunakan rekursi untuk menelusuri vertex sedalam mungkin sebelum kembali ke vertex sebelumnya.



\## 3. Pengujian Graph Kecil



Pengujian tambahan menggunakan tujuh vertex dan empat edge.



\- Komponen pertama: A, B, C, D.

\- Komponen kedua: E, F.

\- Vertex terisolasi: G.



Hasil pengujian:



| Titik awal | BFS | DFS |

|---|---|---|

| A | A, B, C, D | A, B, D, C |

| E | E, F | E, F |

| G | G | G |



Hasil menunjukkan bahwa BFS dan DFS dapat menangani graph yang memiliki beberapa komponen terpisah serta vertex terisolasi.



\## 4. Trace Kruskal MST/MSF



Pengujian menggunakan graph dataset dengan 50 vertex dan 48 edge.



Hasil:

\- Edge terpilih: 32

\- Jumlah komponen: 18

\- Total bobot: 300,6177 gram

\- Hasil: Minimum Spanning Forest (MSF)



Pemeriksaan jumlah edge:



32 = 50 - 18



Hasil tersebut sesuai dengan rumus jumlah edge pada Minimum Spanning Forest, yaitu V - jumlah komponen.



Algoritma Kruskal mengurutkan edge berdasarkan bobot terkecil, kemudian memilih edge yang tidak membentuk siklus. Edge yang membentuk siklus ditolak.



\## 5. Kesimpulan



Pengujian menunjukkan bahwa implementasi Graph, BFS, DFS, dan Kruskal berjalan sesuai skenario yang diuji. Graph dapat menangani beberapa komponen terpisah dan vertex terisolasi. Kruskal menghasilkan Minimum Spanning Forest karena graph dataset tidak terhubung seluruhnya.


## 6. Trace Pengujian Operasi Graph

Pengujian dilakukan menggunakan empat vertex: A, B, C, dan D.

### 6.1 Pengujian Siklus

Dibuat tiga edge:
- A -- B dengan bobot 1.
- B -- C dengan bobot 2.
- C -- A dengan bobot 3.

Ketiga edge membentuk siklus A-B-C-A.

Hasil:
- BFS dari A: A, B, C.
- DFS dari A: A, B, C.
- Tidak ada vertex yang dikunjungi lebih dari satu kali.

### 6.2 Pengujian Edge Duplikat dan Input Tidak Valid

Pengujian mencoba menambahkan:
- Edge A-B yang sudah tersedia.
- Self-loop A-A.
- Bobot negatif.
- Bobot NaN.
- Bobot positif tak hingga.

Seluruh input tersebut ditolak dan jumlah edge tetap 3.

### 6.3 Pengujian Penghapusan Edge

Edge A-B dihapus.

Hasil:
- Edge A-B tidak tersedia dari sisi A.
- Edge B-A tidak tersedia dari sisi B.
- Jumlah edge tersisa 2.

### 6.4 Pengujian Penghapusan Vertex

Vertex B kemudian dihapus.

Hasil:
- Vertex B tidak lagi tersedia.
- Edge yang terhubung dengan B ikut dihapus.
- Edge A-C tetap tersedia.
- Tidak ditemukan edge yang menunjuk ke vertex yang sudah tidak ada.

Vertex C kemudian dihapus dan seluruh edge yang terhubung dengannya ikut dibersihkan.

### 6.5 Pengujian Input Penghapusan yang Tidak Ada

Penghapusan vertex Z dan edge A-Z tidak menyebabkan kerusakan pada Graph.

### 6.6 Ringkasan Hasil

Sebanyak 17 pemeriksaan otomatis berhasil dijalankan pada GraphOperationTest.

Pemeriksaan mencakup penambahan vertex, pencarian vertex, siklus, BFS, DFS, penolakan input tidak valid, penghapusan edge, penghapusan vertex, serta pemeriksaan edge menggantung.

Seluruh pemeriksaan menghasilkan status LULUS.

## 7. Trace Langkah demi Langkah BFS dan DFS

Pengujian menggunakan graph kecil dengan 7 vertex dan 4 edge:

- Komponen pertama: A-B-C-D
- Komponen kedua: E-F
- Vertex G: terisolasi

Urutan tetangga mengikuti urutan penambahan edge pada pengujian.

### 7.1 Trace BFS dari A

BFS menggunakan Queue (FIFO), yaitu vertex yang masuk lebih dahulu akan diproses lebih dahulu.

| Langkah | Vertex diproses | Queue setelah proses | Visited |
|---|---|---|---|
| 1 | A | B, C | A, B, C |
| 2 | B | C, D | A, B, C, D |
| 3 | C | D | A, B, C, D |
| 4 | D | Kosong | A, B, C, D |

Hasil BFS: A, B, C, D.

### 7.2 Trace DFS dari A

DFS menggunakan Stack (LIFO) melalui pemanggilan rekursif. Penelusuran mengikuti tetangga yang ditemukan lebih dahulu sampai tidak ada tetangga yang belum dikunjungi, kemudian melakukan backtracking.

| Langkah | Proses | Jalur pemanggilan | Visited |
|---|---|---|---|
| 1 | Mengunjungi A | A | A |
| 2 | Mengunjungi B | A ? B | A, B |
| 3 | Mengunjungi D | A ? B ? D | A, B, D |
| 4 | Tidak ada tetangga baru dari D, kembali ke B | A ? B | A, B, D |
| 5 | Tidak ada tetangga baru dari B, kembali ke A | A | A, B, D |
| 6 | Mengunjungi C | A ? C | A, B, D, C |
| 7 | Penelusuran selesai | Kembali dari A | A, B, D, C |

Hasil DFS: A, B, D, C.

### 7.3 Pengujian Komponen Terpisah

| Titik awal | Hasil BFS | Hasil DFS | Keterangan |
|---|---|---|---|
| E | E, F | E, F | Komponen kedua |
| G | G | G | Vertex terisolasi |

BFS dan DFS hanya mengunjungi vertex yang terhubung dengan titik awal. Vertex pada komponen lain tidak ikut dikunjungi.

### 7.4 Kesimpulan Trace

1. BFS menggunakan Queue dan mengunjungi vertex berdasarkan urutan antrean.
2. DFS menggunakan pemanggilan rekursif dan melakukan penelusuran sedalam mungkin sebelum backtracking.
3. Penggunaan visited mencegah vertex dikunjungi berulang kali.
4. Graph dapat memiliki beberapa komponen yang tidak saling terhubung.
5. Vertex terisolasi tetap dapat dikunjungi jika dijadikan titik awal.

## 8. Aturan Pembentukan Edge dan Penanganan Atribut Kosong

### 8.1 Aturan Pembentukan Edge

Graph dibentuk dari data putusan dengan aturan berikut:

1. Setiap putusan dengan Case ID valid menjadi vertex.
2. Dua putusan hanya dapat dihubungkan jika memiliki jenis narkotika yang sama.
3. Berat barang bukti kedua putusan harus berupa angka yang valid dan finite.
4. Setiap putusan memilih maksimal k kandidat tetangga dengan selisih berat terkecil.
5. Bobot edge dihitung menggunakan selisih absolut berat barang bukti:

   Bobot = |berat putusan asal - berat putusan tujuan|

6. Edge bersifat tidak berarah (undirected), sehingga hubungan disimpan pada kedua vertex.
7. Edge duplikat dan hubungan vertex dengan dirinya sendiri ditolak.

### 8.2 Penanganan Atribut Kosong pada CSV

Penanganan nilai kosong oleh CSVImporter:

| Atribut | Penanganan jika kosong |
|---|---|
| caseId | Baris ditolak |
| nomorPerkara | Baris ditolak |
| pengadilan | Baris ditolak |
| terdakwaKode | Baris ditolak |
| jenisNarkotika | Baris ditolak |
| tanggalPutusan | Diisi null |
| beratBarangBuktiGram | Diisi Double.NaN |
| tuntutanBulan | Diisi 0 |
| vonisBulan | Diisi 0 |
| dendaRupiah | Diisi 0 |
| Kolom teks opsional lainnya | Dipertahankan sebagai string kosong |

Nilai berat Double.NaN tidak digunakan untuk menghitung bobot edge. Putusan tersebut tetap dapat menjadi vertex, tetapi dilewati saat pencarian kandidat tetangga.

Jenis narkotika yang kosong ditolak saat import karena merupakan atribut wajib. Nilai angka yang tidak valid juga menyebabkan baris gagal diimpor.

### 8.3 Kesimpulan

Aturan ini menjaga agar edge hanya dibentuk dari putusan dengan jenis narkotika yang sama dan berat barang bukti yang valid. Penanganan atribut kosong mencegah nilai yang tidak valid digunakan dalam perhitungan bobot Graph.
