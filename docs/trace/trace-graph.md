\# Trace Algoritma Graph, BFS, DFS, dan Kruskal MST



\## 1. Tujuan Pengujian



Pengujian ini dilakukan untuk memperlihatkan proses penelusuran Graph menggunakan algoritma Breadth First Search (BFS), Depth First Search (DFS), serta pencarian Minimum Spanning Forest menggunakan algoritma Kruskal.



\## 2. Struktur Graph



Graph dibangun dari data putusan perkara narkotika. Setiap putusan direpresentasikan sebagai vertex. Hubungan antarputusan direpresentasikan sebagai edge dengan bobot berupa selisih berat barang bukti dalam satuan gram.



Graph menggunakan adjacency list dan bersifat tidak berarah. Data dengan berat barang bukti yang tidak tersedia tidak digunakan untuk membentuk hubungan berbobot.



\## 3. Trace Breadth First Search (BFS)



BFS melakukan penelusuran secara melebar. Algoritma ini menggunakan Queue untuk menyimpan vertex yang akan dikunjungi.



Hasil pengujian dari vertex awal K-002:



`\[K-002, K-003, K-021, K-013, K-011, K-012]`



Proses umum:

1\. Memasukkan vertex awal K-002 ke Queue.

2\. Mengunjungi K-002 dan menandainya sebagai visited.

3\. Memasukkan tetangga yang belum dikunjungi ke Queue.

4\. Mengambil vertex berikutnya dari Queue.

5\. Mengulangi proses sampai Queue kosong.



\## 4. Trace Depth First Search (DFS)



DFS melakukan penelusuran sedalam mungkin sebelum kembali ke vertex sebelumnya. Implementasi menggunakan rekursi.



Hasil pengujian dari vertex awal K-002:



`\[K-002, K-003, K-021, K-013, K-011, K-012]`



Proses umum:

1\. Mengunjungi vertex awal K-002.

2\. Menandai vertex sebagai visited.

3\. Mengunjungi tetangga pertama yang belum dikunjungi.

4\. Melanjutkan penelusuran secara rekursif.

5\. Kembali ke vertex sebelumnya jika tidak ada tetangga yang belum dikunjungi.



Urutan BFS dan DFS dapat sama atau berbeda bergantung pada bentuk Graph dan urutan tetangga.



\## 5. Trace Kruskal Minimum Spanning Forest



Kruskal memilih edge berdasarkan bobot dari yang terkecil. Edge diterima jika menghubungkan dua komponen yang berbeda dan tidak membentuk siklus.



Hasil pengujian dataset 50 putusan:

\- Jumlah vertex: 50

\- Jumlah edge: 48

\- Edge terpilih: 32

\- Jumlah komponen: 18

\- Total bobot: 300,6177 gram



Karena Graph tidak terhubung sepenuhnya, hasilnya berupa Minimum Spanning Forest (MSF), bukan satu Minimum Spanning Tree (MST).



Jumlah edge yang terpilih sesuai rumus:



`Jumlah edge terpilih = V - jumlah komponen`



`32 = 50 - 18`



\## 6. Kesimpulan



BFS berhasil melakukan penelusuran menggunakan Queue, sedangkan DFS menggunakan rekursi. Algoritma Kruskal berhasil membentuk Minimum Spanning Forest dengan memilih edge berbobot minimum tanpa membentuk siklus pada setiap komponen.



Hasil pengujian menunjukkan bahwa Graph memiliki 18 komponen terhubung sehingga tidak dapat membentuk satu MST yang mencakup seluruh vertex.

