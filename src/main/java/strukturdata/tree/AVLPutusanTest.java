package strukturdata.tree;

import model.Putusan;
import java.time.LocalDate;

public class AVLPutusanTest {

    private static Putusan buatPutusan(String id) {
        return new Putusan(
                id,
                "123/Pid.Sus/2025/PN",
                "Pengadilan Negeri",
                LocalDate.of(2025, 1, 1),
                "Terdakwa-" + id,
                "Sabu",
                10.0,
                "Pasal 112",
                "Pasal 112",
                60,
                48,
                100000000,
                "Barang bukti narkotika",
                "Memberatkan",
                "Meringankan",
                "Halaman 1"
        );
    }

    private static void ujiRotasi(String nama, String[] data,
                                 int jumlahRotasi) {
        AVLPutusan avl = new AVLPutusan();

        for (String id : data) {
            avl.insert(buatPutusan(id));
        }

        String akar = avl.levelOrder().get(0).getCaseId();

        System.out.println("\nPengujian " + nama);
        System.out.println("Akar pohon       : " + akar);
        System.out.println("Inorder          : " + avl.inorder()
                .stream().map(Putusan::getCaseId).toList());
        System.out.println("Jumlah rotasi    : " + avl.getRotationCount());
        System.out.println("Tinggi pohon     : " + avl.height());

        if (!akar.equals("P002")
                || avl.getRotationCount() != jumlahRotasi) {
            throw new AssertionError("Pengujian " + nama + " gagal!");
        }

        System.out.println("Status           : BERHASIL");
    }

    public static void main(String[] args) {

        System.out.println("=== PENGUJIAN AVL TREE ===");

        ujiRotasi("LL",
                new String[]{"P003", "P002", "P001"}, 1);

        ujiRotasi("RR",
                new String[]{"P001", "P002", "P003"}, 1);

        ujiRotasi("LR",
                new String[]{"P003", "P001", "P002"}, 2);

        ujiRotasi("RL",
                new String[]{"P001", "P003", "P002"}, 2);

        System.out.println("\n=== PENGUJIAN SEARCH DAN DELETE ===");

        AVLPutusan avl = new AVLPutusan();

        avl.insert(buatPutusan("P002"));
        avl.insert(buatPutusan("P001"));
        avl.insert(buatPutusan("P003"));

        System.out.println("Cari P001: " +
                (avl.search("P001") != null ? "Ditemukan" : "Tidak ditemukan"));

        System.out.println("Hapus P001: " + avl.delete("P001"));
        System.out.println("Cari P001 setelah dihapus: " +
                (avl.search("P001") != null ? "Ditemukan" : "Tidak ditemukan"));

        System.out.println("Jumlah data tersisa: " + avl.size());
        System.out.println("Inorder akhir: " +
                avl.inorder().stream()
                        .map(Putusan::getCaseId).toList());

        System.out.println("\nSEMUA PENGUJIAN SELESAI");
    }
}
