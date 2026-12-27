\# Diagram Graph dan Minimum Spanning Forest



\## 1. Diagram Struktur Graph



Graph digunakan untuk menggambarkan hubungan antarputusan perkara narkotika.



```text

&#x20;         K-002

&#x20;        /     \\

&#x20;     K-003    K-021

&#x20;       |        |

&#x20;     K-013    K-011

&#x20;        \\      /

&#x20;         K-012

```



Keterangan:

\- Vertex merupakan data putusan.

\- Edge merupakan hubungan antarputusan.

\- Bobot edge merupakan selisih berat barang bukti dalam gram.

\- Graph menggunakan adjacency list dan bersifat tidak berarah.



Diagram di atas merupakan ilustrasi hubungan, bukan representasi lengkap seluruh 50 data.



\## 2. Diagram Proses BFS



```text

Mulai

&#x20; |

Masukkan vertex awal ke Queue

&#x20; |

Ambil vertex dari Queue

&#x20; |

Tandai sebagai visited

&#x20; |

Masukkan tetangga yang belum dikunjungi

&#x20; |

Apakah Queue kosong?

&#x20; |          |

&#x20;Tidak       Ya

&#x20; |          |

Ulangi      Selesai

```



BFS menggunakan Queue dengan prinsip FIFO (First In First Out).



\## 3. Diagram Proses DFS



```text

Mulai

&#x20; |

Pilih vertex awal

&#x20; |

Tandai vertex sebagai visited

&#x20; |

Cari tetangga yang belum dikunjungi

&#x20; |

Apakah ada tetangga?

&#x20; |          |

&#x20;Ya          Tidak

&#x20; |          |

Kunjungi    Kembali ke

tetangga    vertex sebelumnya

&#x20; |

Ulangi

```



DFS menggunakan rekursi untuk menelusuri Graph secara mendalam.



\## 4. Diagram Proses Kruskal



```text

Mulai

&#x20; |

Urutkan seluruh edge

berdasarkan bobot terkecil

&#x20; |

Ambil edge dengan bobot terkecil

&#x20; |

Apakah membentuk siklus?

&#x20; |          |

&#x20;Ya          Tidak

&#x20; |          |

Tolak       Terima edge

&#x20; |          |

&#x20; +----+-----+

&#x20;      |

Masih ada edge?

&#x20; |          |

&#x20;Ya          Tidak

&#x20; |          |

Ulangi      Selesai

```



Kruskal menggunakan Disjoint Set Union (DSU) untuk mengetahui apakah dua vertex berada dalam komponen yang sama.



\## 5. Hasil Pengujian



Pada dataset 50 putusan diperoleh:

\- Vertex: 50

\- Edge: 48

\- Edge terpilih: 32

\- Komponen: 18

\- Total bobot: 300,6177 gram



Karena Graph memiliki beberapa komponen yang tidak saling terhubung, hasil algoritma Kruskal adalah Minimum Spanning Forest.

