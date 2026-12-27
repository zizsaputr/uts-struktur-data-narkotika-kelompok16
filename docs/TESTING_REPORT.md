# LAPORAN PENGUJIAN APLIKASI
## Sistem Pengelolaan Putusan Pengadilan Narkotika

## 1. Tujuan Pengujian

Pengujian dilakukan untuk memastikan seluruh struktur data dan algoritma pada aplikasi berjalan sesuai kebutuhan. Pengujian mencakup Linked List, Queue, Binary Tree, BST, AVL, Graph, BFS, DFS, Kruskal MST, Composite Index, impor CSV, validasi data, dan integrasi aplikasi.

## 2. Pengujian UTS

| No. | Pengujian | Hasil |
|---|---|---|
| 1 | Kompilasi seluruh file Java | Berhasil |
| 2 | Operasi dasar Linked List | Berhasil |
| 3 | Operasi dasar Queue (FIFO) | Berhasil |
| 4 | Pengujian integrasi struktur data | Berhasil |
| 5 | Impor 50 data putusan dari CSV | Berhasil, 50 data |
| 6 | Pencarian dan penghapusan Linked List | Berhasil |
| 7 | Filter data dan pemeriksaan provenance | Berhasil |
| 8 | Pencarian Queue tanpa mengubah urutan | Berhasil |
| 9 | Penambahan tiga data putusan | Berhasil |
| 10 | Pencatatan riwayat aktivitas (Audit) | Berhasil |
| 11 | Validasi data CSV tidak valid | Berhasil, 8 data ditolak |

### 2.1 Hasil Pengujian Validasi CSV

Hasil pengujian:
- Data berhasil: 1
- Data ditolak: 8
- Data tersimpan: 1
- Invariant: true

Jenis kesalahan yang berhasil dideteksi:
1. Case ID kosong.
2. Format tanggal tidak valid.
3. Berat barang bukti bukan angka.
4. Berat barang bukti negatif.
5. Nilai tuntutan negatif.
6. Nilai vonis negatif.
7. Nilai denda negatif.
8. Jenis narkotika kosong.

### 2.2 Hasil Pengujian Impor Dataset

Berdasarkan pengujian file `data/putusan-50.csv`:
- Data berhasil diimpor: 50
- Data gagal: 0
- Total data: 50
- Invariant: true

## 3. Pengujian Binary Tree, BST, dan AVL

Pengujian dilakukan menggunakan kelas:
- `AVLPutusanTest`
- `TreeIntegrationTest`

### 3.1 Pengujian Rotasi AVL

Empat kondisi rotasi AVL berhasil diuji:

| Jenis Rotasi | Jumlah Rotasi |
|---|---:|
| LL | 1 |
| RR | 1 |
| LR | 2 |
| RL | 2 |

Setelah rotasi, urutan inorder menghasilkan Case ID P001, P002, dan P003. Pengujian pencarian dan penghapusan juga berhasil.

### 3.2 Perbandingan BST dan AVL

Pengujian dilakukan menggunakan 10, 25, dan 50 data putusan.

| Jumlah Data | Tinggi BST | Tinggi AVL | Perbandingan Search BST | Perbandingan Search AVL |
|---:|---:|---:|---:|---:|
| 10 | 10 | 4 | 10 | 4 |
| 25 | 25 | 5 | 25 | 5 |
| 50 | 50 | 6 | 50 | 6 |

Hasil menunjukkan BST membentuk pohon yang semakin tinggi karena data dimasukkan berdasarkan urutan Case ID. AVL mempertahankan keseimbangan pohon sehingga tinggi dan jumlah perbandingan pencariannya lebih kecil pada pengujian tersebut.

Pada pengujian 50 data, AVL melakukan 44 rotasi. Traversal inorder pada BST dan AVL menghasilkan urutan Case ID yang terurut.

Pengujian penghapusan juga menunjukkan data berhasil dihapus dari BST dan AVL, sementara data pada Linked List utama tetap tersedia.

## 4. Pengujian Graph, BFS, DFS, dan Kruskal MST

Pengujian dilakukan menggunakan kelas:
- `GraphIntegrationTest`
- `GraphOperationTest`
- `GraphExperimentTest`

Graph dibangun menggunakan adjacency list dan memiliki bobot pada setiap edge. BFS menggunakan Queue, sedangkan DFS menggunakan rekursi.

### 4.1 Hasil Pengujian Graph Dataset

Hasil pengujian terhadap dataset 50 data:
- Data berhasil diimpor: 50
- Data gagal: 0
- Jumlah vertex: 50
- Jumlah edge: 48

Pengujian BFS dan DFS dilakukan dari dua titik awal.

**Penelusuran dari K-002:**
- BFS: K-002, K-003, K-021, K-013, K-011, K-012.
- DFS: K-002, K-003, K-021, K-013, K-011, K-012.
- BFS tanpa duplikasi: true.
- DFS tanpa duplikasi: true.

**Penelusuran dari K-003:**
- BFS: K-003, K-002, K-021, K-013, K-011, K-012.
- DFS: K-003, K-002, K-021, K-013, K-011, K-012.
- BFS tanpa duplikasi: true.
- DFS tanpa duplikasi: true.

Hasil tersebut menunjukkan bahwa BFS dan DFS berhasil menelusuri vertex tanpa menghasilkan duplikasi.

### 4.2 Pengujian Graph Kecil

Pengujian tambahan dilakukan menggunakan graph kecil dengan 7 vertex dan 4 edge.

Pembagian komponennya:
- Komponen pertama: A, B, C, D.
- Komponen kedua: E, F.
- Vertex terisolasi: G.

Hasil pengujian:

| Titik Awal | Hasil BFS | Hasil DFS |
|---|---|---|
| A | A, B, C, D | A, B, D, C |
| E | E, F | E, F |
| G | G | G |

Pengujian ini menunjukkan bahwa BFS dan DFS dapat menangani graph yang memiliki beberapa komponen terpisah serta vertex terisolasi.

### 4.3 Pengujian Operasi Graph

Pengujian operasi dasar Graph dilakukan menggunakan kelas `GraphOperationTest`.

Hasil pengujian:

| No. | Operasi | Hasil |
|---|---|---|
| 1 | Menambahkan 4 vertex | Berhasil |
| 2 | Menambahkan 3 edge | Berhasil |
| 3 | Mencari vertex A | Ditemukan |
| 4 | Mencari vertex Z yang tidak tersedia | Tidak ditemukan |
| 5 | Menghapus edge A-B | Berhasil |
| 6 | Menghapus vertex C | Berhasil |

Hasil setelah operasi penghapusan:
- Jumlah vertex awal: 4.
- Jumlah edge awal: 3.
- Setelah edge A-B dihapus, jumlah edge menjadi 2.
- Setelah vertex C dihapus, jumlah vertex menjadi 3.
- Jumlah edge setelah vertex C dihapus menjadi 1.
- Vertex C tidak lagi ditemukan.
- Edge yang terhubung dengan vertex C ikut terhapus.

Graph akhir berisi vertex A, B, dan D, dengan hubungan antara B dan D. Hasil tersebut menunjukkan bahwa operasi penambahan, pencarian, dan penghapusan pada Graph berjalan sesuai hasil pengujian.

### 4.4 Hasil Pengujian Kruskal MST/MSF

Hasil pengujian Kruskal pada dataset 50 data:
- Jumlah vertex: 50
- Jumlah edge awal: 48
- Edge yang dipilih: 32
- Jumlah komponen: 18
- Total bobot: 300.6177 gram

Karena graph tidak terhubung, hasil algoritma Kruskal berupa Minimum Spanning Forest (MSF), bukan satu Minimum Spanning Tree yang menghubungkan seluruh vertex.

Jumlah edge terpilih sesuai dengan rumus:

**V - C = 50 - 18 = 32 edge**

Kruskal mengurutkan edge berdasarkan bobot terkecil, kemudian memilih edge yang tidak membentuk siklus. Edge yang membentuk siklus tidak dipilih.

### 4.5 Eksperimen Graph

Pengujian dilakukan menggunakan beberapa ukuran dataset.

| Jumlah Data | Vertex | Edge | Komponen | Edge Terpilih | Total Bobot |
|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 10 | 4 | 6 | 41.8445 gram |
| 25 | 25 | 27 | 7 | 18 | 223.0063 gram |
| 50 | 50 | 48 | 18 | 32 | 300.6177 gram |

Jumlah edge terpilih sesuai dengan rumus V - C, yaitu jumlah vertex dikurangi jumlah komponen. Hal ini menunjukkan bahwa hasil MSF membentuk pohon pada setiap komponen yang terhubung.

## 5. Pengujian Composite Index

Composite Index digunakan untuk mencari data berdasarkan kombinasi jenis narkotika dan nama pengadilan.

Pengujian dilakukan dengan masukan:
- Jenis narkotika: Sabu
- Pengadilan: Pengadilan Negeri Kendari

Hasil pencarian:
- Jumlah kombinasi indeks: 2
- Jumlah data ditemukan: 49

Hasil menunjukkan bahwa pencarian berdasarkan dua atribut dapat menemukan 49 data putusan yang sesuai dengan kriteria pengujian.

## 6. Daftar Kelas Pengujian

Kelas pengujian yang digunakan dalam proyek meliputi:

- `AuditTest`
- `AddThreeRecordsTest`
- `CSVImportTest`
- `CSVValidationTest`
- `FilterProvenanceTest`
- `IntegrasiTest`
- `LinkedListValidationTest`
- `MainTest`
- `QueueSearchTest`
- `QueueTest`
- `AVLPutusanTest`
- `TreeIntegrationTest`
- `GraphIntegrationTest`
- `GraphOperationTest`
- `GraphExperimentTest`

## 7. Analisis Kompleksitas Algoritma

### 7.1 Binary Search Tree (BST)

- Pencarian: rata-rata O(log n), kondisi terburuk O(n).
- Penyisipan: rata-rata O(log n), kondisi terburuk O(n).
- Penghapusan: rata-rata O(log n), kondisi terburuk O(n).

### 7.2 AVL Tree

- Pencarian: O(log n).
- Penyisipan: O(log n).
- Penghapusan: O(log n).
- Rotasi untuk menjaga keseimbangan membutuhkan O(1) pada setiap operasi rotasi.

### 7.3 Graph

- BFS: O(V + E).
- DFS: O(V + E).
- Penyimpanan adjacency list: O(V + E).

### 7.4 Kruskal

- Pengurutan edge: O(E log E).
- Operasi Disjoint Set Union: O(α(V)) secara amortisasi per operasi.
- Kompleksitas keseluruhan: O(E log E).

Keterangan:
- V adalah jumlah vertex.
- E adalah jumlah edge.
- n adalah jumlah data.
- α(V) adalah fungsi invers Ackermann yang tumbuh sangat lambat.

## 8. Kesimpulan

Berdasarkan pengujian yang telah dilaksanakan, implementasi struktur data dan algoritma pada aplikasi telah menunjukkan hasil sesuai dengan skenario pengujian.

Linked List dan Queue digunakan untuk pengelolaan data dan antrean. Binary Tree, BST, dan AVL digunakan untuk penerapan struktur pohon dan pencarian. Graph digunakan untuk merepresentasikan hubungan antarputusan serta melakukan penelusuran BFS dan DFS. Graph juga telah diuji melalui operasi penambahan vertex, penambahan edge, pencarian vertex, penghapusan edge, dan penghapusan vertex.

Algoritma Kruskal digunakan untuk membentuk Minimum Spanning Forest pada graph yang tidak terhubung. Composite Index digunakan untuk pencarian berdasarkan kombinasi dua atribut.

Pengujian dilakukan terhadap dataset 50 data putusan serta beberapa ukuran data untuk membandingkan kinerja struktur data.

**Status: Pengujian fitur yang tercantum telah dilaksanakan sesuai hasil yang dicatat dalam laporan ini.**
## Pengujian Struktur Data Utama (Singly Linked List)

Pengujian dilakukan terhadap implementasi `StrukturDataUtama` untuk memastikan operasi dasar Linked List berjalan dengan benar.

Hasil pengujian:
- Kondisi awal Linked List kosong berhasil.
- Penambahan tiga data berhasil.
- Pengambilan data berdasarkan indeks berhasil.
- Pencarian data berhasil, termasuk ketika data tidak ditemukan.
- Penghapusan data pertama, tengah, dan terakhir berhasil.
- Penghapusan seluruh data menggunakan `clear()` berhasil.
- Validasi konsistensi struktur menggunakan `validateInvariant()` menghasilkan `true` pada seluruh tahapan.

Kesimpulan: seluruh skenario pengujian Linked List utama berhasil dijalankan.

