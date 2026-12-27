# ADR 0004: Penggunaan Graph, BFS, DFS, dan Kruskal MST

- **Status:** Accepted
- **Tanggal:** 26 Desember 2026

## Konteks

Sistem membutuhkan representasi hubungan antar-data putusan. Graph digunakan untuk mempelajari hubungan antarsimpul, penelusuran, dan pencarian Minimum Spanning Tree.

## Keputusan

Proyek menggunakan weighted undirected graph dengan adjacency list.

Ketentuan pembentukan graph:
- Setiap putusan menjadi satu vertex.
- Hubungan dibuat berdasarkan kesamaan jenis narkotika.
- Bobot edge dihitung dari nilai absolut selisih berat barang bukti dalam gram.
- Setiap putusan dihubungkan dengan hingga dua putusan terdekat yang memenuhi kriteria.
- Data dengan berat barang bukti yang tidak tersedia tidak digunakan untuk menghitung edge.

Penelusuran graph menggunakan:
- BFS dengan Queue.
- DFS dengan rekursi.

Pencarian Minimum Spanning Tree menggunakan algoritma Kruskal dan Disjoint Set. Jika graph tidak terhubung, hasilnya berupa Minimum Spanning Forest (MSF).

## Alasan Pemilihan

- Adjacency list memudahkan penyimpanan hubungan antarsimpul.
- Graph tak berarah menunjukkan hubungan yang berlaku dua arah.
- BFS menelusuri simpul berdasarkan tingkat kedekatan.
- DFS menelusuri cabang sedalam mungkin sebelum kembali.
- Kruskal memilih edge berdasarkan bobot terkecil tanpa membentuk siklus.

## Konsekuensi

- Graph dapat memiliki beberapa komponen yang tidak saling terhubung.
- Simpul tanpa edge tetap dipertahankan sebagai vertex.
- Nilai berat yang tidak tersedia tidak boleh dianggap nol.
- Hasil Kruskal pada graph yang tidak terhubung merupakan MSF, bukan satu MST yang menghubungkan seluruh vertex.
- Bobot edge menggunakan satuan gram.

## Implementasi

Diterapkan pada:
- `strukturdata.graph.GraphPutusan`
- `strukturdata.graph.KruskalMST`
- Menu Graph, BFS, DFS, dan Kruskal pada `strukturdata.PputusanManager`.