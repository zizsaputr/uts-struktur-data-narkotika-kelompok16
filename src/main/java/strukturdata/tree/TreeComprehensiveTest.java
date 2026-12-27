package strukturdata.tree;

import model.Putusan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TreeComprehensiveTest {

    private static int totalTest = 0;
    private static int totalGagal = 0;

    private static Putusan buatPutusan(String id) {
        return new Putusan(
                id,
                "Nomor-" + id,
                "Pengadilan Negeri Kendari",
                LocalDate.of(2025, 1, 1),
                "Terdakwa-" + id,
                "Sabu",
                1.5,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                100000000L,
                "Barang bukti",
                "Memberatkan",
                "Meringankan",
                "1-5"
        );
    }

    private static void cek(String nama, boolean kondisi) {
        totalTest++;

        if (kondisi) {
            System.out.println("[PASS] " + nama);
        } else {
            totalGagal++;
            System.out.println("[FAIL] " + nama);
        }
    }

    private static List<String> ids(List<Putusan> data) {
        List<String> hasil = new ArrayList<>();

        for (Putusan p : data) {
            hasil.add(p.getCaseId());
        }

        return hasil;
    }

    private static void ujiBinaryTree() {
        System.out.println("\n=== PENGUJIAN BINARY TREE ===");

        BinaryTree<String> tree = new BinaryTree<>();

        tree.setRoot("A");

        BinaryTree.Node<String> a = tree.getRoot();

        tree.setLeft(a, "B");
        tree.setRight(a, "C");

        BinaryTree.Node<String> b = a.getLeft();
        BinaryTree.Node<String> c = a.getRight();

        tree.setLeft(b, "D");
        tree.setRight(b, "E");

        tree.setLeft(c, "F");
        tree.setRight(c, "G");

        cek("Root adalah A",
                tree.getRoot().getData().equals("A"));

        cek("Preorder",
                tree.preorder().equals(
                        List.of("A", "B", "D", "E", "C", "F", "G")
                ));

        cek("Inorder",
                tree.inorder().equals(
                        List.of("D", "B", "E", "A", "F", "C", "G")
                ));

        cek("Postorder",
                tree.postorder().equals(
                        List.of("D", "E", "B", "F", "G", "C", "A")
                ));

        cek("Tinggi Binary Tree adalah 3",
                tree.height() == 3);
    }

    private static void ujiBST() {
        System.out.println("\n=== PENGUJIAN BST ===");

        BSTPutusan bst = new BSTPutusan();

        String[] data = {
                "P004", "P002", "P006",
                "P001", "P003", "P005", "P007"
        };

        for (String id : data) {
            cek("Insert BST " + id, bst.insert(buatPutusan(id)));
        }

        cek("Ukuran BST adalah 7", bst.size() == 7);
        cek("Search data tersedia", bst.search("P003") != null);
        cek("Search data tidak tersedia", bst.search("P999") == null);

        cek("Duplicate BST ditolak",
                !bst.insert(buatPutusan("P003")));

        cek("Inorder BST terurut",
                ids(bst.inorder()).equals(List.of(
                        "P001", "P002", "P003", "P004",
                        "P005", "P006", "P007"
                )));

        cek("Preorder BST",
                ids(bst.preorder()).equals(List.of(
                        "P004", "P002", "P001", "P003",
                        "P006", "P005", "P007"
                )));

        cek("Postorder BST",
                ids(bst.postorder()).equals(List.of(
                        "P001", "P003", "P002",
                        "P005", "P007", "P006", "P004"
                )));

        cek("Level order BST",
                ids(bst.levelOrder()).equals(List.of(
                        "P004", "P002", "P006",
                        "P001", "P003", "P005", "P007"
                )));

        cek("Tinggi BST adalah 3", bst.height() == 3);

        // Hapus leaf
        BSTPutusan bstLeaf = new BSTPutusan();
        bstLeaf.insert(buatPutusan("P002"));
        bstLeaf.insert(buatPutusan("P001"));
        bstLeaf.insert(buatPutusan("P003"));

        cek("Delete leaf",
                bstLeaf.delete("P001")
                        && bstLeaf.search("P001") == null);

        // Hapus node dengan satu anak
        BSTPutusan bstOneChild = new BSTPutusan();
        bstOneChild.insert(buatPutusan("P004"));
        bstOneChild.insert(buatPutusan("P002"));
        bstOneChild.insert(buatPutusan("P001"));

        cek("Delete node satu anak",
                bstOneChild.delete("P002")
                        && bstOneChild.search("P002") == null
                        && bstOneChild.size() == 2);

        // Hapus node dengan dua anak
        BSTPutusan bstTwoChild = new BSTPutusan();
        bstTwoChild.insert(buatPutusan("P004"));
        bstTwoChild.insert(buatPutusan("P002"));
        bstTwoChild.insert(buatPutusan("P006"));
        bstTwoChild.insert(buatPutusan("P001"));
        bstTwoChild.insert(buatPutusan("P003"));

        cek("Delete node dua anak",
                bstTwoChild.delete("P002")
                        && bstTwoChild.search("P002") == null
                        && bstTwoChild.size() == 4);

        // Hapus root
        BSTPutusan bstRoot = new BSTPutusan();
        bstRoot.insert(buatPutusan("P004"));
        bstRoot.insert(buatPutusan("P002"));
        bstRoot.insert(buatPutusan("P006"));

        cek("Delete root",
                bstRoot.delete("P004")
                        && bstRoot.search("P004") == null
                        && bstRoot.size() == 2);

        cek("Delete data tidak tersedia",
                !bst.delete("P999"));
    }

    private static void ujiRotasiAVL(
            String nama,
            String[] data,
            String root,
            int rotasi
    ) {
        AVLPutusan avl = new AVLPutusan();

        for (String id : data) {
            avl.insert(buatPutusan(id));
        }

        cek(nama + " menghasilkan root " + root,
                avl.levelOrder().get(0).getCaseId().equals(root));

        cek(nama + " jumlah rotasi " + rotasi,
                avl.getRotationCount() == rotasi);

        cek(nama + " tinggi 2",
                avl.height() == 2);

        cek(nama + " inorder terurut",
                ids(avl.inorder()).equals(
                        List.of("P001", "P002", "P003")
                ));
    }

    private static void ujiAVL() {
        System.out.println("\n=== PENGUJIAN AVL ===");

        // Empat jenis rotasi
        ujiRotasiAVL(
                "Rotasi LL",
                new String[]{"P003", "P002", "P001"},
                "P002", 1
        );

        ujiRotasiAVL(
                "Rotasi RR",
                new String[]{"P001", "P002", "P003"},
                "P002", 1
        );

        ujiRotasiAVL(
                "Rotasi LR",
                new String[]{"P003", "P001", "P002"},
                "P002", 2
        );

        ujiRotasiAVL(
                "Rotasi RL",
                new String[]{"P001", "P003", "P002"},
                "P002", 2
        );

        // Pengujian data normal
        AVLPutusan avl = new AVLPutusan();

        String[] data = {
                "P004", "P002", "P006",
                "P001", "P003", "P005", "P007"
        };

        for (String id : data) {
            avl.insert(buatPutusan(id));
        }

        cek("Ukuran AVL adalah 7", avl.size() == 7);
        cek("Search AVL tersedia", avl.search("P003") != null);
        cek("Search AVL tidak tersedia", avl.search("P999") == null);

        cek("Duplicate AVL ditolak",
                !avl.insert(buatPutusan("P003")));

        cek("Inorder AVL terurut",
                ids(avl.inorder()).equals(List.of(
                        "P001", "P002", "P003", "P004",
                        "P005", "P006", "P007"
                )));

        cek("Tinggi AVL tidak lebih dari 3",
                avl.height() <= 3);

        // Data terurut
        AVLPutusan avlSorted = new AVLPutusan();

        for (int i = 1; i <= 7; i++) {
            avlSorted.insert(buatPutusan(
                    String.format("P%03d", i)
            ));
        }

        cek("AVL tetap seimbang untuk input terurut",
                avlSorted.height() <= 3);

        // Data terurut terbalik
        AVLPutusan avlReverse = new AVLPutusan();

        for (int i = 7; i >= 1; i--) {
            avlReverse.insert(buatPutusan(
                    String.format("P%03d", i)
            ));
        }

        cek("AVL tetap seimbang untuk input terbalik",
                avlReverse.height() <= 3);

        // Delete leaf
        cek("Delete leaf AVL",
                avl.delete("P001")
                        && avl.search("P001") == null);

        // Delete node dua anak
        cek("Delete node AVL",
                avl.delete("P002")
                        && avl.search("P002") == null);

        // Delete root
        String root = avl.levelOrder().get(0).getCaseId();

        cek("Delete root AVL",
                avl.delete(root)
                        && avl.search(root) == null);

        cek("Ukuran AVL setelah tiga penghapusan",
                avl.size() == 4);
    }

    private static void ujiMetrik() {
        System.out.println("\n=== PENCATATAN METRIK BST DAN AVL ===");

        BSTPutusan bst = new BSTPutusan();
        AVLPutusan avl = new AVLPutusan();

        // Input terurut P001 sampai P007
        for (int i = 1; i <= 7; i++) {
            String id = String.format("P%03d", i);
            bst.insert(buatPutusan(id));
            avl.insert(buatPutusan(id));
        }

        // Cari data terakhir untuk mengukur perbandingan
        bst.search("P007");
        avl.search("P007");

        System.out.println("Jumlah data       : 7");
        System.out.println("--- BST ---");
        System.out.println("Tinggi            : " + bst.height());
        System.out.println("Perbandingan      : " + bst.getComparisonCount());

        System.out.println("--- AVL ---");
        System.out.println("Tinggi            : " + avl.height());
        System.out.println("Perbandingan      : " + avl.getComparisonCount());
        System.out.println("Jumlah rotasi     : " + avl.getRotationCount());
    }

    private static void laporan() {
        System.out.println("\n==================================");
        System.out.println("       HASIL PENGUJIAN TREE");
        System.out.println("==================================");
        System.out.println("Total pengujian : " + totalTest);
        System.out.println("Berhasil        : " + (totalTest - totalGagal));
        System.out.println("Gagal           : " + totalGagal);
        System.out.println("==================================");

        if (totalGagal > 0) {
            throw new AssertionError(
                    "Masih terdapat " + totalGagal + " pengujian gagal."
            );
        }

        System.out.println("SEMUA PENGUJIAN BERHASIL.");
    }

    public static void main(String[] args) {
        ujiBinaryTree();
        ujiBST();
        ujiAVL();
        ujiMetrik();
        laporan();
    }
}