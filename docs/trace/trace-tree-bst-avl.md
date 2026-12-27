# Dokumentasi Pengujian Binary Tree, BST, dan AVL

## 1. Tujuan Pengujian

Pengujian dilakukan untuk memastikan implementasi Binary Tree, Binary Search Tree (BST), dan AVL Tree berjalan sesuai kebutuhan proyek Sistem Pengelolaan Data Putusan Narkotika.

Pengujian mencakup operasi penyisipan, pencarian, penghapusan, traversal, keseimbangan AVL, serta pengukuran tinggi dan jumlah perbandingan pencarian.

## 2. Lingkungan Pengujian

- Bahasa pemrograman: Java
- JDK: OpenJDK 25.0.2
- Target kompilasi: Java 17
- Data pengujian: Fixture 7 data Putusan
- Kelas pengujian: `TreeComprehensiveTest`
- Dataset utama proyek: 50 data Putusan

## 3. Hasil Pengujian Binary Tree

| Pengujian | Hasil |
|---|---|
| Pemeriksaan root | PASS |
| Preorder | PASS |
| Inorder | PASS |
| Postorder | PASS |
| Tinggi Binary Tree | PASS |

Tinggi Binary Tree pada fixture pengujian adalah 3.

## 4. Hasil Pengujian BST

BST diuji menggunakan tujuh data dengan urutan penyisipan:

`P004, P002, P006, P001, P003, P005, P007`

Hasil pengujian:

| Pengujian | Hasil |
|---|---|
| Insert 7 data | PASS |
| Ukuran Tree | PASS |
| Search data tersedia | PASS |
| Search data tidak tersedia | PASS |
| Penolakan duplicate key | PASS |
| Inorder terurut | PASS |
| Preorder | PASS |
| Postorder | PASS |
| Level-order | PASS |
| Penghapusan leaf | PASS |
| Penghapusan satu anak | PASS |
| Penghapusan dua anak | PASS |
| Penghapusan root | PASS |
| Penghapusan data tidak tersedia | PASS |

## 5. Hasil Pengujian AVL

AVL diuji menggunakan empat skenario rotasi:

| Jenis Rotasi | Root Akhir | Jumlah Rotasi | Hasil |
|---|---|---:|---|
| LL | P002 | 1 | PASS |
| RR | P002 | 1 | PASS |
| LR | P002 | 2 | PASS |
| RL | P002 | 2 | PASS |

Pengujian tambahan:
- Insert tujuh data Putusan.
- Search data tersedia dan tidak tersedia.
- Penolakan duplicate key.
- Inorder terurut.
- Pengujian input terurut.
- Pengujian input terurut terbalik.
- Penghapusan leaf, node, dan root.

Seluruh pengujian tambahan tersebut berhasil.

## 6. Perbandingan Metrik BST dan AVL

Pengukuran dilakukan dengan memasukkan tujuh data Putusan secara berurutan dari P001 sampai P007, kemudian mencari P007.

| Metrik | BST | AVL |
|---|---:|---:|
| Jumlah data | 7 | 7 |
| Tinggi Tree | 7 | 3 |
| Perbandingan pencarian P007 | 7 | 3 |
| Jumlah rotasi | - | 4 |

Hasil menunjukkan BST membentuk struktur menyerupai rantai karena data dimasukkan secara terurut. Sementara itu, AVL melakukan penyeimbangan sehingga tinggi Tree lebih rendah.

Jumlah rotasi AVL sebanyak 4 merupakan hasil kumulatif selama penyisipan tujuh data pada skenario pengukuran ini.

## 7. Ringkasan Hasil Pengujian

| Komponen | Total Pengujian | Berhasil | Gagal |
|---|---:|---:|---:|
| Binary Tree | 5 | 5 | 0 |
| BST | 21 | 21 | 0 |
| AVL | 28 | 28 | 0 |
| **Total** | **54** | **54** | **0** |

Status akhir: SEMUA PENGUJIAN BERHASIL.

## 8. Cara Menjalankan Pengujian

Kompilasi seluruh source code:

```powershell
$jdk = "$env:USERPROFILE\.jdks\openjdk-25.0.2"
$files = Get-ChildItem .\src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
& "$jdk\bin\javac.exe" --release 17 -encoding UTF-8 -d .\target\classes $files
```

Jalankan pengujian:

```powershell
& "$jdk\bin\java.exe" -cp .\target\classes strukturdata.tree.TreeComprehensiveTest
```

## 9. Kesimpulan

Berdasarkan 54 pengujian yang telah dilakukan, implementasi Binary Tree, BST, dan AVL berhasil melewati seluruh skenario pengujian dengan tingkat keberhasilan 100%.

BST berhasil mempertahankan urutan berdasarkan Case ID serta menangani operasi penyisipan, pencarian, dan penghapusan. AVL berhasil melakukan empat jenis rotasi dan menjaga tinggi Tree tetap lebih rendah pada pengujian input terurut.

Dengan demikian, implementasi dan pengujian struktur data Tree pada proyek ini telah memenuhi skenario yang tercantum dalam pengujian Issue #42.