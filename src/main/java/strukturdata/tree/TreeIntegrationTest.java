
package strukturdata.tree;

import model.Putusan;
import strukturdata.CSVImporter;
import strukturdata.StrukturDataUtama;

public class TreeIntegrationTest {

    public static void main(String[] args) {
        String fileCSV = "data/putusan-50.csv";

        StrukturDataUtama<Putusan> data = new StrukturDataUtama<>();
        CSVImporter importer = new CSVImporter();

        try {
            CSVImporter.ImportResult hasil =
                    importer.importCSV(fileCSV, data);

            System.out.println("=== HASIL IMPORT DATA ===");
            System.out.println("Berhasil : " + hasil.getBerhasil());
            System.out.println("Gagal    : " + hasil.getGagal());

            System.out.println("\n=== EKSPERIMEN BST DAN AVL ===");
            System.out.printf("%-10s %-12s %-12s %-15s %-15s%n",
                    "Data", "Tinggi BST", "Tinggi AVL",
                    "Search BST", "Search AVL");

            int[] ukuranData = {10, 25, 50};

            for (int jumlah : ukuranData) {
                BSTPutusan bst = new BSTPutusan();
                AVLPutusan avl = new AVLPutusan();

                for (int i = 0; i < jumlah; i++) {
                    Putusan putusan = data.get(i);
                    bst.insert(putusan);
                    avl.insert(putusan);
                }

                String idUji = data.get(jumlah - 1).getCaseId();

                bst.search(idUji);
                int perbandinganBST = bst.getComparisonCount();

                avl.search(idUji);
                int perbandinganAVL = avl.getComparisonCount();

                System.out.printf("%-10d %-12d %-12d %-15d %-15d%n",
                        jumlah,
                        bst.height(),
                        avl.height(),
                        perbandinganBST,
                        perbandinganAVL);
            }

            System.out.println("\n=== EKSPERIMEN SELESAI ===");

        } catch (Exception e) {
            System.out.println("Pengujian gagal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
