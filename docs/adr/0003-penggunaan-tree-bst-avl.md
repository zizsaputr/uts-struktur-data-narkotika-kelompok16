# ADR 0003: Penggunaan Binary Tree, BST, dan AVL

- **Status:** Accepted
- **Tanggal:** 26 Desember 2026

## Konteks

Sistem membutuhkan struktur data berbentuk pohon untuk mengelola dan mencari data putusan berdasarkan Case ID. Struktur ini digunakan untuk mempelajari traversal, pencarian, penghapusan, dan keseimbangan pohon.

## Keputusan

Proyek menerapkan tiga jenis pohon:
1. Binary Tree untuk menunjukkan struktur pohon biner dan traversal.
2. Binary Search Tree (BST) untuk menyimpan putusan berdasarkan Case ID.
3. AVL Tree untuk menjaga keseimbangan pohon ketika data ditambahkan atau dihapus.

BST dan AVL menggunakan Case ID sebagai kunci pengurutan.

## Alasan Pemilihan

- Binary Tree membantu memahami hubungan parent, left child, dan right child.
- BST mendukung pencarian berdasarkan aturan nilai lebih kecil di kiri dan lebih besar di kanan.
- AVL menjaga tinggi pohon agar tetap seimbang melalui rotasi LL, RR, LR, dan RL.
- Ketiga struktur mendukung traversal preorder, inorder, dan postorder. BST dan AVL juga menyediakan level-order.

## Konsekuensi

- BST dapat menjadi tidak seimbang jika data dimasukkan secara berurutan.
- AVL membutuhkan proses rotasi untuk menjaga keseimbangan.
- Pengurutan berdasarkan Case ID membuat hasil inorder tersusun berdasarkan ID.
- Pengelolaan data utama tetap menggunakan Linked List. Struktur pohon dibangun berdasarkan data putusan yang tersedia.

## Implementasi

Diterapkan pada:
- `strukturdata.tree.BinaryTree`
- `strukturdata.tree.BSTPutusan`
- `strukturdata.tree.AVLPutusan`
- Integrasi menu pohon pada `strukturdata.PutusanManager` jika nama kelas tersebut sesuai dengan file proyek.