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
