# Sistem Pengelolaan Putusan Pengadilan Narkotika

## Deskripsi Proyek

Aplikasi berbasis Java untuk mengelola data putusan perkara narkotika. Proyek ini merupakan pengembangan dari UTS untuk memenuhi Ujian Akhir Semester (UAS) mata kuliah Struktur Data.

Pengembangan UAS berfokus pada Binary Tree, Binary Search Tree (BST), AVL Tree, Graph, BFS, DFS, Minimum Spanning Tree (MST), dan Composite Index.

## Teknologi

- Java JDK 17
- IntelliJ IDEA
- Git dan GitHub
- Penyimpanan data CSV

## Struktur Data dan Fitur

1. Linked List: menyimpan kumpulan data putusan.
2. Queue: mengelola antrean dengan prinsip FIFO.
3. Audit: mencatat riwayat aktivitas.
4. Binary Tree: menunjukkan struktur pohon biner.
5. BST: menyimpan dan mencari putusan berdasarkan Case ID.
6. AVL Tree: BST seimbang dengan rotasi LL, RR, LR, dan RL.
7. Graph: merepresentasikan hubungan antarputusan menggunakan adjacency list.
8. BFS: penelusuran graph menggunakan Queue.
9. DFS: penelusuran graph menggunakan rekursi.
10. Kruskal MST: mencari Minimum Spanning Tree atau Minimum Spanning Forest.
11. Composite Index: pencarian berdasarkan kombinasi jenis narkotika dan pengadilan.
12. CSV Import dan Export: membaca serta menyimpan data putusan.

## Dataset

Dataset utama berada di `data/putusan-50.csv` dan berisi 50 data putusan dengan Case ID unik.

Dokumentasi asal data tersedia di `docs/data-provenance.csv`. Nilai berat barang bukti yang kosong diperlakukan sebagai data tidak tersedia, bukan otomatis dianggap nol.

## Struktur Folder

```text
uts-struktur-data-narkotika-kelompok16/
â”œâ”€â”€ data/
â”‚   â””â”€â”€ putusan-50.csv
â”‚
â”œâ”€â”€ docs/
â”‚   â”œâ”€â”€ adr/
â”‚   â”‚   â”œâ”€â”€ 0001-penggunaan-linked-list.md
â”‚   â”‚   â”œâ”€â”€ 0002-penggunaan-queue.md
â”‚   â”‚   â”œâ”€â”€ 0003-penggunaan-tree-bst-avl.md
│   │   └── 0004-penggunaan-graph-mst.md
â”‚   â”‚   â””â”€â”€ 0004-penggunaan-graph-mst.md
â”‚   â”‚
â”‚   â”œâ”€â”€ demo/
â”‚   â”‚   â””â”€â”€ demo-skenario.md
â”‚   â”‚
â”‚   â”œâ”€â”€ diagrams/
â”‚   â”‚   â”œâ”€â”€ diagram-tree-bst-avl.md
â”‚   â”‚   â””â”€â”€ diagram-graph-mst.md
â”‚   â”‚
â”‚   â”œâ”€â”€ trace/
â”‚   â”‚   â””â”€â”€ trace-graph.md
â”‚   â”‚
â”‚   â”œâ”€â”€ data-provenance.csv
â”‚   â””â”€â”€ TESTING_REPORT.md
â”‚
â”œâ”€â”€ src/
â”‚   â””â”€â”€ main/
â”‚       â””â”€â”€ java/
â”‚           â”œâ”€â”€ audit/
â”‚           â”œâ”€â”€ model/
â”‚           â””â”€â”€ strukturdata/
â”‚               â”œâ”€â”€ graph/
â”‚               â”‚   â”œâ”€â”€ GraphPutusan.java
â”‚               â”‚   â”œâ”€â”€ KruskalMST.java
â”‚               â”‚   â”œâ”€â”€ GraphIntegrationTest.java
â”‚               â”‚   â””â”€â”€ GraphExperimentTest.java
â”‚               â”‚
â”‚               â””â”€â”€ tree/
â”‚                   â”œâ”€â”€ BinaryTree.java
â”‚                   â”œâ”€â”€ BSTPutusan.java
â”‚                   â”œâ”€â”€ AVLPutusan.java
â”‚                   â”œâ”€â”€ AVLPutusanTest.java
â”‚                   â””â”€â”€ TreeIntegrationTest.java
â”‚
â”œâ”€â”€ .gitignore
â”œâ”€â”€ AI_USAGE.md
â”œâ”€â”€ CONTRIBUTIONS.md
â”œâ”€â”€ README.md
â””â”€â”€ pom.xml
```

## Cara Menjalankan

Kompilasi seluruh file Java menggunakan JDK 17 dari folder utama proyek:

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\javac.exe" -d out (Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

Jalankan aplikasi:

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.PutusanManager
```

## Pengujian

Jalankan pengujian setelah kompilasi berhasil:

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.IntegrasiTest
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.tree.AVLPutusanTest
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.tree.TreeIntegrationTest
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.graph.GraphIntegrationTest
& "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot\bin\java.exe" -cp out strukturdata.graph.GraphExperimentTest
```

Pengujian CSV dan fitur lainnya tersedia pada package `strukturdata`.

## Dokumentasi

- `docs/TESTING_REPORT.md`: laporan hasil pengujian.
- `docs/adr/`: catatan keputusan desain struktur data.
- `docs/diagrams/`: diagram struktur data.
- `docs/trace/`: dokumentasi jejak algoritma.
- `docs/demo/`: bukti demonstrasi aplikasi.
- `CONTRIBUTIONS.md`: pembagian dan riwayat kontribusi.
- `AI_USAGE.md`: catatan penggunaan AI.

## Kontributor

- Faizul Rahmat
- Abdul Aziz Saputra

## Repository

https://github.com/zizsaputr/uts-struktur-data-narkotika-kelompok16
