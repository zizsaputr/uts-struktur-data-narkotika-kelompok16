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

