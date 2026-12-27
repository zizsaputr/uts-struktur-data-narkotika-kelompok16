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
## Struktur Folder

```text
uts-struktur-data-narkotika-kelompok16/
├── data/
│   └── putusan-50.csv
│
├── docs/
│   ├── adr/
│   │   ├── 0001-penggunaan-linked-list.md
│   │   ├── 0002-penggunaan-queue.md
│   │   ├── 0003-penggunaan-tree-bst-avl.md
│   │   └── 0004-penggunaan-graph-mst.md
│   │
│   ├── demo/
│   │   └── demo-skenario.md
│   │
│   ├── diagrams/
│   │   ├── diagram-tree-bst-avl.md
│   │   └── diagram-graph-mst.md
│   │
│   ├── trace/
│   │   └── trace-graph.md
│   │
│   ├── data-provenance.csv
│   └── TESTING_REPORT.md
│
├── src/
│   └── main/
│       └── java/
│           ├── audit/
│           ├── model/
│           └── strukturdata/
│               ├── graph/
│               │   ├── GraphPutusan.java
│               │   ├── KruskalMST.java
│               │   ├── GraphIntegrationTest.java
│               │   └── GraphExperimentTest.java
│               │
│               └── tree/
│                   ├── BinaryTree.java
│                   ├── BSTPutusan.java
│                   ├── AVLPutusan.java
│                   ├── AVLPutusanTest.java
│                   └── TreeIntegrationTest.java
│
├── .gitignore
├── AI_USAGE.md
├── CONTRIBUTIONS.md
├── README.md
└── pom.xml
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