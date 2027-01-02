# CONTRIBUTIONS

## Informasi Proyek
- Nama: Sistem Pengelolaan Putusan Pengadilan Narkotika
- Repository: https://github.com/zizsaputr/uts-struktur-data-narkotika-kelompok16
- Anggota: Abdul Aziz Saputra dan Faizul Rahmat

## Pemetaan Kontribusi Anggota

### Abdul Aziz Saputra
GitHub: [abdulazizsaputra40](https://github.com/abdulazizsaputra40)

**Sub-CPMK 3 - Tree, BST, dan AVL**
- Kontribusi integrasi Binary Tree, BST, dan AVL.
- Implementasi dan integrasi tersedia pada PR #33.
- Commit terkait: `891d206`.
- Kelas terkait: `BinaryTree`, `BSTPutusan`, `AVLPutusan`.
- Pengujian terkait: `TreeIntegrationTest` dan `AVLPutusanTest`.
- Dampak: aplikasi dapat membentuk pohon, melakukan pencarian, traversal, dan pengelolaan data dengan AVL.

**Sub-CPMK 4 - Graph, BFS, dan DFS**
- Integrasi Graph berbasis adjacency list, BFS, dan DFS pada PR #33.
- Pengujian operasi Graph dan dokumentasi trace.
- Commit terkait: `891d206`, `fc2521d`, `fcf9fb0`, `bfa6699`, `8bbe867`, `3f89ead`, `2a4b311`.
- Kelas terkait: `GraphPutusan`, `GraphIntegrationTest`, `GraphOperationTest`.
- Method/operasi yang didokumentasikan: pembentukan vertex dan edge, pencarian, penghapusan, BFS, dan DFS.
- Dampak: hubungan antarputusan dapat direpresentasikan dan ditelusuri, termasuk graph bersiklus, komponen terpisah, dan vertex terisolasi.

**Sub-CPMK 5 - Minimum Spanning Tree**
- Integrasi algoritma Kruskal pada PR #33.
- Kelas terkait: `KruskalMST`.
- Pengujian dan eksperimen dicatat pada `GraphIntegrationTest` dan `GraphExperimentTest`.
- Commit dokumentasi terkait: `fc2521d`, `fcf9fb0`.
- Dampak: aplikasi dapat membentuk Minimum Spanning Forest ketika graph tidak terhubung dan menghitung total bobot.

**PR lain yang tercatat**
- PR #32: pencarian putusan multi-kategori.
- PR #31: agregasi statistik.
- PR #30: pengurutan vonis.
- PR #29: ekspor CSV dan TXT.
- PR #28: filter putusan.
- PR #23: dokumentasi penggunaan AI.
- PR #19: audit riwayat aktivitas.

### Faizul Rahmat
GitHub: [faizulrahmats788-web](https://github.com/faizulrahmats788-web)

**Sub-CPMK 3 - Tree, BST, dan AVL**
- PR #46: pengujian komprehensif Binary Tree, BST, dan AVL.
- Commit terkait: `6d5505f`, merge `b924838`.
- Kelas terkait: `TreeComprehensiveTest`.
- Pengujian: insert, search, duplicate, delete, traversal, empat rotasi AVL, serta input terurut dan terbalik.
- Hasil yang tercatat pada PR: 54 pengujian berhasil dan 0 gagal.
- Dampak: operasi dan keseimbangan Tree dapat diuji secara lebih menyeluruh.

**Kontribusi UAS tambahan**
- PR #45: implementasi Composite Index.
- Kelas terkait: `CompositeIndexPutusan` dan `CompositeIndexPutusanTest`.
- Dampak: pencarian dapat dilakukan berdasarkan kombinasi jenis narkotika dan pengadilan.

**PR lain yang tercatat**
- PR #26: fitur tampil dan tambah data.
- PR #25: impor CSV.
- PR #24: perbaikan model Putusan.
- PR #22: struktur Queue.
- PR #21: struktur Linked List utama.

## Pemetaan Issue dan PR UAS

| Pekerjaan | Issue | PR / Bukti |
|---|---|---|
| Integrasi Tree, BST, AVL, Graph, BFS, DFS, Kruskal | #33 terkait integrasi | PR #33 |
| Composite Index | #41 | PR #45 |
| Pengujian Tree, BST, AVL | #42 | PR #46 |
| Pengujian Graph, BFS, DFS, trace | #43 | Commit `8bbe867`, `3f89ead`, `2a4b311` |
| Dokumentasi teknis dan kolaborasi | #44 | Sedang dilengkapi |

## Catatan Transparansi Kontribusi

Pemetaan di atas mengikuti author commit dan PR yang tercatat di GitHub. Bukti individual Faizul untuk Sub-CPMK 4 (Graph, BFS, DFS) dan Sub-CPMK 5 (MST) belum terlihat pada riwayat PR/commit yang diperiksa. Bagian tersebut perlu dilengkapi melalui pekerjaan dan bukti kontribusi nyata, bukan atribusi yang dibuat-buat.

Review teknis juga harus dibuktikan melalui review atau komentar yang benar-benar tercatat pada Pull Request. Jangan mencantumkan review yang belum dilakukan.

## Kolaborasi

Pengembangan menggunakan Git dan GitHub. Issue digunakan untuk membagi pekerjaan, commit untuk mencatat perubahan, dan Pull Request untuk menggabungkan perubahan ke branch utama.

Riwayat lengkap dapat diperiksa melalui halaman:
- Issues: https://github.com/zizsaputr/uts-struktur-data-narkotika-kelompok16/issues
- Pull Requests: https://github.com/zizsaputr/uts-struktur-data-narkotika-kelompok16/pulls
- Commits: https://github.com/zizsaputr/uts-struktur-data-narkotika-kelompok16/commits/main
